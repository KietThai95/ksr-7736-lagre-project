package katalon.pages.platform.tests
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class CreateTestCasePopUp extends BasePage<CreateTestCasePopUp>{
	def instructionMessage = { message -> xpath("//*[@role='dialog']//li[contains(@class,'error') and text()='$message']") }
	def item = { name -> xpath("//*[@id='testCaseForm']//li[@role='treeitem']//span[text()='$name']") }
	TestObject nameInput = css("[role='dialog'] input[name='name']")
	TestObject createButton = xpath("//*[@role='dialog']//button[text()='Create']")
	TestObject cancelButton = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject clearInputButton = css("*[role='dialog'] *[data-testid='clear-input']")
	TestObject saveandcreateButton = xpath("//*[@role='dialog']//button[text()='Save & Create Another']")
	TestObject xBtn = xpath("//*[text()='Create Test Case']//*[@data-icon='xmark']")
	TestObject location = xpath("//*[./*[contains(text(),'Selected path:')]]//ol")

	public CreateTestCasePopUp verifyCreateTestCasePopUpVisible() {
		WebUI.verifyElementVisible(text('Create Test Case'))
		WebUI.verifyElementVisible(xpath("//*[(text()='Create Test Case')]//following-sibling::*//*[contains(text(),'Name')]"))
		WebUI.verifyElementVisible(xpath("//*[@role='dialog']//*[contains(@placeholder,'Enter Test Case Name')]"))
		WebUI.verifyElementVisible(xpath("//*[(text()='Create Test Case')]//following-sibling::*//*[contains(text(),'Description')]"))
		WebUI.verifyElementVisible(xpath("//*[@role='dialog']//*[contains(@placeholder,'Enter Description')]"))
		WebUI.verifyElementVisible(xpath("//*[(text()='Create Test Case')]//following-sibling::*//*[contains(text(),'Precondition')]"))
		WebUI.verifyElementVisible(xpath("//*[@role='dialog']//*[contains(@placeholder,'Enter Precondition')]"))
		return this
	}

	public CreateTestCasePopUp inputTestCaseName(String testCaseName) {
		clearTextAndSendKeysByActions(nameInput, testCaseName)
		return this
	}

	public CreateTestCasePopUp inputContentOfTestCase(String description, String precondition) {
		WebUI.setText(xpath("//*[@role='dialog']//*[contains(@placeholder,'Enter Description')]"), description)
		WebUI.setText(xpath("//*[@role='dialog']//*[contains(@placeholder,'Enter Precondition')]"), precondition)
		return this
	}

	public CreateTestCasePopUp verifyCreateBtnClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public CreateTestCasePopUp verifyCreateBtnNotClickable() {
		WebUI.verifyElementNotClickable(createButton)
		return this
	}

	public CreateTestCasePopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public CreateTestCasePopUp verifySaveAndCreateAnotherBtnClickable() {
		WebUI.verifyElementClickable(saveandcreateButton)
		return this
	}

	public CreateTestCasePopUp verifySaveAndCreateAnotherBtnNotClickable() {
		WebUI.verifyElementNotClickable(saveandcreateButton)
		return this
	}

	public CreateTestCasePopUp verifyClearInputBtnClickable() {
		WebUI.verifyElementClickable(clearInputButton)
		return this
	}

	public CreateTestCasePopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public CreateTestCasePopUp verifyInstructionMessage(String message) {
		WebUI.verifyElementVisible(instructionMessage(message))
		return this
	}

	public CreateTestCasePopUp clickCreateButton() {
		WebUI.click(createButton)
		return this
	}

	public CreateTestCasePopUp clickClearInputButton() {
		WebUI.click(clearInputButton)
		return this
	}

	public CreateTestCasePopUp clearNameInput() {
		clearTextByActions(nameInput)
		return this
	}

	public CreateTestCasePopUp verifyLocationVisible() {
		WebUI.verifyElementVisible(text("Location"))
		WebUI.verifyElementVisible(location)
		WebUI.verifyElementVisible(item("Katalon Cloud"))
		return this
	}

	public CreateTestCasePopUp selectItemInLocation(String name) {
		WebUI.click(item(name))
		return this
	}

	public CreateTestCasePopUp verifyLocationPath(String... path) {
		WebUI.verifyMatch(WebUI.getText(location), String.join("\n", path), false)
		return this
	}
}