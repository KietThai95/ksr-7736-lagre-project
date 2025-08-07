package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class FolderPopUp extends BasePage<FolderPopUp>{
	
	def instructionMessage = { message -> xpath("//*[@role='dialog']//li[contains(@class,'error') and text()='$message']") }
	
	// Create Folder Popup
	TestObject title = xpath("//*[@role='dialog']//*[(text()='Create Folder')]")
	TestObject nameInput = xpath("//*[@role='dialog']//input")
	TestObject clearInputBtn = css("*[role='dialog'] *[data-testid='clear-input']")
	TestObject createBtn = btn("Create")
	TestObject cancelBtn = btn("Cancel")
	TestObject xBtn = xpath("//*[text()='Create Folder']//*[@data-icon='xmark']")
	TestObject gitCommitTxt = xpath("//*[@id='git.commit.message']")
	 
	// Duplicate Folder Popup
	TestObject duplicateBtn = btn("Duplicate")
	
	
	public String getCommitMsg() {
		WebUI.click(gitCommitTxt)
		String msg = WebUI.getText(gitCommitTxt)
		return msg
	}
		
	public FolderPopUp clickDuplicateBtn() {
		WebUI.click(duplicateBtn)
		return this
	}
	
	public FolderPopUp inputName(String name) {
		clearTextAndSendKeysByActions(nameInput, name)
		return this
	}

	// Create Folder PopUp
	public FolderPopUp clickClearInputButton() {
		WebUI.click(clearInputBtn)
		return this
	}

	public FolderPopUp clearNameInput() {
		clearTextByActions(nameInput)
		return this
	}

	// Duplicate Folder PopUp
	
	
	// Verification 
	public FolderPopUp verifyCreateFolderPopUpVisible() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(text("Name"))
		WebUI.verifyElementVisible(nameInput)
		return this
	}

	public FolderPopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public FolderPopUp verifyCreateBtnClickable() {
		WebUI.verifyElementClickable(createBtn)
		return this
	}

	public FolderPopUp verifyCreateBtnNotClickable() {
		WebUI.verifyElementNotClickable(createBtn)
		return this
	}

	public FolderPopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public FolderPopUp verifyClearInputBtnClickable() {
		WebUI.verifyElementClickable(clearInputBtn)
		return this
	}

	public FolderPopUp verifyInstructionMessage(String message) {
		WebUI.verifyElementVisible(instructionMessage(message))
		return this
	}
}
