package alex.valker91.lnd_demo_app.ui.page.ios

import io.appium.java_client.AppiumDriver
import io.appium.java_client.MobileBy
import io.appium.java_client.pagefactory.iOSXCUITFindBy
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class IosFirstPage(private val driver: AppiumDriver) : IosAbstractPage(driver) {

    /**
     * TODO: replace with real accessibility ids from the iOS app.
     * On Android these map to resource ids: etAccountNumber, btnGetBalances, fabAction
     */
    @iOSXCUITFindBy(accessibility = "etAccountNumber")
    private val accountNumberField: WebElement? = null

    @iOSXCUITFindBy(accessibility = "btnGetBalances")
    private val getBalancesButton: WebElement? = null

    @iOSXCUITFindBy(accessibility = "fabAction")
    private val openSecondPageButton: WebElement? = null

    fun sendTextToAccountNumber(text: String): IosFirstPage {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(accountNumberField))
        accountNumberField?.click()
        accountNumberField?.clear()
        accountNumberField?.sendKeys(text)
        return this
    }

    fun tapGetBalances(): IosFirstPage {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(getBalancesButton))
        getBalancesButton?.click()
        return this
    }

    fun openSecondPage(): IosSecondPage {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(openSecondPageButton))
        openSecondPageButton?.click()
        return IosSecondPage(driver)
    }

    /**
     * iOS has no system Toast like Android.
     * Most apps show an alert, a snackbar-like view, or a label.
     *
     * This implementation is best-effort:
     * 1) Look for an XCUIElementTypeAlert.
     * 2) Otherwise search the page source for text snippets.
     */
    fun isNetworkErrorShown(expectedSubstring: String): Boolean {
        val wait = WebDriverWait(driver, Duration.ofSeconds(10))

        val alertLocator: By = MobileBy.iOSClassChain("**/XCUIElementTypeAlert")
        val hasAlert = try {
            wait.until(ExpectedConditions.presenceOfElementLocated(alertLocator))
            true
        } catch (_: Throwable) {
            false
        }

        if (hasAlert) {
            val alertText = driver.findElement(alertLocator).text ?: ""
            return alertText.contains(expectedSubstring)
        }

        // Fallback: page source contains the expected message
        return (driver.pageSource ?: "").contains(expectedSubstring)
    }
}
