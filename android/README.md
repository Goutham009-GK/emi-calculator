# LoanLens for Android

Open this folder from a complete repository checkout. The build copies the parent calculator and icon into the app. No website deployment is needed. Android WebView stores saved loans separately from Chrome. Use a current Android System WebView with HTML dialog support.

## Test build

With JDK 17, Gradle 8.11.1 and Android SDK 35 installed, run from the repository root

    gradle -p android assembleDebug
    adb install -r android/build/outputs/apk/debug/*.apk

On relevant pushes to android-loanlens, GitHub Actions builds LoanLens-Preview when both signing secrets are absent. Each preview has its own package ID and empty storage. It can coexist with the old app. Never uninstall a data-bearing app to install a preview. Local debug builds use the developer machine's debug keystore.

## Set up update signing once

For the repository owner on a trusted computer with Python 3, JDK 17 and an authenticated GitHub CLI with permission to manage repository Actions secrets, open the android-loanlens checkout and run

    python3 android/setup-signing.py

This creates or reuses ~/.loanlens-signing/loanlens.p12 outside the checkout. Keep an encrypted backup and the password in a password manager. Review the target repository and confirm the upload locally. The script refuses to overwrite existing signing secrets. If an upload is interrupted, restore the missing value using the original file or password. Do not rotate the key between versions.

The workflow reads LOANLENS_KEYSTORE_BASE64 and LOANLENS_PASSWORD. With both set it builds a release APK signed with the loanlens alias. A partial configuration fails the build. Protect access to workflows, build scripts and Actions secrets before enabling release signing. Do not put the keystore or password in Git, logs or chat. The next push affecting Android source, Gradle, the web assets or the APK workflow runs the build. Production version codes use 100 plus the APK workflow run number. Preserve this counter or raise the offset when replacing the workflow.

A new signing key cannot update the old debug package in place. Keep any old installation containing data. Preview and release storage are separate. Verify two consecutive signed releases and saved records on a spare device before distribution.

## Device checks

- Start in airplane mode and calculate an EMI. Compare against the web version with the same inputs.
- Check ₹104,000 less ₹30,000 in dealer quotes. Expect ₹74,000 before fees.
- Save a comparison, restart, restore and delete it. Check private mode separately.
- Export both formats, cancel once, then save and open each file. Check totals.
- Share a summary, dismiss the chooser, rotate and check Back closes the top dialog.
