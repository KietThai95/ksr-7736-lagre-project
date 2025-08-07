package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class DeletePopUp extends BasePage<DeletePopUp>{
	def titleName = { name -> xpath("//*[@role='dialog']//*[contains(@class,'Title') and text()='$name']") }
	TestObject deleteBtn = xpath("//*[@role='dialog']//button[contains(text(),'Delete')]")
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[contains(text(),'Cancel')]")
	TestObject errorMessage = css("*[role='dialog'] .MuiAlert-message")
	TestObject descriptionMessage = xpath("//*[@role='dialog']//*[contains(@class,'DialogContent')]")
	TestObject xBtn = xpath("//*[contains(text(),'Delete')]//*[@data-icon='xmark']")

	public DeletePopUp clickDeleteButton() {
		WebUI.click(deleteBtn)
		return this
	}

	public DeletePopUp clickCancelButton() {
		WebUI.click(cancelBtn)
		return this
	}

	public DeletePopUp verifyErrorMessage(String expectedMessage) {
		WebUI.verifyMatch(WebUI.getText(errorMessage), expectedMessage, false)
		return this
	}

	public DeletePopUp verifyDeleteBtnClickable() {
		WebUI.verifyElementClickable(deleteBtn)
		return this
	}

	public DeletePopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}
	
	public DeletePopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public DeletePopUp verifyPopUpDisplayed(String title, String description) {
		WebUI.verifyElementVisible(titleName(title))
		WebUI.verifyMatch(WebUI.getText(descriptionMessage), description, false)
		return this
	}
}
