import org.openqa.selenium.WebDriver
import org.openqa.selenium.remote.LocalFileDetector
import org.openqa.selenium.remote.RemoteWebDriver

import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.selenium.driver.CRemoteWebDriver

import internal.GlobalVariable
import katalon.utilities.DateTimeUtility


class BaseTest {
	def testCasePrefix = ["GET", "POST", "DELETE", "PUT"]

	@BeforeTestCase
	def waitAfewSeconds(TestCaseContext testCaseContext) {
		System.print("Test KSR-7736")
			}
	
	/**
	 * Executes before every test case starts.
	 * @param testCaseContext related information of the executed test case.
	 */

	def openBrowser(TestCaseContext testCaseContext) {
		GlobalVariable.tcStartTime = new DateTimeUtility().getCurrentDateTime('dd/MM/yyyy HH:mm:ss')
		GlobalVariable.tcName = testCaseContext.getTestCaseId()
		GlobalVariable.testExecUrl = ''
		GlobalVariable.testRunConfigName = ''
		
		if (isApiTestCase(testCaseContext.getTestCaseId()))
				GlobalVariable.isAPIRunning = true
		
		if (!GlobalVariable.isAPIRunning){
			WebUI.openBrowser('')
			//DriverHelper.openDriverWithExtension()
			WebUI.maximizeWindow()
			// This is to be able to upload files when running with TestCloud environments			
			WebDriver wrappedDriver = DriverFactory.getWebDriver()
			
			if (wrappedDriver.class == CRemoteWebDriver || wrappedDriver.class == RemoteWebDriver) {
				wrappedDriver.setFileDetector(new LocalFileDetector())
			}
		}
	}

	def skipTestCase(TestCaseContext testCaseContext) {
		Map<String, Object> variables = testCaseContext.getTestCaseVariables()
		def isSkipped = variables.find { it.key == 'isSkipped' }?.value
		if (Boolean.parseBoolean(String.valueOf(isSkipped))) {
			testCaseContext.skipThisTestCase()
		}
	}
	
	/**
	 * Executes after every test case starts.
	 * @param testCaseContext related information of the executed test case.
	 */
	
	def closeBrowser(TestCaseContext testCaseContext) {
		if (!GlobalVariable.isAPIRunning) {
			if (!checkPass(testCaseContext)) {
				WebUI.takeScreenshot()
			}
			WebUI.closeBrowser()
		}
		GlobalVariable.isAPIRunning = false
	}

	/**
	 * Executes before every test suite starts.
	 * @param testSuiteContext related information of the executed test case.
	 */

	def setTSInfo(TestSuiteContext testSuiteContext) {
		GlobalVariable.tsStartTime = DateTimeUtility.getCurrentDateTime('dd/MM/yyyy HH:mm:ss')
		GlobalVariable.tsName = testSuiteContext.getTestSuiteId()
	}
	
	boolean checkPass(TestCaseContext testCaseContext) {
		return testCaseContext.getTestCaseStatus().equalsIgnoreCase("PASSED")
	}
	
	def isApiTestCase = { String testCaseName ->
		testCasePrefix.any { testCaseName.contains(it) }
	}
	
}