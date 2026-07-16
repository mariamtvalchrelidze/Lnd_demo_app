import XCTest

final class AccountBalanceUITests: BaseUITestCase {

    func test_accountBalance_showsNetworkError_whenConnectionFails() {
        // Android FitNesse spec: AccountBalanceNegativeTest
        // - enter account number
        // - tap Get Balances
        // - verify network error toast shown

        let accountNumberToTest = "123" // mirrors FitNesse table input

        let first = FirstScreen(app: app)
            .enterAccountNumber(accountNumberToTest)
            .tapGetBalances()

        // Keep the assertion stable: Android checks a very specific IP/port string.
        // For iOS we assert intent (network error is displayed), using a substring.
        let expectedSubstring = "failed to connect"
        XCTAssertTrue(
            first.isNetworkErrorShown(expectedSubstring: expectedSubstring),
            "Expected a network error containing '\(expectedSubstring)'"
        )
    }
}
