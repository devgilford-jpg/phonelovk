# HelloBrother Android starter

This is a simple, safe Android demo app. It displays a cybersecurity training simulation screen and an Exit button. It does not lock the device, change files, or request payment.

## Build with GitHub Actions
1. Upload the *contents* of this folder to the root of a GitHub repository.
2. Keep the `.github/workflows/build.yml` file and its folder path intact.
3. Push/commit to the `main` branch, or open **Actions** and run **Build HelloBrother APK** manually.
4. Open the successful workflow run and download the `HelloBrother-APK` artifact.
5. Extract the downloaded ZIP to get `HelloBrother.apk`.

The workflow builds a debug APK. Android may show a warning when installing an APK downloaded outside the Play Store; only install apps you trust.
