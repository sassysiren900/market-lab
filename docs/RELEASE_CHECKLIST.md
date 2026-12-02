# Release checklist
## Product and policy
- [ ] Keep Android Play Store build strictly educational; no binary-options trading, order placement, wagering/staking, broker companion features, or binary-options promotional call-to-action.
- [ ] Review current Google Play Financial Services and all other applicable policies.
- [ ] Obtain qualified legal review for Kenya and every other target jurisdiction.
- [ ] Do not claim signals, forecasts, or profits are accurate or guaranteed.
## Publisher and privacy
- [ ] Insert legal publisher name and support/privacy email.
- [ ] Publish privacy policy and terms at stable HTTPS URLs.
- [ ] Confirm actual data flows match privacy policy after any code changes.
- [ ] Complete Play Console Data safety and Financial features declarations as applicable; answer truthfully.
## Quality
- [ ] Test Android on current and older supported OS versions.
- [ ] Test screen readers, text scaling, contrast, keyboard navigation, and offline behavior.
- [ ] Test local journal persistence and deletion.
- [ ] Run Android lint, dependency/security scan, and release build checks.
- [ ] Verify app icon, screenshots, app name, descriptions, and links.
## Signing and deployment
- [ ] Generate and securely back up a production signing key.
- [ ] Build and test signed APK/AAB.
- [ ] Host website and policy pages over HTTPS.
- [ ] Configure domain, TLS, backups, and uptime monitoring.
- [ ] Complete store review and do not promise approval.
## Added in review
- [ ] Confirm the current Play target API level requirement and raise `targetSdk`/`compileSdk` (and the Android Gradle Plugin) if needed; re-test edge-to-edge layout.
- [ ] Remove "Binary Trading Pro" and any binary-options wording from the developer name, listing text, screenshots, website and domain used for the Play listing; reviewers look at all of them.
- [ ] Check that the publisher website and policy URLs do not link to or promote any binary-options broker.
- [ ] Declare the app as a non-trading, educational tool in the Financial features form; do not select options that do not apply.
- [ ] Replace every `[INSERT ...]` placeholder in `docs/` and re-run the HTML conversion (see README).
