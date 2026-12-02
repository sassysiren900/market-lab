# Market Lab — Publication Package
## Included
- `website/`: responsive educational web application (synthetic market data only).
- `android/`: Android Studio WebView wrapper. It bundles `website/` as its assets, so there is one copy of the app code.
- `branding/app-icon.png`: generated app icon.
- `docs/`: Markdown sources for the privacy policy, risk disclosure, terms, store listing and release checklist. HTML versions for the app and website are in `website/docs/`.
- `SOURCE_OVERVIEW.md`: architecture and build notes.

## Important distribution limitation
Google Play's Financial Services policy states that apps providing users the ability to trade binary options are not allowed. This package therefore uses a neutral educational product surface called **Market Lab**: it has no binary CALL/PUT order flow, broker links, stake/wager functionality, broker login, or real-money execution. Do not reintroduce those features in a Play Store build without a fresh policy/legal review. See: https://support.google.com/googleplay/android-developer/answer/9876821

This package is a preparation artifact, not a store approval or legal compliance certification. Google can change or interpret policies and reviews case-by-case.

## Run the website
Open `website/index.html` in a modern browser, or host the complete `website/` folder on an HTTPS static host. The website folder contains its own icon and copies of the policy documents. For production, publish the policy documents at stable public HTTPS URLs and update the links.

## Build Android APK
1. Install Android Studio and a compatible JDK (JDK 17 is generally suitable for current Android Gradle Plugin releases).
2. Open the `android/` folder as a project.
3. Allow Gradle sync and install Android SDK Platform 35 / Build Tools as requested.
4. Test on multiple Android versions and screen sizes.
5. Build > Build Bundle(s) / APK(s) > Build APK(s) for a test APK.
6. For release, create a secure signing key, keep it offline/backed up, configure release signing, run lint and device tests, then build a signed APK or AAB.
7. Do not upload to Google Play until the app and store listing have been checked against current policy and all declarations completed.

The current environment did not compile/sign an APK. No APK is included. Never distribute an unsigned debug APK as a production release.

## Before public release
Replace every `[INSERT ...]` placeholder in `docs/*.md`, regenerate the HTML with `pandoc docs/NAME.md -s --css=docs.css -o website/docs/NAME.html` (copy the header/back-link pattern from the existing files), add publisher contact details, publish privacy/terms pages, conduct legal review for each target country, complete security/accessibility/device testing, and verify all store requirements.

## Naming
The publisher/brand name "Binary Trading Pro" was removed from the app, manifest, icon text and listing copy. Use a neutral name for the Play developer account and website too; a binary-options name on the listing or linked site can trigger the policy this package is designed to avoid.
