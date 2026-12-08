# Publish "Two Today" on Google Play: instructions for an assistant

You are helping the owner of the Android app **Two Today** publish it through Google Play Console (https://play.google.com/console), in the owner's own browser, where he is signed in. Work through the parts in order. Everything you need is on this page.

## Rules you must follow

1. **Stop and ask the owner** before any of these, and wait for a clear yes:
   - paying anything, or entering card details (the owner does this himself);
   - identity, phone or device verification, passwords and one-time codes (the owner does these himself);
   - accepting any terms, declarations or agreements: tell him in one line what he is agreeing to;
   - choosing the account type (personal or organisation);
   - sending anything for review, or rolling out a release.
2. **Do not invent answers.** If a form asks something this page does not cover, stop and ask the owner.
3. **Console wording changes.** Match sections by meaning. If the console shows a required step that is not on this page, stop and ask.
4. **Use the texts on this page exactly**, without rewording.
5. Keep a short log of what you did and report it at the end, with anything left open.

## What you need from the owner before you start

Ask for these in one message:

- **Contact email** to show publicly on the store page (also used on the content-rating form).
- **Developer name** to show on the store page, if the account does not have one yet.
- **Tester list:** the Google account (Gmail) addresses of at least 12 people with Android phones. Ask for 15 to 20, because the count must not fall below 12.

## Facts about the app

Use these for any question the console asks.

- Package name: `com.twotoday.app`. Version 1.9 (version code 10). Targets Android 16 (API level 36). Minimum Android 8.0.
- What it does: shows two short Jewish-law (halacha) cards a day in English, with a daily reminder, a list of past days, favourites, sharing and a home-screen widget.
- Free. No ads. No in-app purchases. No accounts or sign-in. No user-to-user features. No user-generated content.
- Permissions: internet, notifications, exact alarms (for the daily reminder), start after restart. Nothing else.
- Data: reminder time, finished days and favourites stay on the device. Once a day the app downloads its cards from https://two-today-halacha.vercel.app/ . At most once a day it sends an anonymous "opened" and "finished" count to the same site (Vercel Web Analytics, no cookies, no identifiers). It does not use the advertising ID.
- Website: https://two-today-halacha.vercel.app/
- Privacy policy: https://two-today-halacha.vercel.app/privacy.html

## Files to download first

Download these to the computer; the console needs them uploaded from disk.

- App bundle: https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/daily-halacha-1.9.aab
- App icon (512 x 512): https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/icon-512.png
- Feature graphic (1024 x 500): https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/feature-1024x500.png
- Phone screenshots (1080 x 1920), in this order:
  1. https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/screenshot-1-card.png
  2. https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/screenshot-2-second-card.png
  3. https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/screenshot-3-done.png
  4. https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/screenshot-4-past-days.png
  5. https://github.com/danilevy9-coder/two-today-halacha/raw/main/store/screenshot-5-reminder.png

## Part A: the developer account (owner does this)

If the owner has no Play Console account yet, he creates it himself at https://play.google.com/console/signup : he chooses the account type, pays the one-time registration fee and completes identity verification. Google may also ask him to verify a phone number and an Android device. You can tell him what each screen asks; do not fill in payment or identity details.

Note for the owner: a **personal** account created after 13 November 2023 must run a closed test with at least 12 testers for 14 days before it may publish to everyone (Parts E to G). An **organisation** account skips that test but needs a D-U-N-S number.

## Part B: create the app

In Play Console choose **Create app** and enter:

- App name: `Two Today: Daily Halacha`
- Default language: English (United Kingdom), en-GB
- App or game: App
- Free or paid: Free

The page ends with declarations (developer programme policies, export laws). Stop and ask the owner before ticking them.

## Part C: app content

Open the app's **Dashboard** and complete every task under "Set up your app" (also found under Policy > App content). Answers:

| Section | Answer |
| --- | --- |
| Privacy policy | https://two-today-halacha.vercel.app/privacy.html |
| App access | All functionality is available without special access |
| Ads | No, the app does not contain ads |
| Content rating: email | the owner's contact email |
| Content rating: category | The non-game, non-social option ("All other app types"; if the list is longer, "Reference, News, or Educational") |
| Content rating: every content question | No (no violence, sexual content, bad language, drugs, gambling, user interaction, location sharing or purchases) |
| Target audience: age groups | 13-15, 16-17 and 18 and over. Do not select any group under 13 |
| Target audience: appeal to children | No |
| News app | No, it is not a news app |
| Data safety | See the next table |
| Government app | No |
| Financial features | The app does not provide any financial features |
| Health | The app has no health features |
| Advertising ID | No, the app does not use an advertising ID |

Data safety answers:

| Question | Answer |
| --- | --- |
| Does the app collect or share any of the required user data types? | Yes |
| Is all collected data encrypted in transit? | Yes |
| Can users request that their data is deleted? | No (nothing is linked to a person or an account) |
| Data type | App activity > App interactions. Select nothing else |
| Collected or shared? | Collected. Not shared |
| Processed ephemerally? | No |
| Required or optional? | Required (users cannot turn it off) |
| Purpose | Analytics only |

If the content-rating result is anything other than the lowest age rating (Everyone, PEGI 3 or similar), stop and tell the owner.

## Part D: store listing

**Store settings**

- App category: Books & Reference
- Tags: skip unless required; if required choose the closest to "reference" or "religion"
- Email: the owner's contact email
- Website: https://two-today-halacha.vercel.app/
- Phone: leave empty

**Main store listing**

App name (limit 30 characters):

```
Two Today: Daily Halacha
```

Short description (limit 80 characters):

```
Two short Sefardi halachot a day from Yalkut Yosef, with a daily reminder.
```

Full description (limit 4000 characters):

```
Two Today gives you two short halachot every day, written for Sefardim and based on Yalkut Yosef.

Each card asks a practical question and answers it in two or three sentences. Which light do I light first on Chanukah? Which foods get Shehakol? What games can children play on Shabbat? Every card names its source and links to the original paragraph on yalkut.info, so you can learn it inside.

HOW IT WORKS
• Two cards a day. Swipe from one to the next and you are done.
• The halachot follow the Jewish year. Before each festival you learn its halachot; in between come Shabbat, brachot, tefilla, the home and kashrut, and halachot between people.
• A daily reminder at the time you choose. None on Shabbat or Yom Tov, and on Friday and Erev Yom Tov a late reminder comes early.
• Missed a day? Catch up from the Past days list, or look ahead up to a week.
• Star a card to keep it in Favourites, or share it with family and friends.
• A home-screen widget shows today's first question.

GOOD TO KNOW
• Five years of cards, from December 2026 to November 2031.
• The days follow the calendar of Eretz Yisrael.
• Plain English, two or three sentences a card.
• No ads, no account, no sign-up.

The cards are short summaries for learning. For a ruling in your own case, ask your rav.
```

Graphics: upload the icon, the feature graphic and the five phone screenshots in the order listed above. Tablet screenshots and video are optional: skip them. Save.

## Part E: closed test release

1. Go to **Test and release > Testing > Closed testing** and open the default track (often called "Closed testing - Alpha"); choose **Manage track**.
2. **Countries / regions:** add all countries and regions.
3. **Testers:** create an email list called `Two Today testers` and paste the owner's tester addresses. Feedback email: the owner's contact email. Save.
4. **Create new release.**
   - App signing: choose Play App Signing with a **Google-generated key** (the default). This means accepting terms: stop and ask the owner first.
   - Upload `daily-halacha-1.9.aab`.
   - Release name: keep the suggested name.
   - Release notes:

```
<en-GB>
First test release.
</en-GB>
```

5. Choose **Next**, then **Save**. Fix errors if you can; report any error you cannot fix, word for word. Warnings do not block the release: list them for the owner.
6. Open **Publishing overview**, tell the owner what will be sent for review, and after his yes choose **Send for review**.

If the upload is refused, copy the exact message to the owner. A bundle problem (version code, signing, target API level) needs a new file from the developer; do not try to work around it.

## Part F: testers and the 14 days

Google's review of the test release can take from a few hours to several days.

1. When the release shows as available, open the track's **Testers** tab and copy the **Join on the web** link. Give it to the owner.
2. The owner sends each tester the link with these steps:
   - Open the link while signed in to the Google account on the tester list.
   - Tap **Become a tester**.
   - Install Two Today from Google Play (not from any other download).
   - Keep it installed for at least 14 days and open it on most days.
3. On the app's Dashboard, check the counter for opted-in testers. The 14 days only count while at least 12 testers are opted in. Tell the owner the count and the date the 14 days will be complete.

## Part G: production

1. When the Dashboard shows the closed-test requirement as met, choose **Apply for production**.
2. The form asks about the test (how testers were found, what feedback they gave, what was changed, why the app is ready). **Stop and ask the owner for the real answers.** Do not write these from imagination. Facts you may use: the app's purpose and audience are in "Facts about the app"; expected audience is English-speaking Sefardi Jews who want a short daily halacha.
3. Google normally answers within about a week. When production access is granted, go to **Production**:
   - Countries / regions: all.
   - **Create new release**, choose **Add from library** and pick the same bundle (1.9, version code 10), unless the developer has supplied a newer one.
   - Release notes:

```
<en-GB>
First release.
</en-GB>
```

   - **Next**, **Save**, then, after the owner's yes, send for review and roll out to 100%.
4. When the app is live, give the owner the store link: https://play.google.com/store/apps/details?id=com.twotoday.app

## Report back

Finish with: what is done, what is waiting on Google, what is waiting on the owner, every warning the console showed, and the tester link.
