package com.twotoday.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.Manifest;
import android.app.AlarmManager;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.provider.Settings;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.ZoneId;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowAlarmManager;

/** The reminder, the cards file and the updater, run against a simulated Android with the real content.txt. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class AppTest {
    Context c;
    AlarmManager alarms;
    NotificationManager notes;

    @Before public void setUp() {
        c = RuntimeEnvironment.getApplication();
        alarms = c.getSystemService(AlarmManager.class);
        notes = c.getSystemService(NotificationManager.class);
        ShadowAlarmManager.setCanScheduleExactAlarms(true);
    }

    void reminder(String time) { Reminder.prefs(c).edit().putString("reminder", time).commit(); }
    String text(int id) {
        Notification n = shadowOf(notes).getNotification(id);
        return n == null ? null : String.valueOf(n.extras.getCharSequence(Notification.EXTRA_TEXT));
    }

    @Test public void cardsLoad() {
        assertEquals(1534, Content.dates(c).size());
        assertEquals("Why do we light Chanukah candles?", Content.day(c, "2026-12-01")[4]);
        assertNull(Content.day(c, "2026-12-05")); // Shabbat
        assertTrue(Content.version(c) >= 1);
    }

    @Test public void settingAReminderSetsTheAlarm() {
        reminder("07:30");
        Reminder.schedule(c);
        ShadowAlarmManager.ScheduledAlarm alarm = shadowOf(alarms).peekNextScheduledAlarm();
        assertNotNull(alarm);
        assertEquals(Reminder.nextTime(c).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), alarm.getTriggerAtMs());
        assertTrue(Content.dates(c).contains(Reminder.nextTime(c).toLocalDate().toString())); // a day that has cards
    }

    @Test public void turningItOffClearsTheAlarm() {
        reminder("07:30"); Reminder.schedule(c);
        reminder(""); Reminder.schedule(c);
        assertNull(shadowOf(alarms).peekNextScheduledAlarm());
    }

    @Test public void theReminderShowsTheFirstQuestionOncePerDay() {
        Reminder.show(c, "2026-12-01");
        assertEquals("Why do we light Chanukah candles?", text(Reminder.NOTE));
        notes.cancelAll();
        Reminder.show(c, "2026-12-01"); // a second alarm on the same day
        assertNull(text(Reminder.NOTE));
    }

    @Test public void noReminderOnShabbatOrWhenDone() {
        Reminder.show(c, "2026-12-05");
        assertNull(text(Reminder.NOTE));
        Reminder.prefs(c).edit().putString("done", "2026-12-01,2026-12-02").commit();
        Reminder.show(c, "2026-12-02");
        assertNull(text(Reminder.NOTE));
    }

    @Test public void theTestSendsOneNowAndOneThroughTheAlarm() {
        Reminder.test(c);
        assertTrue(text(Reminder.TEST_NOTE).startsWith("Test 1 of 2"));
        ShadowAlarmManager.ScheduledAlarm alarm = shadowOf(alarms).peekNextScheduledAlarm();
        assertNotNull(alarm);
        assertTrue(alarm.getTriggerAtMs() - System.currentTimeMillis() <= 60_000);
        new Reminder().onReceive(c, new Intent(c, Reminder.class).setAction(Reminder.TEST)); // the alarm goes off
        assertTrue(text(Reminder.TEST_NOTE_2).startsWith("Test 2 of 2"));
        assertFalse(Reminder.prefs(c).getString("alarmAt", "").isEmpty());
    }

    // ---- the buttons in Settings, through the same bridge the page uses

    MainActivity.Bridge bridge(MainActivity a) { return a.new Bridge(); }
    MainActivity app() { return Robolectric.buildActivity(MainActivity.class).setup().get(); }

    @Test public void theTestButtonAsksForPermissionFirst() {
        MainActivity a = app();
        bridge(a).testReminder();
        assertEquals(Manifest.permission.POST_NOTIFICATIONS, shadowOf(a).getLastRequestedPermission().requestedPermissions[0]);
        assertNull(text(Reminder.TEST_NOTE)); // nothing is sent before the answer
        shadowOf((Application) c).grantPermissions(Manifest.permission.POST_NOTIFICATIONS);
        a.onRequestPermissionsResult(2, new String[]{Manifest.permission.POST_NOTIFICATIONS}, new int[]{PackageManager.PERMISSION_GRANTED});
        assertNotNull(text(Reminder.TEST_NOTE));
    }

    @Test public void aRefusedPermissionOpensThePhonesNotificationSettings() {
        MainActivity a = app();
        shadowOf(notes).setNotificationsEnabled(false);
        bridge(a).testReminder();
        a.onRequestPermissionsResult(2, new String[]{Manifest.permission.POST_NOTIFICATIONS}, new int[]{PackageManager.PERMISSION_DENIED});
        assertNull(text(Reminder.TEST_NOTE));
        assertEquals(Settings.ACTION_APP_NOTIFICATION_SETTINGS, shadowOf(a).getNextStartedActivity().getAction());
        assertFalse(bridge(a).notificationsAllowed());
    }

    @Test public void withPermissionTheTestGoesStraightOut() {
        shadowOf((Application) c).grantPermissions(Manifest.permission.POST_NOTIFICATIONS);
        MainActivity a = app();
        bridge(a).testReminder();
        assertNotNull(text(Reminder.TEST_NOTE));
        assertTrue(bridge(a).notificationsAllowed());
    }

    @Test public void aBlockedChannelCountsAsOff() {
        Reminder.notes(c).getNotificationChannel(Reminder.CHANNEL).setImportance(NotificationManager.IMPORTANCE_NONE);
        assertFalse(Reminder.allowed(c));
    }

    @Test public void thePhoneSettingsButtonOpensTheAppsOwnPage() {
        MainActivity a = app();
        assertTrue(bridge(a).battery());
        Intent opened = shadowOf(a).getNextStartedActivity();
        assertEquals(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, opened.getAction());
        assertEquals("package:com.twotoday.app", opened.getDataString());
        assertTrue(bridge(a).status().contains("Android"));
    }

    @Test public void backLeavesTheAppFromItsFirstScreen() {
        MainActivity a = app();
        a.back();
        assertTrue(a.isFinishing());
        assertEquals(BuildConfig.PLAY, bridge(a).play()); // true only in the Google Play edition
    }

    @Test public void turningAReminderOnAsksForPermission() {
        MainActivity a = app();
        bridge(a).setReminder("07:30");
        assertEquals(Manifest.permission.POST_NOTIFICATIONS, shadowOf(a).getLastRequestedPermission().requestedPermissions[0]);
        assertNotNull(shadowOf(alarms).peekNextScheduledAlarm());
    }

    @Test public void theAlarmGoingOffSetsTheNextOne() {
        reminder("07:30");
        new Reminder().onReceive(c, new Intent(c, Reminder.class).setAction(Reminder.FIRE));
        assertNotNull(shadowOf(alarms).peekNextScheduledAlarm());
    }

    @Test public void aDownloadedFileIsUsedOnlyWhenNewer() throws Exception {
        int shipped = Content.version(c);
        File f = new File(c.getFilesDir(), Content.FILE);
        try (OutputStream o = new FileOutputStream(f)) { o.write(("v\t" + shipped + "\n2026-12-01\tx\tx\tx\tOLD\tx\tx\tx\tx\tx\tx\tx\tx\n").getBytes()); }
        assertEquals("Why do we light Chanukah candles?", Content.day(c, "2026-12-01")[4]); // same version: the shipped file wins
        try (OutputStream o = new FileOutputStream(f)) { o.write(("v\t" + (shipped + 1) + "\n2026-12-01\tx\tx\tx\tCORRECTED\tx\tx\tx\tx\tx\tx\tx\tx\n").getBytes()); }
        assertEquals("CORRECTED", Content.day(c, "2026-12-01")[4]);
        f.delete();
    }

    @Test public void theUpdaterOnlyAcceptsACompleteFile() throws Exception {
        File good = new File(c.getCacheDir(), "good.txt"), cut = new File(c.getCacheDir(), "cut.txt");
        try (InputStream in = c.getAssets().open(Content.FILE); OutputStream a = new FileOutputStream(good); OutputStream b = new FileOutputStream(cut)) {
            byte[] all = new byte[in.available()];
            int n = 0; for (int r; n < all.length && (r = in.read(all, n, all.length - n)) > 0; ) n += r;
            a.write(all, 0, n);
            b.write(all, 0, n / 2 + 37); // a download that stopped half way, in the middle of a line
        }
        assertTrue(Updater.valid(good));
        assertFalse(Updater.valid(cut));
    }
}
