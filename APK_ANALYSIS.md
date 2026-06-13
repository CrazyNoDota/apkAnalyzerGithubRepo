# APK Extraction Notes

APK analyzed: `kz.oigroup.sapar-42_arm64-v8a.apk`

## Output Directories

- `decoded_apk/`: Apktool output with decoded manifest, resources, assets, and smali.
- `jadx_source/`: JADX Java-like decompilation using original obfuscated package names.
- `jadx_deobf_source/`: JADX Java-like decompilation with deobfuscation aliases enabled.
- `.tools/`: local JDK and JADX binaries used for extraction.

## Counts

- Apktool smali files: 2433
- Apktool resource files: 107
- JADX Java files: 2334

JADX finished with 6 decompilation errors. Those errors are localized to methods that JADX could not fully reconstruct; the remaining Java output was generated.

## Main App Artifacts

- Package name: `kz.oigroup.sapar`
- App label: `sapar`
- Main activity: `kz.oigroup.sapar.MainActivity`
- Decompiled main activity:
  - `jadx_source/sources/kz/oigroup/sapar/MainActivity.java`
  - `jadx_deobf_source/sources/kz/oigroup/sapar/MainActivity.java`
- Decoded manifest:
  - `decoded_apk/AndroidManifest.xml`

`MainActivity` is small and mostly logs incoming intent flags/data with tag `EGOV_DEBUG`. Most of the app logic is not present as normal Java/Kotlin classes.

## Flutter Split Notes

This APK contains Flutter assets but does not contain `libapp.so` or `libflutter.so`.

Present Flutter assets:

- `decoded_apk/assets/flutter_assets/AssetManifest.bin`
- `decoded_apk/assets/flutter_assets/FontManifest.json`
- `decoded_apk/assets/flutter_assets/NativeAssetsManifest.json`
- `decoded_apk/assets/flutter_assets/assets/translations/ru.json`
- `decoded_apk/assets/flutter_assets/assets/translations/kk.json`
- Flutter fonts and shaders under `decoded_apk/assets/flutter_assets/`

Because the APK has no Flutter native app library, original Dart source cannot be reconstructed from this split alone. If there are other APK splits or the base APK, analyze them too, especially any file containing `lib/arm64-v8a/libapp.so`.

## Configuration Found

From `decoded_apk/res/values/strings.xml`:

- Firebase project id: `maxutov-58455`
- Firebase database URL: `https://maxutov-58455.firebaseio.com`
- Firebase storage bucket: `maxutov-58455.firebasestorage.app`
- Google app id: `1:515373127542:android:c92d5829cbddf4a72b0c57`
- Default web client id: `515373127542-dp4v8q1bp87llhmn1ffv23klcijar8vt.apps.googleusercontent.com`
- Google API key: present in `strings.xml`

Deep link from `decoded_apk/AndroidManifest.xml`:

- Scheme: `sapar`
- Host: `tps-public.silt.kz`
- Path prefix: `/mobile-deep-link`

## Notable Components

Manifest declares:

- `android.permission.INTERNET`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.WAKE_LOCK`
- `android.permission.RECEIVE_BOOT_COMPLETED`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.POST_NOTIFICATIONS`
- `com.android.vending.BILLING`
- Firebase Messaging services/receivers/providers
- Billing client proxy activities
- Play Integrity / PairIP license-check classes under `com.pairip`

PairIP entry points:

- `jadx_deobf_source/sources/com/pairip/application/Application.java`
- `jadx_deobf_source/sources/com/pairip/licensecheck/LicenseClient.java`
- `jadx_deobf_source/sources/com/pairip/licensecheck/LicenseActivity.java`

## Useful Search Commands

```bash
rg -n "EGOV_DEBUG|tps-public|firebase|Billing|LicenseClient|plugins.flutter.io" decoded_apk jadx_source jadx_deobf_source
rg -n "https?://|api\\.|token|secret|password|client_id|baseUrl|base_url" decoded_apk jadx_source jadx_deobf_source
find jadx_deobf_source/sources/kz jadx_deobf_source/sources/com/pairip -type f -name '*.java' -print
```
