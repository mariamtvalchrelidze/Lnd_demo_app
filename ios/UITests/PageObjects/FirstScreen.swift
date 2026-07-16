import Foundation
import XCTest

final class FirstScreen {

    private let app: XCUIApplication

    init(app: XCUIApplication) {
        self.app = app
    }

    private var accountNumberField: XCUIElement { app.textFields[A11yId.accountNumberField] }
    private var getBalancesButton: XCUIElement { app.buttons[A11yId.getBalancesButton] }
    private var openSecondScreenButton: XCUIElement { app.buttons[A11yId.openSecondScreenButton] }

    @discardableResult
    func enterAccountNumber(_ number: String) -> FirstScreen {
        Waits.waitForHittable(accountNumberField)
        accountNumberField.tap()
        accountNumberField.typeText(number)
        return self
    }

    @discardableResult
    func tapGetBalances() -> FirstScreen {
        Waits.waitForHittable(getBalancesButton)
        getBalancesButton.tap()
        return self
    }

    func openSecondScreen() -> SecondScreen {
        Waits.waitForHittable(openSecondScreenButton)
        openSecondScreenButton.tap()
        return SecondScreen(app: app)
    }

    // MARK: - Assertions

    /// Attempts to find a network error message in a robust way (alert OR label).
    func isNetworkErrorShown(expectedSubstring: String) -> Bool {
        // 1) Alert
        let alert = app.alerts.element(boundBy: 0)
        if alert.exists {
            let text = (alert.staticTexts.allElementsBoundByIndex.map { $0.label }).joined(separator: " ")
            if text.localizedCaseInsensitiveContains(expectedSubstring) { return true }
        }

        // 2) Inline label by id
        let errorLabel = app.staticTexts[A11yId.errorMessageLabel]
        if errorLabel.exists, errorLabel.label.localizedCaseInsensitiveContains(expectedSubstring) {
            return true
        }

        // 3) Any static text containing substring
        let predicate = NSPredicate(format: "label CONTAINS[c] %@", expectedSubstring)
        let anyText = app.staticTexts.containing(predicate).element(boundBy: 0)
        return anyText.exists
    }
}
