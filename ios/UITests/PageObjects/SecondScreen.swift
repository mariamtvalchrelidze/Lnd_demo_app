import Foundation
import XCTest

final class SecondScreen {

    private let app: XCUIApplication

    init(app: XCUIApplication) {
        self.app = app
    }

    private var mainButton: XCUIElement { app.buttons[A11yId.secondScreenButton] }

    @discardableResult
    func tapMainButton() -> SecondScreen {
        Waits.waitForHittable(mainButton)
        mainButton.tap()
        return self
    }

    func isSuccessMessageShown(expectedSubstring: String = "Success") -> Bool {
        // Some apps show alerts; others show a transient label/bottom sheet.
        let alert = app.alerts.element(boundBy: 0)
        if alert.exists {
            let text = (alert.staticTexts.allElementsBoundByIndex.map { $0.label }).joined(separator: " ")
            if text.localizedCaseInsensitiveContains(expectedSubstring) { return true }
        }

        let successLabel = app.staticTexts[A11yId.successMessageLabel]
        if successLabel.exists, successLabel.label.localizedCaseInsensitiveContains(expectedSubstring) {
            return true
        }

        let predicate = NSPredicate(format: "label CONTAINS[c] %@", expectedSubstring)
        let anyText = app.staticTexts.containing(predicate).element(boundBy: 0)
        return anyText.exists
    }
}
