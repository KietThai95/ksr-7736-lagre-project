package katalon.pages.platform.plans
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class RequirementDetailPage extends BasePage<RequirementDetailPage>{

	def testCaseName = { name -> xpath("//*[@data-field='name']//a[text() = '$name']")}
	def testCaseInfor = { name, value -> xpath("//*[text() = '$name']/ancestor::div[@role = 'row']//*[@aria-label='$value']")}
	def columnheader = { name -> css("*[role='columnheader'][data-field='$name']") }
	def issueType = {reqType -> xpath("//span[text() = '$reqType Issue Type']/following-sibling::*")}
	TestObject tableTestCase = xpath("//*[@role='rowgroup']")
	TestObject createTestCase = xpath("//*[@type = 'button' and text() = 'Create test case']")
	TestObject numberOfTestCases = xpath("(//span[text() = 'Test Cases']/following::div)[1]")
	TestObject filterByTester = xpath("//span[.//*[@data-icon='user']]//*[@role='combobox']")
	//TestObject jiraIssueType = xpath("//span[text() = 'Jira Issue Type']/following-sibling::*")
	TestObject sprint = xpath("//span[text() = 'Sprint']/following-sibling::*")
	TestObject release = xpath("//span[text() = 'Release']/following-sibling::*")
	TestObject openJiraBtn = xpath("//button[.//*[@data-icon='arrow-up-right-from-square']]")
	TestObject requirementDetail = xpath("//div[text() = 'Requirement Description']/following-sibling::div")

	// Action
	public RequirementDetailPage clickTestCase(String name) {
		WebUI.click(testCaseName(name))
		return this
	}

	public RequirementDetailPage navigateToReqDetailPage(String prjectId, String reqId) {
		WebUI.navigateToUrl("${GlobalVariable.platformUrl}project/${prjectId}/plans/requirements/${reqId}")
		return this
	}

	public String getReqUrl() {
		return WebUI.getUrl()
	}

	public RequirementDetailPage clickCreateTestCase() {
		WebUI.click(createTestCase)
		return this
	}

	public Integer getCurrentNumTCs() {
		def currentNumber = WebUI.getText(numberOfTestCases)
		return Integer.parseInt(currentNumber)
	}

	// Verification
	public RequirementDetailPage verifyTestCaseIsLinked(String expectedResult) {
		WebUI.waitForElementVisible(tableTestCase, 10)
		WebUI.verifyTextPresent(expectedResult, false)
		return this
	}

	public RequirementDetailPage verifyTestCaseIsUnLinked(String expectedResult) {
		WebUI.waitForElementVisible(testCaseName(expectedResult), 10)
		WebUI.verifyTextNotPresent(expectedResult, false)
		return this
	}

	public RequirementDetailPage verifyTestCaseName(String name) {
		WebUI.verifyElementVisible(testCaseName(name))
		return this
	}

	public RequirementDetailPage verifyTestCaseType(String testCaseName, String type) {
		WebUI.verifyElementVisible(testCaseInfor(testCaseName, type))
		return this
	}

	public RequirementDetailPage verifyTestCaseStatus(String testCaseName, String status) {
		WebUI.verifyElementVisible(testCaseInfor(testCaseName, status))
		return this
	}

	public RequirementDetailPage verifyNumOfTestCases(Integer number) {
		def actualNumber = WebUI.getText(numberOfTestCases)
		WebUI.verifyEqual(Integer.parseInt(actualNumber), number)
		return this
	}

	public RequirementDetailPage verifyRequirementDetailDisplayed(String reqType){
		WebUI.verifyElementVisible(xpath("//span[.//*[@data-icon='user']]//*[text()='Tester']"))
		WebUI.verifyElementVisible(filterByTester)
		WebUI.verifyMatch(WebUI.getText(numberOfTestCases), "(\\d+)", true)
		WebUI.verifyMatch(WebUI.getText(issueType(reqType)), "(.+)", true)
		if(WebUI.verifyElementPresent(sprint, GlobalVariable.smallSleepTime, FailureHandling.OPTIONAL)) {
			WebUI.verifyMatch(WebUI.getText(sprint), "(.+)", true)
		}
		if(WebUI.verifyElementPresent(release, GlobalVariable.smallSleepTime, FailureHandling.OPTIONAL)) {
			WebUI.verifyMatch(WebUI.getText(release), "(.+)", true)
		}
		return this
	}

	public RequirementDetailPage verifyNumberOfTCsIsCorrect() {
		String numberOfTCs = WebUI.getText(numberOfTestCases)
		WebUI.verifyMatch(numberOfTCs, "(.+)", true)
		return this
	}

	public RequirementDetailPage verifyWorkItemIsCorrect(String expectedResult,String connectionType) {
		String actualResult = WebUI.getText(issueType(connectionType))
		WebUI.verifyMatch(actualResult, expectedResult, false)
		return this
	}

	public RequirementDetailPage verifyNoTestCasesMessage() {
		WebUI.verifyElementVisible(text("There is no data to display"))
		return this
	}

	public RequirementDetailPage verifyCreateTestCaseBtnClickable() {
		WebUI.verifyElementClickable(createTestCase)
		return this
	}

	public RequirementDetailPage verifyOpenJiraClickable() {
		WebUI.verifyElementClickable(openJiraBtn)
		return this
	}

	public RequirementDetailPage verifyTestCaseTableDisplayed() {
		WebUI.verifyElementVisible(columnheader("name"))
		WebUI.verifyElementVisible(columnheader("testType"))
		WebUI.verifyElementVisible(columnheader("testCaseStatus"))
		WebUI.verifyElementVisible(columnheader("author"))
		return this
	}

	public RequirementDetailPage verifySprintVisible(String sprintName) {
		WebUI.refresh()
		WebUI.verifyMatch(WebUI.getText(sprint), sprintName, false)
		return this
	}

	public RequirementDetailPage verifySprintNotPresent(String sprintName) {
		if(WebUI.waitForElementVisible(sprint, GlobalVariable.sleepSomeTime))
			WebUI.verifyNotMatch(WebUI.getText(sprint), sprintName, false)
		return this
	}

	public RequirementDetailPage verifyReleaseVisible(String releaseName) {
		WebUI.verifyMatch(WebUI.getText(release), releaseName, false)
		return this
	}

	public RequirementDetailPage verifyReleaseNotPresent(String releaseName) {
		if(WebUI.waitForElementVisible(release, GlobalVariable.sleepSomeTime))
			WebUI.verifyNotMatch(WebUI.getText(release), releaseName, false)
		return this
	}
}
