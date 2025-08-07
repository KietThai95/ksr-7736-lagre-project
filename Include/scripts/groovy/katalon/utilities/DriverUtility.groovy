package katalon.utilities

import java.util.concurrent.TimeUnit
import katalon.fw.lib.KEventHandler
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.remote.DesiredCapabilities
import org.openqa.selenium.remote.RemoteWebDriver
import org.openqa.selenium.support.events.EventFiringDecorator
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.driver.WebUIDriverType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.util.WebDriverPropertyUtil

import internal.GlobalVariable


public class DriverUtility {
	private static String remoteWebServerUrl
	private static Map<String, Object> props
	private static DesiredCapabilities caps

	public static openDriverWithExtension() {

		ChromeOptions options = new ChromeOptions()


		String filePath = RunConfiguration.getProjectDir() + "//Plugins//elnoebihidlheoapfooeobbpmjgebpcj_main.crx"
		options.addExtensions(new File(filePath))

		DesiredCapabilities capabilities = new DesiredCapabilities()
		capabilities.setCapability(ChromeOptions.CAPABILITY, options)

		WebDriver driver = DriverFactory.openWebDriver(WebUIDriverType.fromStringValue("Chrome"), capabilities)
		DriverFactory.changeWebDriver(driver)
	}

	/**
	 * This is to workaround for the issue that KRE can not run tests (Remote Driver) and run slowly (Chrome Driver) from the test case #52
	 */
	public static void openBrowser() {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebDriver eventDriver = new EventFiringDecorator<>(new KEventHandler()).decorate(DriverFactory.getWebDriver())
		DriverFactory.changeWebDriverWithoutLog(eventDriver)
	}

	public static def openTestCloudDesktopBrowserOn(String os, String browser, String browserVerison, String orgId, boolean usingTunnel, String tunnelId) {
		String remoteWebServerUrl = "https://token:${GlobalVariable.encodedToken}@${GlobalVariable.testCloudUrl.replace('https://', '').replace('/', '')}/hub"
		Map<String, Object> props = [
			"browserName": browser,
			"browserVersion": browserVerison,
			"os": os,
			"katalon:option": [
				"usingTunnel": usingTunnel,
				"organizationId": orgId,
				"tunnelId": tunnelId
			]
		]
		DesiredCapabilities caps = WebDriverPropertyUtil.toDesireCapabilities(props, WebUIDriverType.REMOTE_WEB_DRIVER)
		WebDriver currentDriver = DriverFactory.getWebDriver()
		WebDriver newDriver = new  RemoteWebDriver(new  URL(remoteWebServerUrl), caps);

		newDriver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS)
		DriverFactory.changeWebDriver(newDriver)
		return [currentDriver, newDriver]
	}
}
