package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class CreateFolderPopUp extends BasePage<CreateFolderPopUp>{
	def instructionMessage = { message -> xpath("//*[@role='dialog']//li[contains(@class,'error') and text()='$message']") }
	TestObject title = xpath("//*[@role='dialog']//*[(text()='Create Folder')]")
	TestObject nameInput = xpath("//*[@role='dialog']//input")
	TestObject clearInputBtn = css("*[role='dialog'] *[data-testid='clear-input']")
	TestObject createBtn = btn("Create")
	TestObject cancelBtn = btn("Cancel")
	TestObject xBtn = xpath("//*[text()='Create Folder']//*[@data-icon='xmark']")

	public CreateFolderPopUp inputName(String name) {
		clearTextAndSendKeysByActions(nameInput, name)
		return this
	}

	public CreateFolderPopUp clickClearInputButton() {
		WebUI.click(clearInputBtn)
		return this
	}

	public CreateFolderPopUp clearNameInput() {
		clearTextByActions(nameInput)
		return this
	}

	public CreateFolderPopUp verifyCreateFolderPopUpVisible() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(text("Name"))
		WebUI.verifyElementVisible(nameInput)
		return this
	}

	public CreateFolderPopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public CreateFolderPopUp verifyCreateBtnClickable() {
		WebUI.verifyElementClickable(createBtn)
		return this
	}

	public CreateFolderPopUp verifyCreateBtnNotClickable() {
		WebUI.verifyElementNotClickable(createBtn)
		return this
	}

	public CreateFolderPopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public CreateFolderPopUp verifyClearInputBtnClickable() {
		WebUI.verifyElementClickable(clearInputBtn)
		return this
	}

	public CreateFolderPopUp verifyInstructionMessage(String message) {
		WebUI.verifyElementVisible(instructionMessage(message))
		return this
	}
}
