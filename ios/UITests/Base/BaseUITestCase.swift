import Foundation
import XCTest

final class BaseUITestCase: XCTestCase {

    let app = XCUIApplication()

    override func setUpWithError() throws {
        continueAfterFailure = false

        app.launchArguments += LaunchConfiguration.launchArguments
        app.launchEnvironment = LaunchConfiguration.launchEnvironment

        // If bundleIdentifier is set, we can launch a specific app (preferred).
        // Otherwise, the runner will launch whatever is configured in the test scheme.
        if !LaunchConfiguration.bundleIdentifier.isEmpty {
            app.bundleIdentifier = LaunchConfiguration.bundleIdentifier
        }

        app.launch()
    }

    override func tearDownWithError() throws {
        if app.state == .runningForeground {
            app.terminate()
        }
    }
}
