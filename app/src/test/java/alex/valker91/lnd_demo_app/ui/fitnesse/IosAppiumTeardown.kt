package alex.valker91.lnd_demo_app.ui.fitnesse

/**
 * FitNesse fixture used in TearDown tables for iOS runs.
 */
class IosAppiumTeardown {

    fun stopDriver(): Boolean {
        val driver = AppiumContext.driver
        return try {
            driver?.quit()
            AppiumContext.driver = null
            true
        } catch (t: Throwable) {
            false
        }
    }
}
