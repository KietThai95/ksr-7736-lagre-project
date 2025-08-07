package katalon.pages.platform.reports

import org.openqa.selenium.Keys

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.fw.lib.Page
import katalon.pages.platform.common.Pagination

public class TestRunsListPage extends BasePage<TestRunsListPage> {

	def tableHeaderList = [
		"status",
		"id",
		"name",
		"executionTestSuiteResources",
		"startTime",
		"duration",
		"testResult",
		"user",
	]

	private def columnHeaders = {String titleHeader -> return xpath("//*[@role='gridcell' and @data-field = '${titleHeader}']") }

	public TestRunsListPage verifyHeaderTestRunTable() {
		for (String colHeader : tableHeaderList) {
			WebUI.scrollToElement(columnHeaders(colHeader), 10)
			WebUI.verifyElementPresent(columnHeaders(colHeader), 10)
		}
		return this
	}
	
	public TestRunsListPage openTestRun(String testRunName) {
		boolean isTestRunPresent = WebUI.waitForElementPresent(xpath("//div[@data-field='name']/a/span[text()='${testRunName}']"), 10)
		while (!isTestRunPresent) {
			Page.nav(Pagination).clickNextBtn()
			isTestRunPresent = WebUI.waitForElementPresent(xpath("//div[@data-field='name']/a/span[text()='${testRunName}']"), 10)
		}
		// open test run
		clickElement(xpath("//div[@data-field='name']/a/span[text()='${testRunName}']"))
		return this
	}
}
