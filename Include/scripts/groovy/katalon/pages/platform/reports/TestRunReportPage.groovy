package katalon.pages.platform.reports

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class TestRunReportPage extends BasePage<TestRunReportPage> {

	def tableHeaderList = [
		"status",
		"id",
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

	TestRunReportPage verifyHeaderTestRunTable() {
		for (String colHeader : tableHeaderList) {
			WebUI.scrollToElement(columnHeaders(colHeader), 10)
			WebUI.verifyElementPresent(columnHeaders(colHeader), 10)
		}
		return this
	}
}
