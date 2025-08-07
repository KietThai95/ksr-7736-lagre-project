package katalon.pages.platform.reports

import java.text.SimpleDateFormat

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage
import katalon.utilities.GSheetUtility

public class ReportPage extends BasePage<ReportPage> {

	def chartAlert = xpath("//div[@role='alert']")
	def chartSpinner = xpath("//div[@class='css-1hnqri7']");

	public ReportPage verifyNoErrorHappen() {
		WebUI.verifyElementNotPresent(chartAlert, 3)
		return this
	}

	public ReportPage clickApplyFilters() {
		WebUI.click(text('Apply'))
		return this
	}

	public ReportPage clickResetFilters() {
		WebUI.click(text('Reset'))
		return this
	}

	public ReportPage clickExportButton() {
		WebUI.click(btn('Export'))
		return this
	}

	public ReportPage waitForChartLoadingCompletely(int timeOut = GlobalVariable.smallSleepTime) {
		WebUI.waitForElementNotPresent(chartSpinner, timeOut)
		return this
	}

	public ReportPage waitForLoadingSpinDisappearAndRecordLoadingTime(String spreadsheetId, String range, Boolean isChartDisplayed = true) {
		long startTime = System.currentTimeMillis()
		waitForProgressBarLoadingCompletely()
		long endTime = System.currentTimeMillis()
		long time1 = endTime - startTime
		println("(Time 1 - Embedded Dashboard: " + time1 + " ms)")

		WebUI.switchToFrame(xpath("//iframe[@title='Embedded Dashboard']"), 5)
		if(isChartDisplayed)
			waitForProgressBarLoadingCompletely()
		else
			WebUI.waitForElementNotPresent(css("[class*='MuiSkeleton']"), 10)
		long endTime2 = System.currentTimeMillis()
		long time2 = endTime2 - startTime
		println("(Time 2 - Completely Load: " + time2 + " ms)")

		WebUI.takeScreenshot('Images/' + System.currentTimeMillis() + '.png')

		String pcName = InetAddress.getLocalHost().getHostName()
		GSheetUtility.appendValuesByColumn(spreadsheetId, range, new SimpleDateFormat("dd/MM/yy HH:mm:ss").format(startTime), time1, time2, pcName)
		return this
	}
}
