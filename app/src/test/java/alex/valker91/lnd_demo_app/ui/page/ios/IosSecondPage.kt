package alex.valker91.lnd_demo_app.ui.page.ios

import io.appium.java_client.AppiumDriver
import io.appium.java_client.MobileBy
import io.appium.java_client.pagefactory.iOSXCUITFindBy
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class IosSecondPage(private val driver: AppiumDriver) : IosAbstractPage(driver) {

    /**
     * TODO: replace with real accessibility ids from the iOS app.
     * On Android this maps to resource id: button
     */
    @iOSXCUITFindBy(accessibility = "button")
    private val actionButton: WebElement? = null

    fun tapAction(): IosSecondPage {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(actionButton))
        actionButton?.click()
        return this
    }

    fun isSuccessMessageShown(expectedSubstring: String = "Success"): Boolean {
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

        return (driver.pageSource ?: "").contains(expectedSubstring)
    }
}
