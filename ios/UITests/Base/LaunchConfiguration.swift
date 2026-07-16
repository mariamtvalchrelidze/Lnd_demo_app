import Foundation
import XCTest

/// Central place for configuring how the app is launched from UI tests.
///
/// NOTE: This repository does not contain the iOS app itself. You must point to the real app bundle id.
enum LaunchConfiguration {

    /// TODO: Confirm bundle identifier of the iOS app under test.
    static let bundleIdentifier = "com.yourcompany.LndDemoApp"

    /// Launch arguments used for UI testing.
    static let launchArguments: [String] = [
        "-uiTesting"
    ]

    /// Launch environment used for UI testing.
    static let launchEnvironment: [String: String] = [
        // Keep empty by default; add flags as needed.
    ]
}
