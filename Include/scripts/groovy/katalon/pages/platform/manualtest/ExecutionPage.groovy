package katalon.pages.platform.manualtest
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage


public class ExecutionPage extends BasePage<ExecutionPage>{
	private def tesRunName = {String name -> xpath("//div[@data-field='TestRunName']//p[text()='${name}']")}
	private def testRunStatus = {String status -> xpath("//div[@data-field='Status']//*[@data-icon='${status}']")}
	private def testRunRow  = {int rowId -> xpath("//div[@data-rowindex=${rowId}]")}
	private def viewReportBtn  = {int rowId -> xpath("//div[@data-rowindex=${rowId}]//div[@data-field='actions']//a")}
	private def createOption  = {String option -> xpath("//li//p[text()='${option}']")}
	private def snackbar  = {String msg -> xpath("//div[@data-testid='snackbar']//div[text()='${msg}']")}

	public ExecutionPage clickCreateManualTestRunOption() {
		WebUI.click(btn("Create"))
		WebUI.click(createOption('Create Manual Test Run'))
		return this
	}

	public ExecutionPage clickCreateButton() {
		WebUI.click(btn("Create"))
		return this
	}

	public ExecutionPage clickOnTestRunRow(int rowId) {
		WebUI.click(testRunRow(rowId))
		return this
	}

	public ExecutionPage waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(30)
		return this
	}

	public ExecutionPage verifyTestRunNotPresent(String name) {
		WebUI.verifyElementNotPresent(tesRunName(name), 30)
		return this
	}

	public ExecutionPage verifyTestRunPresent(String name) {
		WebUI.verifyElementPresent(tesRunName(name), 30)
		return this
	}

	public ExecutionPage verifyTestRunStatus(String status) {
		WebUI.verifyElementPresent(testRunStatus(status), 120)
		return this
	}
	public ExecutionPage verifyCreateButtonNotPresent() {
		WebUI.verifyElementNotPresent(btn("Create"), 30)
		return this
	}

	public ExecutionPage verifySnackbarPresent(String msg) {
		WebUI.verifyElementPresent(snackbar(msg), 120)
		return this
	}
}