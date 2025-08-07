package katalon.pages.platform.executions

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class LiveTestPage extends BasePage<LiveTestPage> {
	def osOption = { String platformName -> return xpath("//div[contains(@class, 'osSelectionTabs')]//*[name()='svg'][@aria-label='${platformName}']/parent::span") }
	def device = { String deviceName, osVersion -> return xpath("//div[text() = '${deviceName}']/following-sibling::span//div[@class = 'osIconLabel']/span[text() = '${osVersion}']//ancestor::div[contains(@class, 'deviceSelectionBadge')]") }
	TestObject txtSearchDevice = id("devices-search-bar")
	TestObject btnStart = id("manual-start-cta")
	TestObject btnSwitchDevice = id("switch")
	TestObject btnSwitch = id("switch-btn")
	TestObject btnEndSession = id("endsession")
	TestObject btnYesEndSession = id("yesBtn")

	// mobile app
	TestObject txtSearchApp = id("uploaded-apps-search")
	TestObject btnUploadApp = xpath("//div[@id='dropdownContent-uploadApp']//button[@aria-label='Upload app']")
	TestObject inputApp = id("upload-app-file")
	TestObject btnDeleteApp = xpath("//div[contains(@class, 'newAppCardMenuFooter')]//span[text() = 'Delete App']/ancestor::button")
	TestObject btnConfirmDelete = xpath("//div[contains(@class, 'newAppCardMenuFooter')]//span[text() = 'Confirm Delete']/ancestor::button")
	def appVersion = { String version -> return xpath("//span[contains(@id, 'appcard-version')][contains(normalize-space(), '${version}')]") }

	// mobile browser
	TestObject txtBrowserURL = xpath("//input[@name='browser-url']")
	TestObject browserSelection = xpath("//div[@class='browserSelection']")

	// desktop browser
	TestObject windowsSelection = id("dropdownContent-windows")
	TestObject txtDesktopBrowserURL = xpath("//input[@name='search']")
	TestObject startDesktopBtn = xpath("//button[@aria-label='Start New Session']")
	TestObject switchDesktopBtn = xpath("//div[@aria-label='Switch']")
	TestObject switchDesktopDialog = xpath("//div[@aria-label='Switch Dialog']")
	def osDesktopOption = { String osName -> return xpath("//ul[@aria-label='OS List']//div[@class='osSelectionBadge'][contains(text(), '${osName}')]") }
	def browserOption = { String browserName -> return xpath("//ul[@aria-label='All Browsers List']//div[@id='browser_${browserName}']") }
	def versionOption = { String version -> return xpath("//div[@aria-label='Browser versions']//div[@id='version_${version}']") }
	def resolutionOption = { String resolution -> return xpath("//ul[@aria-label='Resolutions List']//div[@id='brand_${resolution}']") }

	public LiveTestPage clickLiveTestButton() {
		WebUI.click(btn("Live Testing"))
		return this
	}

	public LiveTestPage switchToSessionFrame() {
		WebUI.switchToFrame(title("Session"), 10)
		return this
	}

	public LiveTestPage selectPlatform(String platformName) {
		WebUI.click(osOption(platformName))
		return this
	}

	public LiveTestPage searchDevice(String deviceName) {
		clearTextAndSendKeys(txtSearchDevice, deviceName)
		WebUI.waitForElementVisible(xpath("//div[contains(@class, 'deviceSelecltion')][text() = '${deviceName}']"), 10)
		return this
	}

	public LiveTestPage selectDevice(String deviceName, String osVersion) {
		scrollToAndClick(device(deviceName, osVersion))
		return this
	}

	public LiveTestPage clickStartButton() {
		WebUI.click(btnStart)
		return this
	}

	public LiveTestPage clickSwitchDeviceButton() {
		try {
			WebUI.click(btnSwitchDevice)
		} catch (Exception e) {
			// work around for Firefox
			JavascriptExecutor executor = (JavascriptExecutor) DriverFactory.getWebDriver()
			executor.executeScript("arguments[0].click();", WebUI.findWebElement(btnSwitchDevice))
		}

		return this
	}

	public LiveTestPage clickSwitchButton() {
		WebUI.click(btnSwitch)
		return this
	}

	public LiveTestPage clickEndSessionButton() {
		WebUI.click(btnEndSession)
		return this
	}

	public LiveTestPage clickYesEndSessionButton() {
		WebUI.click(btnYesEndSession)
		return this
	}

	// mobile app
	public LiveTestPage clickMobileAppButton() {
		WebUI.click(btn("Mobile App"))
		return this
	}

	public LiveTestPage verifyMobileAppPageDisplayed() {
		WebUI.waitForElementVisible(id("dropDownRef__uploadApp"), 30)
		WebUI.waitForElementVisible(xpath("//div[@id='uploaded-apps-list']"), 30)
		return this
	}

	public LiveTestPage uploadApp(String filePath) {
		WebUI.uploadFile(inputApp, filePath)
		WebUI.waitForElementVisible(xpath("//div[@class='appCardProgressBar']"), 10)
		return this
	}

	public LiveTestPage waitUntilAppIsUploadedSuccessfully() {
		WebUI.waitForElementNotPresent(xpath("//div[@class='appCardProgressBar']"), 60)
		return this
	}

	public LiveTestPage searchApp(String appName) {
		clearTextAndSendKeys(txtSearchApp, appName)
		waitUntilElementVisibleWithWebDriverWait(xpath("//*[contains(text(), '${appName}')]/parent::div"), 30)
		return this
	}

	public LiveTestPage selectApp(String version) {
		WebUI.click(appVersion(version))
		return this
	}

	public LiveTestPage clickSettingButton(String version) {
		WebUI.mouseOver(appVersion(version))
		WebElement btnSetting = WebUI.findWebElement(appVersion(version)).findElement(By.xpath("//ancestor::div[contains(@class, 'newAppCard')]//img[contains(@id, 'appcardsetting')]"))
		btnSetting.click()

		return this
	}

	public LiveTestPage clickDeleteAppButton() {
		WebUI.click(btnDeleteApp)
		return this
	}

	public LiveTestPage clickConfirmDeleteButton() {
		WebUI.click(btnConfirmDelete)
		return this
	}

	public LiveTestPage verifyDeleteAppSuccessfully(String appName) {
		TestObject expectedMessage = xpath("//div[text() = '${appName} app has been deleted successfully.']")
		WebUI.verifyElementVisible(expectedMessage)
		return this
	}

	public LiveTestPage verifyAppSessionIsCreatedSuccessfully() {
		WebUI.waitForElementVisible(xpath("//div[@class='deviceSetting']/span"), 60)
		WebUI.waitForElementVisible(xpath("//button[contains(@class, 'lt-action-menu-button')]"), 60)
		return this
	}

	// mobile browser
	public LiveTestPage clickMobileBrowserButton() {
		WebUI.click(btn("Mobile Browser"))
		return this
	}

	public LiveTestPage verifyMobileBrowserPageDisplayed() {
		WebUI.waitForElementVisible(browserSelection, 30)
		WebUI.waitForElementVisible(xpath("//div[@aria-label='browser Google Chrome']"), 30)
		return this
	}

	public LiveTestPage inputURL(String url) {
		clearTextAndSendKeys(txtBrowserURL, url)
		return this
	}

	public LiveTestPage verifyMbBrowserSessionIsCreatedSuccessfully() {
		WebUI.waitForElementVisible(id("chrome-devtool"), 60)
		WebUI.waitForElementVisible(btnEndSession, 60)
		return this
	}

	// desktop browser
	public LiveTestPage clickDesktopBrowserButton() {
		WebUI.click(btn("Desktop Browser"))
		return this
	}

	public LiveTestPage verifyDesktopBrowserPageDisplayed() {
		WebUI.waitForElementVisible(windowsSelection, 30)
		WebUI.waitForElementVisible(xpath("//ul[@aria-label='OS List']//div[@class='osSelectionBadge'][contains(text(), 'Windows')]"), 30)
		return this
	}

	public LiveTestPage inputDesktopURL(String url) {
		clearTextAndSendKeys(txtDesktopBrowserURL, url)
		return this
	}

	public LiveTestPage selectOS(String osName) {
		String os = osName.split(" ")[0]
		TestObject osObject = id("dropDownButton__${os.toLowerCase()}")

		if (WebUI.findWebElement(osObject).getAttribute("aria-expanded").equals("false")) {
			WebUI.click(osObject)
		}
		WebUI.click(osDesktopOption(osName))

		return this
	}

	public LiveTestPage searchBrowserOrVersion(String name) {
		TestObject txtSearch = xpath("//div[@class='realtimeDesktopContainer__withSearch']//input")

		WebUI.scrollToElement(txtSearch, 10)
		clearTextAndSendKeys(txtSearch, name)
		return this
	}

	public LiveTestPage selectBrowser(String browserName) {
		scrollToAndClick(browserOption(browserName))
		return this
	}

	public LiveTestPage selectVersion(String version) {
		scrollToAndClick(versionOption(version))
		return this
	}

	public LiveTestPage selectResolution(String resolution) {
		scrollToAndClick(resolutionOption(resolution))
		return this
	}

	public LiveTestPage clickStartDesktopSession() {
		WebUI.click(startDesktopBtn)
		return this
	}

	public LiveTestPage verifyDesktopSessionIsCreatedSuccessfully(String browserName, String version, String osName, String resolution) {
		TestObject topbarBrowser = xpath("//div[@class='topbar__details']/div[contains(@class, 'browserName')]")
		TestObject topbarOS = xpath("//div[@class='topbar__details']/div[contains(@class, 'osDetails')]")
		TestObject topbarResolution = xpath("//div[@class='topbar__details']/div[contains(@class, 'resolutionDetails')]")

		// Verify element visible
		WebUI.waitForElementVisible(topbarBrowser, 30)
		WebUI.waitForElementVisible(topbarOS, 30)
		WebUI.waitForElementVisible(topbarResolution, 30)

		// Verify text
		WebUI.verifyElementText(topbarBrowser, browserName + " " + version)
		WebUI.verifyElementText(topbarOS, osName)
		WebUI.verifyElementText(topbarResolution, resolution)

		return this
	}

	public LiveTestPage clickSwitchDesktopBrowserBtn() {
		WebUI.click(switchDesktopBtn)
		WebUI.click(xpath("//button//span[text()='Switch']"))
		WebUI.waitForElementVisible(switchDesktopDialog, 10)
		return this
	}

	public LiveTestPage clickEndDesktopBrowserBtn() {
		WebUI.click(xpath("//div[@aria-label='End Session']"))
		return this
	}

	public LiveTestPage clickYesEndDesktopBrowserBtn() {
		WebUI.click(xpath("//button//span[text()='Yes, End Session']"))
		return this
	}
	
	public LiveTestPage waitForSwitchDesktopBtnDisplays() {
		WebUI.waitForElementVisible(switchDesktopBtn, 30)
		return this
	}
	
	public LiveTestPage waitForSwitchDialogDisappear() {
		WebUI.waitForElementNotPresent(switchDesktopDialog, 30)
		return this
	}
}
