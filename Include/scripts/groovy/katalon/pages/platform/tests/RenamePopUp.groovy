package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class RenamePopUp extends BasePage<RenamePopUp>{
	def instructionMessage = { message -> xpath("//*[@role='dialog']//li[contains(@class,'error') and text()='$message']") }
	TestObject renameInput = xpath("//*[@role='dialog']//input")
	TestObject title = xpath("//*[@role='dialog']//*[contains(@class,'Title') and starts-with(text(),'Rename Test ')]")
	TestObject inputLabel = xpath("//*[@role='dialog']//*[text()='Name']")
	TestObject clearInputBtn = css("*[role='dialog'] *[data-testid='clear-input']")
	TestObject saveBtn = xpath("//*[@role='dialog']//button[contains(text(),'Save')]")
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[contains(text(),'Cancel')]")
	TestObject xBtn = xpath("//*[starts-with(text(),'Rename Test')]//*[@data-icon='xmark']")

	public RenamePopUp inputName(String name) {
		clearTextAndSendKeysByActions(renameInput, name)
		return this
	}

	public RenamePopUp clickSaveButton() {
		WebUI.click(saveBtn)
		return this
	}

	public RenamePopUp clickCancelButton() {
		WebUI.click(cancelBtn)
		return this
	}

	public RenamePopUp clickClearInputButton() {
		WebUI.click(clearInputBtn)
		return this
	}

	public RenamePopUp clearNameInput() {
		clearTextByActions(renameInput)
		return this
	}

	public RenamePopUp verifySaveBtnNotClickable() {
		WebUI.verifyElementNotClickable(saveBtn)
		return this
	}

	public RenamePopUp verifySaveBtnClickable() {
		WebUI.verifyElementClickable(saveBtn)
		return this
	}

	public RenamePopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public RenamePopUp verifyClearInputBtnClickable() {
		WebUI.verifyElementClickable(clearInputBtn)
		return this
	}

	public RenamePopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public RenamePopUp verifyInstructionMessage(String message) {
		WebUI.verifyElementVisible(instructionMessage(message))
		return this
	}

	public RenamePopUp verifyPopUpDisplayed() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(inputLabel)
		WebUI.verifyElementVisible(renameInput)
		return this
	}
}
