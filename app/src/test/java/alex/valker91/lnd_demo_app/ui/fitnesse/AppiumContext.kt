package alex.valker91.lnd_demo_app.ui.fitnesse

import io.appium.java_client.AppiumDriver

object AppiumContext {
    /**
     * Shared by FitNesse fixtures.
     * Android fixtures set AndroidDriver, iOS fixtures set IOSDriver.
     */
    var driver: AppiumDriver? = null
}
