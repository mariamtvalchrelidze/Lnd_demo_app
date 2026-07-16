# Native iOS UI Tests (XCTest/XCUITest)

This folder contains a **native iOS UI testing project** implemented with:

- Swift
- XCTest / XCUITest
- Page Object Model

The tests are derived from the **Android FitNesse fixtures** in:

- `app/src/test/java/alex/valker91/lnd_demo_app/ui/fitnesse/AccountBalanceNegativeTest.kt`
- `app/src/test/java/alex/valker91/lnd_demo_app/ui/fitnesse/NetworkSpeedPositiveTest.kt`

## Covered behaviour

### Account balance (negative)

1. User enters an account number.
2. User taps **Get Balances**.
3. App shows a network error message.

Android asserts a toast containing a connection failure string.
On iOS we assert that a visible error message is shown (alert/banner/label) containing a stable substring.

### Network speed (positive)

1. User navigates to the second screen.
2. User taps the main button.
3. App shows a success message.

Android also changes the emulator network speed via `adb emu network speed <profile>`.
There is no equivalent built-in CLI here for the iOS Simulator; the iOS test logs the requested profile but does not enforce it.

## Running

Open `ios/LndDemoUITests.xcodeproj` and run the `LndDemoUITests` scheme against an iOS Simulator.

Or via CLI:

```bash
xcodebuild \
  -project ios/LndDemoUITests.xcodeproj \
  -scheme LndDemoUITests \
  -destination 'platform=iOS Simulator,name=iPhone 15,OS=latest' \
  test
```

## Configuration

The app under test bundle id is configured in `LaunchConfiguration.swift`.

Update:

- `LaunchConfiguration.bundleIdentifier`

## Accessibility identifiers

These tests rely on iOS accessibility identifiers which are **not present in this Android-only repo**.
They are currently placeholders marked with `TODO: Verify Accessibility Identifier`.

Expected identifiers (mirroring Android ids):

- `etAccountNumber`
- `btnGetBalances`
- `fabAction`
- `button`

Update them to match the iOS app.
