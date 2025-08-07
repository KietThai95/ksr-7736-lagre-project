package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class MoveToPopUp extends BasePage<MoveToPopUp>{
	def subFolderInTreeView = { name -> xpath("//*[@role='dialog']//*[text() = '$name']") }
	def titleName = { name -> xpath("//*[@role='dialog']//*[contains(@class,'Title') and text()='$name']") }
	def repoName = { name -> xpath("//*[@role='dialog']//*[./*[contains(@class,'cloud') or contains(@class,'folder-bookmark')]]//following-sibling::*[text()='$name']") }

	TestObject errorMessage = css("*[role='dialog'] .MuiAlert-message")
	TestObject loadingIcon = xpath("//*[@role='dialog']//*[contains(@class,'spinner')]")
	TestObject moveBtn = xpath("//*[@role='dialog']//button[text()='Move']")
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject selectLocationTitle = xpath("//*[@role='dialog']//*[text()='Select Location:']")
	TestObject folderInSelectLocation = xpath("//*[@role='dialog']//*[contains(@class,'folder')]")
	TestObject xBtn = xpath("//*[contains(text(),'Move')]//*[@data-icon='xmark']")

// Action part
	public MoveToPopUp selectNewFolder(String folderName) {
		WebUI.waitForElementClickable(subFolderInTreeView(folderName), 5)
		click(subFolderInTreeView(folderName))
		return this
	}

	public MoveToPopUp clickMoveBtn() {
		WebUI.click(moveBtn)
		return this
	}

	public MoveToPopUp clickCancelBtn() {
		WebUI.click(cancelBtn)
		return this
	}

// Verification part
	public MoveToPopUp verifyErrorMessage(String expectedMessage) {
		WebUI.verifyMatch(WebUI.getText(errorMessage), expectedMessage, false)
		return this
	}

	public MoveToPopUp waitForPopUpLoaded() {
		WebUI.verifyElementNotPresent(loadingIcon, GlobalVariable.sleepSomeTime)
		return this
	}

	public MoveToPopUp verifyMoveBtnClickable() {
		WebUI.verifyElementClickable(moveBtn)
		return this
	}

	public MoveToPopUp verifyMoveBtnNotClickable() {
		WebUI.verifyElementNotClickable(moveBtn)
		return this
	}

	public MoveToPopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public MoveToPopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public MoveToPopUp verifyPopUpDisplayed(String title) {
		WebUI.verifyElementVisible(titleName(title))
		WebUI.verifyElementVisible(selectLocationTitle)
		WebUI.verifyElementVisible(folderInSelectLocation)
		return this
	}
}