package katalon.pages.platform.manualtest
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.BasePage


public class TestPak extends BasePage<TestPak>{
	private TestObject testCaseStatusChip = xpath("//div[@id='test-case-status-chip']")
	private TestObject endTestRunButton = xpath("//button[@data-testid='test-run-header-end-button']")
	private TestObject viewTestCaseResultsButton = xpath("//button[@data-testid='test-run-header-review-results-button']")
	private TestObject commentTextArea = xpath("//*[@data-testid='comment-section-textarea']")
	private TestObject todoStatus = xpath("//ul[@role='menu']//li//span[text()='TO DO']")
	private TestObject anchor = xpath("//a[@data-testid='anchor-element']")
	private TestObject attachmentButton = xpath("//button[@data-testid='comment-section-add-attachment-button']")
	private TestObject defectButton = xpath("//button[@data-testid='comment-section-defect-report-button']")
	private TestObject startButton = xpath("//button[@data-testid='right-panel-start-timer-button']")
	private TestObject defectId = xpath("//div[@data-testid='defect-id']")
	private TestObject unlinkDefectButton = xpath("//button[@data-testid='defect-unlink-button']")
	private def tesRunName = {String name -> xpath("//div[@data-field='createdBy']//p[text()='${name}']")}
	private def testRunStatus = {int rowId, String status -> xpath("//div[@data-rowindex=${rowId}]//div[@data-field='status']//*[name()='svg' and @data-testid='${status}-icon']")}
	private def testCaseResult = {String status -> xpath("//div[@id='test-case-status-chip']//span[text()='${status}']")}
	private def testCaseStatus = {String status -> xpath("//ul[@role='menu']//li[@value='${status}']")}
	private def titleMsg = {String msg -> xpath("//div[text()='${msg}']")}
	private def contentMsg = {String msg -> xpath("//div//p[text()='${msg}']")}
	private def log = {String activity -> xpath("//p[text()='${activity}']")}

	public TestPak clickEnterResultButton() {
		WebUI.waitForElementPresent(btn("Start") , 30, FailureHandling.STOP_ON_FAILURE)
		WebUI.click(btn("Start"))
		return this
	}

	public TestPak clickNextButton() {
		WebUI.click(btn("Next"))
		return this
	}

	public TestPak clickPreviousButton() {
		WebUI.click(btn("Previous"))
		return this
	}

	public TestPak clickEndTestRunButton() {
		WebUI.click(endTestRunButton)
		return this
	}

	public TestPak clickAddButton() {
		WebUI.click(btn("Add"))
		return this
	}

	public TestPak clickDefectButton() {
		WebUI.click(defectButton)
		return this
	}

	public TestPak clickUnlinkDefectButton() {
		WebUI.click(unlinkDefectButton)
		return this
	}

	public TestPak clickActivitiesTab() {
		WebUI.click(btn("Activities"))
		return this
	}

	public TestPak clickDefectsTab() {
		WebUI.click(btn("Defects"))
		return this
	}

	public TestPak clickOnTestCaseStatusChip() {
		WebUI.waitForElementVisible(testCaseStatusChip, 30)
		WebUI.click(testCaseStatusChip)
		return this
	}

	public TestPak inputTestCaseResult(String status) {
		if (status?.toUpperCase() == 'TO DO') {
			WebUI.click(todoStatus)
		} else {
			WebUI.waitForElementClickable(testCaseStatus(status), 10)
			WebUI.click(testCaseStatus(status))
			WebUI.waitForElementPresent(testCaseResult(status), 10)
			WebUI.delay(1)
		}
		return this
	}

	public TestPak enterTestResultForMultipleTestCases(int number, String status) {
		for (int i = 0; i < number; i++) {
			'Click on test case status chip for test case i'
			clickOnTestCaseStatusChip()

			'Input test result for test case'
			inputTestCaseResult(status)

			'Click Next button to move to next test case i+1'
			clickNextButton()
		}
		return this
	}

	public TestPak inputComment(String text) {
		WebUI.setText(commentTextArea, text)
		return this
	}

	public TestPak waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(30)
		return this
	}


	public TestPak verifyRetestThisTestCaseDialog(String status) {
		WebUI.verifyElementPresent(titleMsg(Message.RETEST_THIS_TEST_CASE_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(contentMsg(Message.RETEST_THIS_TEST_CASE_DIALOG_MSG), 1)

		return this
	}

	public TestPak clickRetestBtnOnDialog() {
		WebUI.click(btn("Retest"))
		return this
	}

	public TestPak clickCancelBtnOnDialog() {
		WebUI.click(btn("Cancel"))
		return this
	}
	
	public TestPak clickEndBtnOnDialog() {
		WebUI.click(btn("End"))
		return this
	}

	public TestPak clickConfirmBtnOnDialog() {
		WebUI.click(btn("Confirm"))
		return this
	}

	public TestPak verifyConfirmEndTestRunDialog() {
		WebUI.verifyElementPresent(titleMsg(Message.CONFIRM_END_TEST_CASE_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(contentMsg(Message.CONFIRM_END_TEST_CASE_DIALOG_MSG), 1)

		return this
	}

	public TestPak verifyConfirmToSkipThisTestCaseDialog() {
		WebUI.verifyElementPresent(titleMsg(Message.CONFIRM_TO_SKIP_THIS_TEST_CASE_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(contentMsg(Message.CONFIRM_TO_SKIP_THIS_TEST_CASE_DIALOG_MSG), 1)

		return this
	}

	public TestPak verifyTestCaseResult(String status) {
		WebUI.verifyElementPresent(testCaseResult(status), 1)

		return this
	}

	public TestPak verifyExecutionOrderInURL(String executionOrder) {
		String currentURL = WebUI.getUrl()
		boolean isExecutionOrderPresent = currentURL.contains("/executions/" + executionOrder + "/")
		assert isExecutionOrderPresent : "The URL does not contain the executionOrder ${executionOrder}"

		return this
	}

	public TestPak clickViewTestCaseResultsButton() {
		WebUI.click(viewTestCaseResultsButton)
		return this
	}

	public TestPak verifyActivityLog(String activity) {
		WebUI.verifyElementPresent(log(activity), 1)

		return this
	}

	public TestPak verifyLinkInComment(String expectedLink) {
		String actualLink = WebUI.getAttribute(anchor, 'href')

		actualLink = actualLink?.replaceAll(/\/$/, '')
		expectedLink = expectedLink?.replaceAll(/\/$/, '')

		boolean isVerified = actualLink == expectedLink
		assert isVerified : "Verification failed for link in the comment"

		return this
	}

	public TestPak verifyAttachmentButtonDisabled() {
		WebUI.verifyElementPresent(attachmentButton, 10)
		WebUI.verifyElementNotClickable(attachmentButton)
		return this
	}

	public TestPak verifyDefectButtonDisabled() {
		WebUI.verifyElementPresent(defectButton, 10)
		WebUI.verifyElementNotClickable(defectButton)
		return this
	}

	public TestPak verifyStartButtonDisabled() {
		WebUI.verifyElementPresent(startButton, 10)
		WebUI.verifyElementNotClickable(startButton)
		return this
	}

	public TestPak verifyEndTestRunButtonDisabled() {
		WebUI.verifyElementPresent(endTestRunButton, 10)
		WebUI.verifyElementNotClickable(endTestRunButton)
		return this
	}

	public TestPak verifyViewResultsButtonEnabled() {
		WebUI.verifyElementPresent(viewTestCaseResultsButton, 10)
		WebUI.verifyElementClickable(viewTestCaseResultsButton)
		return this
	}

	public TestPak verifyDefectLinked() {
		WebUI.verifyElementPresent(defectId, 10)
		return this
	}

	public TestPak verifyDefectUnlinked() {
		WebUI.verifyElementNotPresent(defectId, 10)
		return this
	}

	public TestPak closeNavigationWarningBanner() {
		WebUI.executeJavaScript("window.localStorage.setItem('manualExecution-TestRun-openNavigationWarningBanner', 'false')", null)
		return this
	}
	
	//	Action on The END TEST RUN Dialog
	public TestPak clickEndBtnOnEndTestRunDialog() {
		WebUI.click(btn("End"))
		return this
	}
	
	public TestPak verifyEndTestRunDialogIsDisappeared() {
		WebUI.verifyElementNotPresent(titleMsg(Message.END_TEST_RUN_TITLE), 10)
		return this
	}

}