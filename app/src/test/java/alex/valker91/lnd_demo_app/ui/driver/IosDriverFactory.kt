package alex.valker91.lnd_demo_app.ui.driver

import io.appium.java_client.ios.IOSDriver
import org.openqa.selenium.remote.DesiredCapabilities
import java.net.URL

object IosDriverFactory {

    /**
     * iOS capabilities are intentionally driven by system properties to keep the repo flexible.
     *
     * Required at runtime (examples):
     * -Dappium.serverUrl=http://127.0.0.1:4723
     * -Dios.platformVersion=17.5
     * -Dios.deviceName=iPhone 15
     * -Dios.udid=auto
     * -Dios.bundleId=com.yourcompany.yourapp   (when testing an installed app)
     * OR
     * -Dios.app=/absolute/path/to/app.app|.ipa
     *
     * Optional:
     * -Dios.automationName=XCUITest
     * -Dios.noReset=true
     */
    fun create(): IOSDriver {
        val serverUrl = System.getProperty("appium.serverUrl", "http://127.0.0.1:4723")

        val caps = DesiredCapabilities()
        caps.setCapability("platformName", "iOS")
        caps.setCapability("appium:automationName", System.getProperty("ios.automationName", "XCUITest"))

        System.getProperty("ios.platformVersion")?.let { caps.setCapability("appium:platformVersion", it) }
        System.getProperty("ios.deviceName")?.let { caps.setCapability("appium:deviceName", it) }
        System.getProperty("ios.udid")?.let { caps.setCapability("appium:udid", it) }

        // One of these is typically required
        System.getProperty("ios.bundleId")?.let { caps.setCapability("appium:bundleId", it) }
        System.getProperty("ios.app")?.let { caps.setCapability("appium:app", it) }

        caps.setCapability("appium:noReset", System.getProperty("ios.noReset", "false").toBoolean())
        caps.setCapability("appium:newCommandTimeout", 120)

        return IOSDriver(URL(serverUrl), caps)
    }
}
