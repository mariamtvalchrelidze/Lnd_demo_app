package alex.valker91.lnd_demo_app.ui.fitnesse

import alex.valker91.lnd_demo_app.ui.driver.IosDriverFactory

/**
 * FitNesse fixture used in SuiteSetUp / SetUp tables for iOS runs.
 */
class IosAppiumSetup {

    fun startDriver(): Boolean {
        AppiumContext.driver = IosDriverFactory.create()
        return AppiumContext.driver != null
    }
}
