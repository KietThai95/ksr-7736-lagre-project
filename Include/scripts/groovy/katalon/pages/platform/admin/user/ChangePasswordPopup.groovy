package katalon.pages.platform.admin.user

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ChangePasswordPopup extends BasePage<ChangePasswordPopup> {
	private def cancelButton = id("userProfile.dialog.changePassword.button.cancel")
	private def changeButton = id("userProfile.dialog.changePassword.button.submit")
	private def currentPasswordTextbox = xpath("//*[text()='Current Password']/following-sibling::div//input")
	private def currentPasswordErrorText = id("userProfile.dialog.changePassword.label.currentPassword-helper-text")
	
	private def newPasswordTextbox = xpath("//*[text()='New Password']/following-sibling::div//input")
	private def newPasswordErrorText = id("userProfile.dialog.changePassword.label.newPassword-helper-text")
	
	private def confirmPasswordTextbox = xpath("//*[text()='Confirm Password']/following-sibling::div//input")
	private def confirmPasswordErrorText = id("userProfile.dialog.changePassword.label.confirmPassword-helper-text")
	
	public ChangePasswordPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}
	
	public ChangePasswordPopup clickChange() {
		WebUI.click(changeButton)
		return this
	}
	
	public ChangePasswordPopup inputCurrentPassword(String password, boolean isEncrypted = false){
		inputPassword(currentPasswordTextbox, password, isEncrypted)
		return this
	}
	
	public ChangePasswordPopup inputNewPassword(String password, boolean isEncrypted = false){
		inputPassword(newPasswordTextbox, password, isEncrypted)
		return this
	}
	
	public ChangePasswordPopup inputConfirmPassword(String password, boolean isEncrypted = false){
		inputPassword(confirmPasswordTextbox, password, isEncrypted)
		return this
	}
	
	public ChangePasswordPopup verifyTitle() {
		WebUI.verifyElementText(css("div.MuiDialogTitle-root"), "Change Password")
		return this
	}
	
	public ChangePasswordPopup verifyChangeButtonClickable() {
		WebUI.verifyElementClickable(changeButton)
		return this
	}
	
	public ChangePasswordPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public ChangePasswordPopup verifyCurrentPasswordTextboxPresent() {
		WebUI.verifyElementVisible(currentPasswordTextbox)
		return this
	}
	
	public ChangePasswordPopup verifyNewPasswordTextboxPresent() {
		WebUI.verifyElementVisible(newPasswordTextbox)
		return this
	}
	
	public ChangePasswordPopup verifyConfirmPasswordTextboxPresent() {
		WebUI.verifyElementVisible(confirmPasswordTextbox)
		return this
	}
	
	public ChangePasswordPopup verifyCurrentPasswordErrorMessage(String errorMsg) {
		WebUI.verifyElementText(currentPasswordErrorText, errorMsg)
		return this
	}
	
	public ChangePasswordPopup verifyNewPasswordErrorMessage(String errorMsg) {
		WebUI.verifyElementText(newPasswordErrorText, errorMsg)
		return this
	}
	
	public ChangePasswordPopup verifyConfirmPasswordErrorMessage(String errorMsg) {
		WebUI.verifyElementText(confirmPasswordErrorText, errorMsg)
		return this
	}
	
	public ChangePasswordPopup verifyErrorDialog(String errorMsg) {
		WebUI.verifyElementText(css("div.MuiDialogContent-root p"), errorMsg)
		return this
	}
	
	
	private inputPassword(TestObject passwordField, String password, boolean isEncrypted) {
		waitUntilElementVisibleWithWebDriverWait(passwordField, 10)
		clearTextByActions(passwordField)
		if(!isEncrypted) {
			WebUI.sendKeys(passwordField, password)
		}else {
			WebUI.setEncryptedText(passwordField, password)
		}
	}
	
	
}
