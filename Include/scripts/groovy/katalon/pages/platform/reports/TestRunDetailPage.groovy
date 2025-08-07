package katalon.pages.platform.reports

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage
import katalon.fw.lib.Page
import katalon.pages.platform.common.PlatformTable

public class TestRunDetailPage extends BasePage<TestRunReportPage> {

	private def columnHeaders = {String titleHeader -> return xpath("//*[@role='columnheader' and @data-field = '${titleHeader}']") }
	private def testResultNumber = {String label -> return xpath("//div[@class='card-body']//div[@class = 'counter__label' and contains(text(),'${label}')]/preceding-sibling::div")}
	private def tabBtn = {String tabLabel -> return xpath("//button[@role='tab' and text()='${tabLabel}']")}

	String objectInfo = "//div[@class='object-info']"
	private def objectInfoStatus = xpath("${objectInfo}/div[@class='object-info__item'][2]//span[contains(@class,'status-badge')]")
	private def objectInfoType = xpath("${objectInfo}/div[@class='object-info__item'][1]//span[contains(@class,'status-badge')]")
	private def objectInfoDate = xpath("${objectInfo}//span[*[@data-icon='calendar']]/following-sibling::span")
	private def objectInfoDuration = xpath("${objectInfo}//span[*[@data-icon='timer']]/following-sibling::span")
	private def objectInfoProfile = xpath("${objectInfo}//span[*[@fill='none']]/following-sibling::span")
	private def ellipsisBtn = xpath('//button[*[@data-icon="ellipsis-vertical"]]')
	private def bugBtn = id('report-defect-button')
	private def testResultDetailBtn = id('external-link-button')
	private def defectByRowText = { String text -> xpath("//*[@role='row'][.//*[text()='$text']]/*[@data-field='defects']//a") }

	private String getNumberOfTestResultByStatus(String status) {
		return WebUI.getText(testResultNumber(status));
	}

	TestRunDetailPage verifyTotalNumberOfTestResults(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Test Results"), value, true)
		return this
	}

	TestRunDetailPage verifyNumberOfPassedResult(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Passed"), value, true)
		return this
	}

	TestRunDetailPage verifyFailedResultNumber(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Failed"), value, true)
		return this
	}

	TestRunDetailPage verifyErrorResultNumber(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Error"), value, true)
		return this
	}

	TestRunDetailPage verifyIncompleteResultNumber(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Incomplete"), value, true)
		return this
	}

	TestRunDetailPage verifySkippedResultNumber(String value) {
		WebUI.verifyMatch(getNumberOfTestResultByStatus("Skipped"), value, true)
		return this
	}

	TestRunDetailPage verifySessionsTableHeader() {
		Page.nav(PlatformTable).targetTable("Sessions")
				.verifyTableContainsHeaders("Status","ID", "Script Repository", "Test Environments", "Started", "Duration")
		return this
	}

	TestRunDetailPage verifyTabVisible(String... label) {
		label.each { tabLabel ->
			WebUI.verifyElementVisible(tabBtn(tabLabel))
		}
		return this
	}

	TestRunDetailPage verifyTabSelected(String label) {
		String selected = WebUI.getAttribute(tabBtn(label), 'aria-selected')
		WebUI.verifyMatch(selected, "true", false)
		return this
	}

	TestRunDetailPage verifyLinkToAReleaseButtonDisplay() {
		WebUI.verifyElementVisible(btn("Link to a release"))
		return this
	}

	TestRunDetailPage verifyEllipsisBtnButtonDisplay() {
		WebUI.verifyElementVisible(ellipsisBtn)
		return this
	}

	TestRunDetailPage verifyTestRunStatus(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfoStatus), value, true)
		return this
	}

	TestRunDetailPage verifyTestRunType(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfoType), value, true)
		return this
	}

	TestRunDetailPage verifyTestRunDate(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfoDate), value, true)
		return this
	}

	TestRunDetailPage verifyTestRunDuration(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfoDuration).trim(), value, true)
		return this
	}

	TestRunDetailPage verifyTestRunProfile(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfoProfile), value, true)
		return this
	}

	TestRunDetailPage selectTab(String tabLabel) {
		WebUI.click(tabBtn(tabLabel))
		return this
	}

	public TestRunDetailPage openTestResult(String testResultName) {
		clickElement(xpath("//div[@role = 'row' and descendant::span[text()='"+testResultName+"']]//button[@title='Go to Test Result details']"))
		return this
	}

	public TestRunDetailPage verifySessionStatus(String value) {
		String sessionStatus = "//div[@class='repo-icon-text']/ancestor::div[@data-field='testProject']/preceding-sibling::div[@data-field='status']/span"
		String actualStatus = WebUI.getAttribute(xpath(sessionStatus), "title")
		WebUI.verifyEqual(actualStatus, value)
		return this
	}

	public TestRunDetailPage clickBugBtn() {
		WebUI.click(bugBtn)
		return this
	}

	public TestRunDetailPage verifyBugBtnClickable() {
		WebUI.verifyElementClickable(bugBtn)
		return this
	}

	public TestRunDetailPage verifyBugBtnNotPresent() {
		WebUI.waitForPageLoad(GlobalVariable.sleepSomeTime)
		WebUI.verifyElementNotPresent(bugBtn, GlobalVariable.sleepSomeTime)
		return this
	}

	public TestRunDetailPage verifyDefectOfTestResult(String testCaseNameOrTestResultId, String defectKey) {
		WebUI.verifyMatch(WebUI.getText(defectByRowText(testCaseNameOrTestResultId)), defectKey, false)
		return this
	}

	public TestRunDetailPage verifyDefectVisible(String testCaseNameOrTestResultId) {
		WebUI.verifyElementVisible(defectByRowText(testCaseNameOrTestResultId))
		return this
	}

	public String getDefectId(String testCaseNameOrTestResultId) {
		return WebUI.getText(defectByRowText(testCaseNameOrTestResultId))
	}

	public TestRunDetailPage clickTestResultDetailBtn() {
		WebUI.click(testResultDetailBtn)
		return this
	}
}
