package katalon.pages.platform.manualtest
import org.openqa.selenium.Keys
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.BasePage

public class TestRunDialog extends BasePage<TestRunDialog>{
	private TestObject testRunName = xpath("//input[@data-testid='test-run-text-field-name']")
	private TestObject x = xpath("//div[text()='Enter Test Result']//button")
	private TestObject saveDialogButton = xpath("//button[@data-testid='test-run-confirmation-dialog-confirm-button']")
	private TestObject CancelButtonOnConfirmDialog = xpath("(//button[(text()='Cancel')])[2]")
	private def msg = {String msg -> xpath("//div[text()='${msg}']")}
	private def inputTCResult = {String status -> xpath("//ul[@role='menu']//li[@data-testid='status-item${status}']")}
	private def inputTestResultCell = {String rowId, String colId -> xpath("//div[@data-rowindex=${rowId}]//div[@data-colindex=${colId}]//div[@data-testid='status-chip']//span")}
	private def inputEnvCell = {String rowId, String fieldName -> xpath("//div[@data-testid='environment-row' and .//span][${rowId}]//div[@data-testid='${fieldName}']//input")}

	public TestRunDialog selectTestSuite(String rowID) {
		WebUI.click(cell(rowID, "selectRow"))
		return this
	}

	public TestRunDialog openTestSuite(String rowID) {
		WebUI.click(cell(rowID, "__detail_panel_toggle__"))
		return this
	}

	public TestRunDialog inputTestRunName(String name) {
		clearTextAndSendKeysByActions(testRunName, name)
		return this
	}

	public TestRunDialog inputEnv(String rowId, String os, String osVersion, String browser, String brVersion) {
		selectOption(rowId, "osName", os)
		selectOption(rowId, "osVersion", osVersion)
		selectOption(rowId, "browserName", browser)
		selectOption(rowId, "browserVersion", brVersion)
		return this
	}

	private void selectOption(String rowId, String fieldName, String value) {
		TestObject cell = inputEnvCell(rowId, fieldName)
		WebUI.setText(cell, value)
		WebUI.sendKeys(cell, Keys.chord(Keys.ARROW_DOWN, Keys.ENTER))
	}

	public TestRunDialog inputTestCaseResult(String rowId, String colId, String status) {
		WebUI.click(inputTestResultCell(rowId, colId))
		WebUI.click(inputTCResult(status))
		WebUI.delay(1)
		return this
	}

	public TestRunDialog deleteSession(String rowID) {
		WebUI.click(cell(rowID, "actions"))
		return this
	}

	public TestRunDialog clickAddNewEnvButton() {
		WebUI.click(btn("Add New Environment"))
		return this
	}

	public TestRunDialog clickNextButton() {
		WebUI.click(btn("Next"))
		return this
	}

	public TestRunDialog clickCancelButton() {
		WebUI.click(btn("Cancel"))
		return this
	}
	
	public TestRunDialog clickRunButton() {
		WebUI.click(btn("Run"))
		return this
	}
	
	public TestRunDialog clickPreviousButton() {
		WebUI.click(btn("Previous"))
		return this
	}

	public TestRunDialog clickXButton() {
		WebUI.click(X)
		return this
	}

	public TestRunDialog clickSaveButton() {
		WebUI.click(btn("Save"))
		return this
	}

	public TestRunDialog clickDiscardButton() {
		WebUI.click(btn("Discard"))
		return this
	}

	public TestRunDialog clickBackToEditButton() {
		WebUI.click(CancelButtonOnConfirmDialog)
		return this
	}

	public TestRunDialog clickSaveDialogButton() {
		WebUI.click(saveDialogButton)
		return this
	}


	public TestRunDialog verifyDiscardTestResultPresent() {
		WebUI.verifyElementPresent(msg(Message.DISCARD_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(msg(Message.DISCARD_TEST_RESULT), 1)

		return this
	}

	public TestRunDialog verifyConfirmTestResultPresent() {
		WebUI.verifyElementPresent(msg(Message.CONFIRM_DIALOG_TITLE), 1)
		WebUI.verifyElementPresent(msg(Message.CONFIRM_TEST_RESULT), 1)

		return this
	}
}