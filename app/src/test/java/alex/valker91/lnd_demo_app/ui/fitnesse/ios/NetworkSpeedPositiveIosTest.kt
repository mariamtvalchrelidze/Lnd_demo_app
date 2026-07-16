package alex.valker91.lnd_demo_app.ui.fitnesse.ios

import alex.valker91.lnd_demo_app.ui.fitnesse.AppiumContext
import alex.valker91.lnd_demo_app.ui.fitnesse.IosAppiumSetup
import alex.valker91.lnd_demo_app.ui.fitnesse.IosAppiumTeardown
import alex.valker91.lnd_demo_app.ui.page.ios.IosFirstPage

// iOS equivalent for: NetworkSpeedPositiveTest
class NetworkSpeedPositiveIosTest {

    private var speed: String = ""

    fun setSpeed(speed: String) {
        this.speed = speed
    }

    fun isSuccessToastShown(): Boolean {
        // Keep parity with Android test which self-manages driver lifecycle.
        val setup = IosAppiumSetup()
        setup.startDriver()

        val driver = AppiumContext.driver ?: throw IllegalStateException("Driver is not started")

        try {
            // iOS simulator network conditioning is not the same as Android emulator adb.
            // We keep the input for FitNesse tables but do not hard-fail.
            applyNetworkConditioningIfPossible(speed)

            val startTime = System.currentTimeMillis()

            val successShown = IosFirstPage(driver)
                .openSecondPage()
                .tapAction()
                .isSuccessMessageShown("Success")

            val durationMs = System.currentTimeMillis() - startTime
            System.err.println("Log: result received in $durationMs ms for speed=$speed")

            return successShown
        } finally {
            IosAppiumTeardown().stopDriver()
        }
    }

    private fun applyNetworkConditioningIfPossible(profile: String) {
        // TODO: Implement via Apple Network Link Conditioner (if enabled) or a proxy in CI.
        // For now we log only to preserve FitNesse table contract.
        System.err.println("Log: (iOS) requested network profile: $profile. No-op by default.")
    }
}
