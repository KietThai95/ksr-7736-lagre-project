package katalon.pages.platform.executions

import java.awt.Toolkit
import java.awt.datatransfer.DataFlavor
import java.time.Duration
import java.util.function.Function

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.FluentWait
import org.openqa.selenium.support.ui.Wait

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ApplicationPage extends BasePage<ApplicationPage> {
	TestObject uploadInput = xpath("//div[@role='dialog']//input")
	TestObject txtSearch = xpath("//input[@placeholder='Search by Application name']")
	TestObject confirmDialog = xpath("//div[@role='dialog']")
	TestObject confirmMessage = xpath("//div[@role='dialog']//div/p")
	TestObject confirmBtn = xpath("//div[@role='dialog']//div/button[text()='Delete']")
	def appStatus = { appName -> return xpath("//div[@data-field='appName'][contains(text(), '${appName}')]/following-sibling::div[@data-field='status']//span") }
	def allAppNames = xpath("//div[@role='rowgroup']//div[@data-field='appName']")
	def allAppVersions = xpath("//div[@role='rowgroup']//div[@data-field='version']")
	def allAppOS = xpath("//div[@role='rowgroup']//div[@data-field='os']//span")
	def allAppStatus = xpath("//div[@role='rowgroup']//div[@data-field='status']//span")
	def allAppIdentifies = xpath("//div[@role='rowgroup']//div[@data-field='identifier']")
	def allAppUploadedDates = xpath("//div[@role='rowgroup']//div[@data-field='uploadedDate']")
	def copyAppIdBtn = { int rowIndex -> return xpath("//div[@role='rowgroup']//div[@data-rowindex='${rowIndex}']//div[@data-field='appId']//button") }
	String readyStatus = 'READY'
	String processingStatus = 'PROCESSING'

	public ApplicationPage clickApplicationButton() {
		WebUI.click(btn('Applications'))
		return this
	}
	
	public ApplicationPage verifyApplicationPageLoadsSuccessfully() {
		WebUI.verifyElementVisible(btn('Upload Application'))
		return this
	}

	public ApplicationPage clickUploadApplication() {
		WebUI.click(btn('Upload Application'))
		return this
	}

	public ApplicationPage clickChooseFile() {
		WebUI.click(uploadInput)
		return this
	}

	public ApplicationPage uploadFile(String filePath) {
		WebUI.uploadFile(uploadInput, filePath);
		return this
	}

	public ApplicationPage uploadMultipleFiles(List<String> filePaths) {
		WebUI.sendKeys(uploadInput, filePaths.join('\n'))
		return this
	}

	public ApplicationPage closeUploadAppDialog() {
		WebUI.click(xpath("//div[@role='dialog']//button"))
		return this
	}

	public ApplicationPage waitUntilAppIsDisplayed(String appName, long timeOutInSecs) {
		String app = "//div[@data-field='appName'][contains(text(), '${appName}')]/following-sibling::div[@data-field='status']//span[text()='PROCESSING']"
		waitUntilElementVisibleWithWebDriverWait(xpath(app), timeOutInSecs)
		return this
	}

	public ApplicationPage waitUntilAppIsReady(String appName, long timeOutInSecs, long everyInSecs) {
		String actual = ''

		Wait wait = new FluentWait('').withTimeout(Duration.ofSeconds(timeOutInSecs)).pollingEvery(Duration.ofSeconds(everyInSecs))

		wait.until(new Function<String, Boolean>() {
					public Boolean apply(String str) {
						actual = WebUI.getText(appStatus(appName))

						if (actual == processingStatus) {
							return false // Still PROCESSING, continue to wait
						} else if (actual == readyStatus) {
							return true
						} else {
							// Unexpected status occurs, make the test fail
							WebUI.takeScreenshot(FailureHandling.OPTIONAL)
							throw new Exception("Status should not be ${actual}, should be ${processingStatus} or ${readyStatus}")
						}
					}
				});

		return this
	}

	public ApplicationPage waitUntilAllAppsReady(long timeOutInSecs, long everyInSecs) {
		List<String> actual = []
		List<String> unique = []
		List<WebElement> elements

		Wait wait = new FluentWait('').withTimeout(Duration.ofSeconds(timeOutInSecs)).pollingEvery(Duration.ofSeconds(everyInSecs))

		wait.until(new Function<String, Boolean>() {
					public Boolean apply(String str) {
						elements = WebUI.findWebElements(allAppStatus, 30)
						actual = elements.collect { it.getText() }
						unique = actual.toUnique().sort()

						if (unique.size() == 1 && actual[0] == readyStatus) {
							return true // All apps are READY
						}
						if (unique.equals([processingStatus, readyStatus].sort()) || unique.equals([processingStatus])) {
							return false // Some are still PROCESSING, no errors occur, continue to wait
						}

						// Unexpected status occurs, make the test fail
						WebUI.takeScreenshot(FailureHandling.OPTIONAL)
						throw new Exception("Status should not be ${actual}, should be ${processingStatus} or ${readyStatus}")
					}
				});

		return this
	}

	public ApplicationPage verifyApplicationsMetadata(List<Map> expectedAppList) {
		List<WebElement> names = WebUI.findWebElements(allAppNames, 10)
		List<WebElement> versions = WebUI.findWebElements(allAppVersions, 10)
		List<WebElement> os = WebUI.findWebElements(allAppOS, 10)
		List<WebElement> statuses = WebUI.findWebElements(allAppStatus, 10)
		List<WebElement> identifies = WebUI.findWebElements(allAppIdentifies, 10)
		List<WebElement> uploadedDates = WebUI.findWebElements(allAppUploadedDates, 10)
		List<Map<String, String>> actualAppList = []

		for (int i = 0; i < names.size(); i++) {
			actualAppList.add([
				'AppName': names.get(i).getText(),
				'AppVersion': versions.get(i).getText(),
				'AppOS': os.get(i).getText(),
				'AppStatus': statuses.get(i).getText(),
				'AppIdentify': identifies[i].getText()
			])
		}

		actualAppList.sort { it['AppName'] + it['AppVersion'] + it['AppOS'] + it['AppStatus'] + it['AppIdentify']  }
		expectedAppList.sort { it['AppName'] + it['AppVersion'] + it['AppOS'] + it['AppStatus'] + it['AppIdentify'] }

		for (int i = 0; i < expectedAppList.size(); i++) {
			WebUI.verifyEqual(actualAppList.contains(expectedAppList.get(i)), true)
		}

		return this
	}

	public ApplicationPage clickCopyAppIdBtn(int rowIndex) {
		clickElement(copyAppIdBtn(rowIndex))
		return this
	}

	public ApplicationPage verifyCopyAppIdSuccessfully(int rowIndex) {
		String expectedID = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor)
		WebUI.verifyElementText(xpath("//div[@role='rowgroup']//div[@data-rowindex='${rowIndex}']//div[@data-field='appId']//span"), expectedID)
		return this
	}

	public ApplicationPage searchApplication(String appName) {
		WebUI.setText(txtSearch, appName)
		WebUI.sendKeys(txtSearch, Keys.chord(Keys.ENTER))
		return this
	}

	public ApplicationPage clearSearch() {
		clickElement(xpath("//input[@placeholder='Search by Application name']/following-sibling::button"))
		return this
	}

	public ApplicationPage clickDeleteBtn(String appName) {
		String actionBtn = "//div[@data-field='appName'][text()='${appName}']/following-sibling::div[@data-field='actions']/div[@role='menu']/button"
		clickElement(xpath(actionBtn))
		clickElement(xpath("//div[@role='tooltip']//li[text()='Delete']"))
		return this
	}

	public ApplicationPage verifyConfirmDialogDisplayed() {
		WebUI.verifyElementVisible(confirmDialog)
		return this
	}

	public ApplicationPage verifyConfirmMessage(String appName) {
		String expected = "Are you sure you want to delete the application ${appName}?"
		WebUI.verifyElementText(confirmMessage, expected)
		return this
	}

	public ApplicationPage clickConfirmBtn() {
		clickElement(confirmBtn)
		waitUntilElementInvisibleWithWebDriverWait(confirmDialog, 30, FailureHandling.OPTIONAL)
		return this
	}
}
