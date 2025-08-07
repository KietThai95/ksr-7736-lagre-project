package katalon.pages.platform.reports

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import katalon.fw.lib.BasePage

public class FailureRatePage extends BasePage<FailureRatePage> {

	def tableHeaderList = [
		"test_cases",
		"last_failure",
		"failedOverTotal",
		"failure_rate"
	]

	private def columnHeaders = {String titleHeader -> return xpath("//*[@role='columnheader' and @data-field = '${titleHeader}']") }

	/* The action */
	public FailureRatePage clickFailureRateMetric() {
		WebUI.click(text('Failure Rate'))
		return this
	}

	/* The verification */
	public FailureRatePage waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(30)
		return this
	}

	public FailureRatePage verifyPageTitle() {
		return this
	}

	public FailureRatePage verifyChartTitle() {
		WebUI.verifyElementVisible(text('Test Case Failure Rate'))
		return this
	}

	public FailureRatePage verifyHeaderTable() {
		for (String colHeader : tableHeaderList) {
			WebUI.verifyElementPresent(columnHeaders(colHeader), 10)
		}
		return this
	}
}
