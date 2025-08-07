package katalon.pages.platform.admin.user

import katalon.fw.lib.BasePage

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


public class EditUserInformationPopup extends BasePage<EditUserInformationPopup> {

	private def cancelButton = id("userProfile.dialog.userProfile.cancel")
	private def saveButton = id("userProfile.dialog.userProfile.save")
	private def phoneNumberTextbox = id("userProfile.dialog.userProfile.phoneNumber")
	private def titleDropdown = id("userProfile.dialog.userProfile.jobTitle")
	private def titleItem = {text -> css("li[role='option'][data-value='$text']")}
	private def phoneErrorText = id("userProfile.dialog.userProfile.phoneNumber-helper-text")

	public EditUserInformationPopup clickTitleDropdown() {
		WebUI.click(titleDropdown)
		return this
	}

	public EditUserInformationPopup clickCancel() {
		WebUI.click(cancelButton)
		return this
	}

	public EditUserInformationPopup clickSave() {
		WebUI.click(saveButton)
		return this
	}
	
	public EditUserInformationPopup inputPhone(String phone) {
		clearTextAndSendKeysByActions(phoneNumberTextbox, phone)
		return this
	}
	
	public EditUserInformationPopup selecTitle(String title) {
		WebUI.click(titleDropdown)
		WebUI.click(titleItem(title))
		return this
	}

	public EditUserInformationPopup verifyTitle() {
		WebUI.verifyElementText(css("div.MuiDialogTitle-root"), "Edit Information")
		return this
	}

	public EditUserInformationPopup verifyEmail(String email) {
		WebUI.verifyElementText(xpath("//p[text()='Email']/following-sibling::div/p"), email)
		return this
	}

	public EditUserInformationPopup verifyMobileNumberTextboxPresent() {
		WebUI.verifyElementVisible(phoneNumberTextbox)
		return this
	}

	public EditUserInformationPopup verifyTitleDropdownPresent() {
		WebUI.verifyElementVisible(titleDropdown)
		return this
	}

	public EditUserInformationPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public EditUserInformationPopup verifySaveButtonPresent() {
		WebUI.verifyElementVisible(saveButton)
		return this
	}

	public EditUserInformationPopup verifyItemListOfTitleDropdown() {
		WebUI.verifyElementVisible(titleItem("Team Lead/Manager"))
		WebUI.verifyElementVisible(titleItem("Quality Engineer"))
		WebUI.verifyElementVisible(titleItem("Automation Specialist"))
		WebUI.verifyElementVisible(titleItem("Manual Tester"))
		WebUI.verifyElementVisible(titleItem("Developer"))
		WebUI.verifyElementVisible(titleItem("Independent/Consultant"))
		WebUI.verifyElementVisible(titleItem("Director/VP/CTO"))
		return this
	}
	
	public EditUserInformationPopup verifyPhoneErrorMessage(String errorMessage) {
		WebUI.verifyElementText(phoneErrorText, errorMessage)
		return this
	}
}
