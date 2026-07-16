import XCTest

final class NetworkSpeedUITests: BaseUITestCase {

    func test_secondScreenAction_showsSuccessMessage() {
        // Android FitNesse spec: NetworkSpeedPositiveTest
        // - (android only) changes emulator network speed
        // - navigate to second page
        // - tap button
        // - verify Success toast shown

        let requestedSpeedProfile = "lte" // mirrors FitNesse table input
        XCTContext.runActivity(named: "Network shaping") { activity in
            activity.add(XCTAttachment(string: "Requested network speed profile: \(requestedSpeedProfile).\nTODO: Apply iOS network shaping if needed."))
        }

        let second = FirstScreen(app: app)
            .openSecondScreen()
            .tapMainButton()

        XCTAssertTrue(second.isSuccessMessageShown(expectedSubstring: "Success"))
    }
}
