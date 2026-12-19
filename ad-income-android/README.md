# Coin Mint — Android preview

Coin Mint is a native Android starter app for a rewards/offerwall product.

## Current preview
- Home, Earn and Wallet screens
- Planned UPI payout flow and ₹100 minimum displayed as setup information
- No fabricated balances, ad views, task completions or payouts
- No advertising SDK is included in this preview

## Important before real launch
This build is a UI preview, not a live earning or payment service. To enable real user earnings you must:
1. Sign up with an approved offerwall/rewards partner and obtain its Android integration details.
2. Add secure authentication and a server-side ledger that verifies partner postbacks. Never credit coins based only on a client-side button.
3. Connect a compliant payout provider, complete required KYC/business checks, and fund payouts.
4. Publish a privacy policy and terms, and complete applicable India legal, tax and Play Console requirements.
5. Add an owner/admin dashboard behind secure server-side authentication. Never embed admin credentials in the APK.

Google AdMob must not be used to pay users for viewing or clicking ads. Keep any ordinary AdMob placements separate from rewards and follow the current AdMob policies.

## Build APK
GitHub Actions builds a debug APK on each push affecting this folder. Open the Actions tab, select the latest Android APK workflow, and download the coin-mint-debug-apk artifact. Debug APKs are for testing; they are not signed production releases.
