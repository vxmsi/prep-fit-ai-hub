# Coin Mint Android preview

This is a native Android preview app. It currently contains a UI shell only.

## Build
The GitHub Actions workflow at `.github/workflows/coin-mint-apk.yml` builds a debug APK and uploads it as an artifact.

## Before real monetisation
- Create and verify an AdMob app and use Google's official test ad units during development.
- Add a secure backend, authentication, server-side reward validation and abuse prevention.
- Never credit coins just because the client says an ad was watched. Use the supported ad reward verification flow.
- Add a published rewards policy, privacy policy, eligibility rules and support contact.
- Add a server-side withdrawal ledger and manual/admin approval workflow before enabling UPI payouts.
- Do not promise unlimited ads or guaranteed income. Ad serving and earnings depend on policy, inventory and user activity.
