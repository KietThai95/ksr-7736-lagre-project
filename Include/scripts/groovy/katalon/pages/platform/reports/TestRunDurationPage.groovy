package katalon.pages.platform.reports

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class TestRunDurationPage extends BasePage<TestRunDurationPage> {

	def tableHeaderList = [
		"status",
		"project_order",
		"name",
		"profile",
		"duration",
		"environment",
		"time_started",
		"test_result_status",
		"configuration",
		"executor"
	]

	private def columnHeaders = {String titleHeader -> return xpath("//*[@role='columnheader' and @data-field = '${titleHeader}']") }

	public TestRunDurationPage verifyHeaderTestRunTable() {
		for (String colHeader : tableHeaderList) {
			WebUI.scrollToElement(columnHeaders(colHeader), 10)
			WebUI.verifyElementPresent(columnHeaders(colHeader), 10)
		}
		return this
	}
}
