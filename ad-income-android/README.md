# Ad Income Hub (Android)

A small informational Android app with policy-conscious AdMob placements.

## Included
- Kotlin Android app (no cross-platform runtime required).
- Adaptive anchored banner ad.
- Interstitial ad only at a content transition, after several user-initiated navigation actions and with a cooldown.
- Official Google test ad unit IDs by default.
- Privacy-policy starter page.
- GitHub Actions workflow to build and upload a debug APK artifact.

## Build
Open this folder in Android Studio, or run:

```bash
gradle :app:assembleDebug
```

The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Before publishing or earning revenue
1. Create an AdMob account and register the app.
2. Replace the sample App ID in `app/src/main/AndroidManifest.xml`.
3. Replace the sample banner and interstitial IDs in `MainActivity.kt`.
4. Configure Google's consent messaging / UMP for regions where consent is required, and complete the Data safety and ads declarations in Play Console.
5. Publish a complete privacy policy with a real support contact and verify it matches actual SDK data practices.
6. Test with Google's test ads. Never click your own live ads, buy low-quality traffic, automate impressions, or ask users to click ads.
7. Create a signed release AAB for Play Console. A debug APK is for testing only.

## Revenue
Ad revenue is reported in AdMob. It depends on genuine users, geography, ad demand, fill, viewability and advertiser bids. This app does not promise or fabricate earnings. AdMob does not permit ads on apps that compensate users for viewing/clicking Google ads.
