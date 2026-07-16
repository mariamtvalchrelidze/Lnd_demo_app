# iOS FitNesse/Appium tests

This repository originally contained only Android-oriented FitNesse-style fixtures that drive an **Appium AndroidDriver**.

This change adds a minimal iOS automation layer using **Appium + IOSDriver** while keeping the same Kotlin/JVM test ecosystem.

## What was added

- iOS driver factory: `IosDriverFactory.kt`
- iOS setup/teardown fixtures: `IosAppiumSetup.kt`, `IosAppiumTeardown.kt`
- iOS page objects: `IosFirstPage.kt`, `IosSecondPage.kt`
- iOS FitNesse fixtures (converted from Android):
  - `AccountBalanceNegativeIosTest.kt`
  - `NetworkSpeedPositiveIosTest.kt`

## Runtime configuration

Run with system properties (examples):

```bash
./gradlew test \
  -Dappium.serverUrl=http://127.0.0.1:4723 \
  -Dios.deviceName="iPhone 15" \
  -Dios.platformVersion=17.5 \
  -Dios.udid=auto \
  -Dios.automationName=XCUITest \
  -Dios.bundleId=com.yourcompany.yourapp
```

Alternatively provide an `.app`/`.ipa`:

```bash
./gradlew test \
  -Dappium.serverUrl=http://127.0.0.1:4723 \
  -Dios.deviceName="iPhone 15" \
  -Dios.platformVersion=17.5 \
  -Dios.app=/absolute/path/to/MyApp.app
```

### Network conditioning note

The Android test uses `adb emu network speed <profile>`.
There is no equivalent built-in CLI for the iOS simulator in this repo.

`NetworkSpeedPositiveIosTest` currently **logs** the requested profile but does not enforce it.
If you need real network shaping in CI, consider:

- Apple **Network Link Conditioner** profiles; or
- running the simulator traffic through a proxy (Charles/mitmproxy) with throttling; or
- using a device farm solution with network shaping.

## Selectors / accessibility ids

Android page objects used resource ids like `etAccountNumber`, `btnGetBalances`, `fabAction`, `button`.

For iOS, the page objects currently assume the iOS app exposes matching accessibility identifiers.
These are marked with `TODO` in the code:

- `etAccountNumber`
- `btnGetBalances`
- `fabAction`
- `button`

Update them to match the iOS app under test.

## FitNesse pages

The repo does not include `*.wiki` pages.
If you have a FitNesse server, reference these fixtures from your pages:

- `alex.valker91.lnd_demo_app.ui.fitnesse.IosAppiumSetup`
- `alex.valker91.lnd_demo_app.ui.fitnesse.IosAppiumTeardown`
- `alex.valker91.lnd_demo_app.ui.fitnesse.ios.AccountBalanceNegativeIosTest`
- `alex.valker91.lnd_demo_app.ui.fitnesse.ios.NetworkSpeedPositiveIosTest`
