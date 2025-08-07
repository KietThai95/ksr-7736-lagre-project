package katalon.pages.platform.tests
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage
import org.openqa.selenium.WebElement

public class TestCaseDetailPage extends BasePage<TestCaseDetailPage>{
	def testCaseName = { name -> xpath("//*[@id='test-management']//*[text()='$name']") }
	def itemOption = { name -> xpath("//*[@role='menuitem']//*[text()='$name']") }
	def testCaseStatus = { name -> css("#test-management *[aria-label='$name']") }
	def runHistoryContent = { message -> xpath("//*[@role='tabpanel' and contains(@id,'RUN_HISTORY')]//*[contains(text(),'$message')]") }
	def changeHistoryContent = { message -> xpath("//*[@role='tabpanel' and contains(@id,'CHANGE_HISTORY')]//*[contains(text(),'$message')]") }
	def linkagesContent = { message -> xpath("//*[@role='tabpanel' and contains(@id,'LINKAGES')]//*[contains(text(),'$message')]") }
	def unlinkReq = { reqName -> xpath("//div[contains(@data-id,'node-')][.//div[contains(text(),'$reqName')]]//*[@data-icon='link-slash']") }
	def reqInDiagram = { name -> xpath("//div[not(contains(@data-id,'REQUIREMENTS')) and @role='button']//*[@data-icon='list-check']//following-sibling::div[contains(text(),'$name')][1]") }
	TestObject status = xpath("//div[contains(@class,'MuiChip')][.//*[@data-icon='chevron-down']]")
	TestObject testCaseType = xpath("//*[@aria-label='MANUAL' or @aria-label='AUTOMATED']")
	TestObject authorAvatar = xpath("//*[@id='test-management']//div[contains(@class,'MuiAvatar')]")
	TestObject authorName = xpath("//*[@id='test-management']//div[contains(@class,'MuiAvatar')]/following-sibling::*//*[text()]")
	TestObject moveToBtn = css("*[aria-label='Move to'] button")
	TestObject duplicateBtn = css("*[aria-label='Duplicate'] button")
	TestObject deleteBtn = css("*[aria-label='Delete'] button")
	TestObject descriptionInput = xpath("//*[./*[text()='Description']]//textarea[@placeholder='Type description here']")
	TestObject preConditionInput = xpath("//*[contains(@class,'MuiPaper-root')][.//*[text()='Pre-condition']]//textarea[@placeholder='Type pre-condition here']")
	TestObject expandPreCondtionIcon = xpath("//*[@type='button'][.//*[text()='Pre-condition']]//*[@data-icon='angle-down']")
	TestObject runHistoryTab = btn("Run history")
	TestObject changeHistoryTab = btn("Change History")
	TestObject stepsTab = btn("Steps")
	TestObject scriptsTab = btn("Scripts")
	TestObject linkagesTab = btn("Linkages")
	TestObject linkRequirement = xpath("//div[@class = 'label' and text() = 'Click to link requirement(s).']")
	TestObject selectedRequirement = xpath("//ul[@role='listbox']//li[1]")

	public TestCaseDetailPage clickPreConditionIcon() {
		WebUI.click(expandPreCondtionIcon)
		return this
	}

	public TestCaseDetailPage selectStatus(String name) {
		WebUI.click(status)
		WebUI.click(itemOption(name))
		return this
	}

	public TestCaseDetailPage clickRunHistoryTab() {
		WebUI.click(runHistoryTab)
		return this
	}

	public TestCaseDetailPage clickChangeHistoryTab() {
		WebUI.click(changeHistoryTab)
		return this
	}

	public TestCaseDetailPage clickLinkagesTab() {
		WebUI.click(linkagesTab)
		return this
	}
	
	public TestCaseDetailPage clickLinkRequirementBtn() {
		WebUI.click(linkRequirement)
		WebUI.click(xpath('//input[@placeholder]'))
		return this
	}
	
	public TestCaseDetailPage linkRequirement(List<String> reqName) {
		for (req in reqName) {
			WebUI.setText(xpath('//input[@placeholder]'), req)
			WebUI.click(selectedRequirement)
			WebUI.clearText(xpath('//input[@placeholder]'))
		}
		return this
	}
	
	public TestCaseDetailPage unlinkRequirement(List<String> reqName) {
		for (req in reqName) {
			WebUI.click(unlinkReq(req))
		}
		return this
	}
	
	public TestCaseDetailPage clickLinkBtn() {
		WebUI.click(xpath("//*[@type='button' and text() = 'Link']"))
		return this
	}
	
	public TestCaseDetailPage navigateToReqDetail(String reqName) {
		WebUI.click(reqInDiagram(reqName))
		return this
	}

	public TestCaseDetailPage inputDescription(String text) {
		clearTextAndSendKeysByActions(descriptionInput, text)
		return this
	}

	public TestCaseDetailPage inputPrecondition(String text) {
		clearTextAndSendKeysByActions(preConditionInput, text)
		return this
	}

	public TestCaseDetailPage verifySelectedReqList(List<String> expectedReqList) {
		List<WebElement> elements = WebUI.findWebElements(xpath("//div[@role='rowgroup']/div//a"), GlobalVariable.sleepSomeTime)
		List<String> reqList = elements.collect{it -> it.getText().trim()}
		WebUI.verifyEqual(expectedReqList, reqList)
		return this
	}
	
	public TestCaseDetailPage verifySelectedReqInDiagram(List<String> expectedReqList) {
		List<WebElement> elements = WebUI.findWebElements(reqInDiagram(""), GlobalVariable.sleepSomeTime)
		List<String> reqList = elements.collect{it -> it.getText().trim()}
		WebUI.verifyEqual(expectedReqList, reqList)
		return this
	}
	
	public TestCaseDetailPage verifyUnlinkReqInDiagram(List<String> reqList) {
		for (req in reqList) {
			WebUI.verifyTextNotPresent(req, false)
		}
		return this
	} 

	public TestCaseDetailPage verifyTestCaseIsVisible(String name) {
		WebUI.verifyElementVisible(testCaseName(name))
		return this
	}

	public TestCaseDetailPage verifyCorrectRedirectTestCaseDetailUrl(String projectId) {
		WebUI.delay(internal.GlobalVariable.smallSleepTime)
		String url = internal.GlobalVariable.platformUrl + "project/$projectId/tests/test-cases/(.+)"
		WebUI.verifyMatch(WebUI.getUrl(), url, true)
		return this
	}

	public TestCaseDetailPage verifyTestCaseDetailVisible(String tcName, String status) {
		WebUI.verifyElementVisible(testCaseName(tcName.replaceFirst("^Navigate to\\s*", "")))
		WebUI.verifyElementVisible(testCaseType)
		WebUI.verifyElementVisible(authorAvatar)
		WebUI.verifyElementVisible(authorName)
		WebUI.verifyElementVisible(testCaseStatus(status))
		WebUI.verifyElementVisible(text("Description"))
		WebUI.verifyElementVisible(text("Pre-condition"))
		WebUI.verifyElementVisible(descriptionInput)
		WebUI.verifyElementVisible(expandPreCondtionIcon)
		return this
	}

	public TestCaseDetailPage verifyPreConditionInputNotVisible() {
		WebUI.verifyElementNotVisible(preConditionInput)
		return this
	}

	public TestCaseDetailPage verifyPreConditionInputVisible() {
		WebUI.verifyElementVisible(preConditionInput)
		return this
	}

	public TestCaseDetailPage verifyMoveToBtnClickable() {
		WebUI.verifyElementVisible(moveToBtn)
		return this
	}

	public TestCaseDetailPage verifyDuplicateBtnClickable() {
		WebUI.verifyElementVisible(duplicateBtn)
		return this
	}

	public TestCaseDetailPage verifyDeleteBtnClickable() {
		WebUI.verifyElementVisible(deleteBtn)
		return this
	}

	public TestCaseDetailPage verifyTabClickable() {
		WebUI.verifyElementClickable(runHistoryTab)
		WebUI.verifyElementClickable(changeHistoryTab)
		WebUI.verifyElementClickable(stepsTab)
		WebUI.verifyElementClickable(scriptsTab)
		WebUI.verifyElementClickable(linkagesTab)
		return this
	}

	public TestCaseDetailPage verifyRunHistoryContentVisible() {
		WebUI.verifyElementVisible(runHistoryContent("Coming soon"))
		WebUI.verifyElementVisible(runHistoryContent("This section offers a comprehensive overview of the timeline for your past test runs."))
		return this
	}

	public TestCaseDetailPage verifyChangeHistoryContentVisible() {
		WebUI.verifyElementVisible(changeHistoryContent("Coming soon"))
		WebUI.verifyElementVisible(changeHistoryContent("This section let you see the changes made to your test case for visibility over time."))
		return this
	}

	public TestCaseDetailPage verifyLinkagesContentVisible(String currentTestCaseName, String linkedDefect = "") {
		WebUI.verifyElementVisible(linkagesContent(currentTestCaseName.replaceFirst("^Navigate to\\s*", "")))
		WebUI.verifyElementVisible(linkagesContent("Requirements"))
		WebUI.verifyElementVisible(linkagesContent("Click to link requirement(s)."))
		WebUI.verifyElementVisible(linkagesContent("Test cases"))
		WebUI.verifyElementVisible(linkagesContent("There are no linked test cases yet."))
		if(linkedDefect.compareTo("") != 0)
			WebUI.verifyElementVisible(linkagesContent(linkedDefect))
		else
			WebUI.verifyElementVisible(linkagesContent("There are no linked defects yet."))
		return this
	}

	public TestCaseDetailPage verifyPreConditionText(String text) {
		WebUI.verifyMatch(WebUI.getText(preConditionInput), text, false)
		return this
	}

	public TestCaseDetailPage verifyDescriptionText(String text) {
		WebUI.verifyMatch(WebUI.getText(descriptionInput), text, false)
		return this
	}

	public TestCaseDetailPage verifyStatus(String text) {
		WebUI.verifyElementVisible(testCaseStatus(text))
		return this
	}
}
