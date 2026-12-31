# LoanLens for Android

Open this folder from a complete repository checkout. The build copies the parent calculator and icon into the app. No website deployment is needed. Android WebView stores saved loans separately from Chrome. Use a current Android System WebView with HTML dialog support.

## Test build

With JDK 17, Gradle 8.11.1 and Android SDK 35 installed, run from the repository root

    gradle -p android assembleDebug
    adb install -r android/build/outputs/apk/debug/*.apk

On pushes to android-loanlens the LoanLens Android workflow also builds a debug APK. Download LoanLens-Android from a successful run and extract it. Fresh CI runners use different debug keys. Keep test data expendable because changing keys can require uninstalling the previous build and clearing saved loans. Use a stable private signing key before distribution.

## Device checks

- Start in airplane mode and calculate an EMI. Compare against the web version with the same inputs.
- Check ₹104,000 less ₹30,000 in dealer quotes. Expect ₹74,000 before fees.
- Save a comparison, restart, restore and delete it. Check private mode separately.
- Export both formats, cancel once, then save and open each file. Check totals.
- Share a summary, dismiss the chooser, rotate and check Back closes the top dialog.
