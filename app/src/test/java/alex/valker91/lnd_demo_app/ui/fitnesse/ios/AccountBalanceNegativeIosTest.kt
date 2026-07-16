package alex.valker91.lnd_demo_app.ui.fitnesse.ios

import alex.valker91.lnd_demo_app.ui.fitnesse.AppiumContext
import alex.valker91.lnd_demo_app.ui.page.ios.IosFirstPage

// iOS equivalent for: AccountBalanceNegativeTest
// FitNesse page can call: |script|AccountBalanceNegativeIosTest|
class AccountBalanceNegativeIosTest {

    private var accountNumberToTest: String = ""

    fun setAccountNumber(numberFromTable: String) {
        this.accountNumberToTest = numberFromTable
    }

    fun isNetworkErrorShown(): Boolean {
        val driver = AppiumContext.driver ?: throw IllegalStateException("Driver is not started")

        // Android expects a very specific socket error; for iOS we keep the business intent:
        // "a network error should be shown".
        val expectedSubstring = System.getProperty(
            "ios.expectedNetworkErrorSubstring",
            "failed to connect"
        )

        val firstPage = IosFirstPage(driver)
            .sendTextToAccountNumber(accountNumberToTest)
            .tapGetBalances()

        return firstPage.isNetworkErrorShown(expectedSubstring)
    }
}
