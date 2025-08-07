package katalon.pages.platform.manualtest

import org.openqa.selenium.Keys

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.BasePage
import internal.GlobalVariable

public class RequirementPage extends BasePage<RequirementPage> {
	TestObject btnAcceptOnce = xpath("//button[@data-testid='accept-generated-test-cases-button']")
	TestObject btnRejectOnce = xpath("//button[@data-testid='reject-generated-test-cases-button']")
	private def dialogConfirmToRegenerateTitle = {String title -> xpath("//div[contains(@class,'MuiDialogTitle-root')][text()='$title']")} 
	TestObject additionalRequirement = xpath("//div[@data-testid='requirement-clarification-additional-requirement']//textarea[contains(@class,'MuiInputBase-input')]")
	private def snackbar  = {String msg -> xpath("//div[@data-testid='snackbar']//div[text()='${msg}']")}
	private def testcase = {String rowId -> xpath("//div[@data-rowindex='${rowId}']//div[@data-field='name']")}
	private def titleMsg = {String title -> xpath("//div[text()='${title}']")}
	private def contentMsg = {String msg -> xpath("//div//p[text()='${msg}']")}
	TestObject repositorySelector = xpath("//div[@data-testid='repository-selector-input']")
	private def repositoryFolder = {String testCaseFolder -> xpath("//div[@id='repository-selector']//*[text()='$testCaseFolder']")}
	private def selectedRepositoryFolder = {String selectedTestCaseFolder -> xpath("//div[@data-testid='repository-selector-input']//input[@placeholder='Select Location' and @value='$selectedTestCaseFolder']")}
	TestObject testCaseId = xpath("//div[@data-rowindex='0']//*[@data-field='name']//span")
	
	
	private TestObject txtClarification(int i) {
		TestObject testObject = new TestObject()
		testObject.addProperty("xpath", ConditionType.EQUALS, "(//textarea[starts-with(@data-testid, 'requirement-clarification')])[${i}]")
		return testObject
	}

	public RequirementPage inputClarification(int i, String text) {
		WebUI.click(txtClarification(i))
		clearTextWithBackSpaceAndSendKeys(txtClarification(i), text)
		WebUI.sendKeys(txtClarification(i), Keys.chord(Keys.TAB))
		return this
	}
	
	public RequirementPage inputAdditionalRequirement(String text) {
		WebUI.click(additionalRequirement)
		WebUI.sendKeys(additionalRequirement, text)
		return this
	}
	
	public RequirementPage clickRegenerateClarificationQuestions() {
		WebUI.click(btn("Regenerate"))
		return this
	}
	
	public RequirementPage clickGenerateTestCaseButton() {
		WebUI.click(btn("Generate test cases"))
		return this
	}

	public RequirementPage clickStopGeneratingButton() {
		WebUI.click(btn("Stop Generating"))
		return this
	}

	public RequirementPage clickSkipAndGenerateButton() {
		WebUI.click(btn("Skip and Generate"))
		return this
	}

	public RequirementPage clickStartGeneratingButton() {
		WebUI.click(btn("Start Generating"))
		return this
	}

	public RequirementPage clickLinkTestCasesButton() {
		WebUI.click(btn("Link Test Case"))
		return this
	}

	public RequirementPage clickCancelSessionButton() {
	WebUI.click(btn("Cancel Session"))
	return this
	}

	public RequirementPage clickSaveAllButton() {
		WebUI.click(btn("Save All"))
		return this
	}
	public RequirementPage clickDiscardAllButton() {
		WebUI.click(btn("Discard All"))
		return this
	}

	public RequirementPage clickAcceptOnceButton() {

		WebUI.waitForElementVisible(btnAcceptOnce, 10)
		WebUI.scrollToElement(btnAcceptOnce, 10)
		WebUI.waitForElementClickable(btnAcceptOnce, 10)

		try {
			WebUI.click(btnAcceptOnce)
		} catch (Exception e) {
			WebUI.executeJavaScript("arguments[0].click()", [
				WebUI.findWebElement(btnAcceptOnce)
			])
		}

		return this
	}

	public RequirementPage clickRejectOnceButton() {
		WebUI.click(btnRejectOnce)
		return this
	}
	
	public RequirementPage openDrawer(String rowId) {
		WebUI.click(testcase(rowId))
		return this
	}
	
	public RequirementPage selectTheTestCaseFolder(String testCaseFolder) {
	    WebUI.waitForElementClickable(repositoryFolder(testCaseFolder), 10)
	    WebUI.click(repositoryFolder(testCaseFolder))
	    return this
	}

	public RequirementPage waitForSaveAllButton() {
		WebUI.waitForElementVisible(btn("Save All"), 30)
		return this
	}
	
	public RequirementPage clickCancelButtonOnConfirmToRegenerateDialog() {
		WebUI.click(btn("Cancel"))
		return this
	}
	
	public RequirementPage clickConfirmButtonOnConfirmToRegenerateDialog() {
		WebUI.click(btn("Confirm"))
		return this
	}

	public RequirementPage clickCancelButtonOnCancelCurrentAISessionDialog() {
		WebUI.click(btn("Cancel"))
		return this
	}
	public RequirementPage clickKeepSessionButtonOnCancelCurrentAISessionDialog() {
		WebUI.click(btn("Keep Session"))
		return this
	}	

	public RequirementPage verifyConfirmToRegenerateDialogIsDisappeared() {
		WebUI.verifyElementNotPresent(dialogConfirmToRegenerateTitle(Message.CONFIRM_TO_REGENERATE_DIALOG_TITLE), 10)
		return this
	}
	
	public RequirementPage verifyAllExistingAnswersAreKept(int i, String text) {
		WebUI.verifyElementText(txtClarification(i), text)
		return this
	}
	
	public RequirementPage verifyAllAnswersAreRemoved(int i, String text) {
		WebUI.verifyElementText(txtClarification(i), text)
		return this
	}

	public RequirementPage verifyCustomPromptIsPreserved(String text) {
		WebUI.verifyElementText(additionalRequirement, text)
		return this
	}
	
	public RequirementPage verifySaveAllButtonVisible() {
		WebUI.verifyElementVisible(btn("Save All"))
		return this
	}

	public RequirementPage verifyDiscardAllButtonVisible() {
		WebUI.verifyElementVisible(btn("Discard All"))
		return this
	}

	public RequirementPage verifyGenerateTestCaseButtonVisible() {
		WebUI.verifyElementVisible(btn("Generate test cases"))
		return this
	}

	public RequirementPage verifyLinkTestCaseButtonVisible() {
		WebUI.verifyElementVisible(btn("Link Test Case"))
		return this
	}

	public RequirementPage verifyCreateTestCaseButtonVisible() {
		WebUI.verifyElementVisible(btn("Create test case"))
		return this
	}

	public RequirementPage verifySkipAndGenerateButtonVisible() {
		WebUI.verifyElementVisible(btn("Skip and Generate"))
		return this
	}
	public RequirementPage verifyStartGeneratingButtonVisible() {
		WebUI.verifyElementVisible(btn("Start Generating"))
		return this
	}

	public RequirementPage verifyGenerateTestCaseButtonNotEnabled() {
		WebUI.verifyElementNotClickable(btn("Generate test cases"))
		return this
	}

	public RequirementPage verifyLinkTestCaseButtonNotEnabled() {
		WebUI.verifyElementNotClickable(btn("Link Test Case"))
		return this
	}
	public RequirementPage verifyCreateTestCaseButtonNotEnabled() {
		WebUI.verifyElementNotClickable(btn("Create test case"))
		return this
	}
	public RequirementPage verifySkipAndGenerateButtonNotEnabled() {
		WebUI.verifyElementNotClickable(btn("Skip and Generate"))
		return this
	}
	public RequirementPage verifyStartGeneratingButtonNotEnabled() {
		WebUI.verifyElementNotClickable(btn("Start Generating"))
		return this
	}

	public RequirementPage verifyCancelSessionButtonVisible() {
		WebUI.verifyElementVisible(btn("Cancel Session"))
		return this
	}

	public RequirementPage verifyCancelCurrentAISessionDialog() {
		WebUI.verifyElementPresent(titleMsg(Message.CONFIRM_CANCEL_CURRENT_AI_SESSION_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(contentMsg(Message.CONFIRM_CANCEL_CURRENT_AI_SESSION_DIALOG_MSG), 1)
		return this
	}
	
	public RequirementPage verifySnackbarPresent(String msg) {
		WebUI.verifyElementPresent(snackbar(msg), 120)
		return this
	}
	
	//Action to verify the Select location
	public RequirementPage verifyTheDropdownSelectLocationDisplaysOnTheFooter() {
		WebUI.verifyElementVisible(repositorySelector)
		return this
	}
	
	public RequirementPage clickOnDropdownSelectLocation() {
		WebUI.click(repositorySelector)
		return this
	}
	
	public RequirementPage verifySystemDisplaysAllTestCasesFolderUnder(String testCaseFolder) {
		WebUI.verifyElementVisible(repositoryFolder(testCaseFolder))
		return this
	}
	
	public RequirementPage verifySystemDisplaysTestCaseFolder(String testCaseFolderName) {
		WebUI.waitForElementVisible(selectedRepositoryFolder(testCaseFolderName), currentWindowIndex)
		WebUI.verifyElementVisible(selectedRepositoryFolder(testCaseFolderName))
		return this
	}
	
	public RequirementPage getTheCreatedTestCaseId() {
		WebUI.waitForElementVisible(testCaseId, currentWindowIndex)
		String testCaseId = WebUI.getText(testCaseId)
		GlobalVariable.tcId = testCaseId
		return this
	}
}
