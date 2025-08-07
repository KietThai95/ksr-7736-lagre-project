package katalon.pages.platform.admin.account

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message
import katalon.fw.lib.BasePage



public class EditAccountInfoPopup extends BasePage<AccountGeneralPage> {
	
	private def title = css("div.MuiDialogTitle-root")
	private def logo = css(".MuiDialogContent-root div.MuiAvatar-root")
	private def editLogoBtn = id("accountGeneral.dialog.edit.logoEdit")
	private def companyNameInputField = id("accountGeneral.dialog.edit.name")
	private def billingNameInputField = id("accountGeneral.dialog.edit.billingName")
	private def billingEmailInputField = id("accountGeneral.dialog.edit.billingEmail")
	private def cancelBtn = id("accountGeneral.dialog.edit.cancel")
	private def saveBtn = id("accountGeneral.dialog.edit.save")
	private def errorCompanyNameText = css("[id='accountGeneral.dialog.edit.name-helper-text']")
	private def errorEmailText = css("[id='accountGeneral.dialog.edit.billingEmail-helper-text']")
	
	
	public EditAccountInfoPopup inputCompanyName(String companyName) {
		WebUI.verifyElementVisible(companyNameInputField)
		clearTextAndSendKeysByActions(companyNameInputField, companyName)
		return this
	}
	
	public EditAccountInfoPopup inputBillingName(String billingName) {
		WebUI.verifyElementVisible(billingNameInputField)
		clearTextAndSendKeysByActions(billingNameInputField, billingName)
		return this
	}
	
	public EditAccountInfoPopup inputBillingEmail(String email) {
		WebUI.verifyElementVisible(billingEmailInputField)
		clearTextAndSendKeysByActions(billingEmailInputField, email)
		return this
	}
	
	public EditAccountInfoPopup clickSave() {
		click(saveBtn)
		return this
	}
	
	public EditAccountInfoPopup clickCancel() {
		click(cancelBtn)
		return this
	}
	
	
	
	public EditAccountInfoPopup verifyTitle(){
		WebUI.verifyElementText(title, "Edit Account Information")
		return this
	}
	
	public EditAccountInfoPopup verifyLogoPresent(){
		WebUI.verifyElementVisible(logo)
		WebUI.verifyElementText(xpath("//*[text()='Company logo']/following-sibling::div//p"), "Click to upload PNG, JPG\n400x400 or larger recommended. Max 5MB")
		return this
	}
	
	public EditAccountInfoPopup verifyEditPhotoClickable(){
		WebUI.verifyElementClickable(editLogoBtn)
		return this
	}
	
	public EditAccountInfoPopup verifyCompanyNameInputFieldPresent() {
		WebUI.verifyElementVisible(companyNameInputField)
		return this
	}
	
	public EditAccountInfoPopup verifyBillingNameInputFieldPresent() {
		WebUI.verifyElementVisible(billingNameInputField)
		return this
	}
	
	public EditAccountInfoPopup verifyBillingEmailInputFieldPresent() {
		WebUI.verifyElementVisible(billingEmailInputField)
		return this
	}
	
	public EditAccountInfoPopup verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}
	
	public EditAccountInfoPopup verifySaveBtnClickable() {
		WebUI.verifyElementClickable(saveBtn)
		return this
	}
	
	public EditAccountInfoPopup verifySaveBtnPresent() {
		WebUI.verifyElementVisible(saveBtn)
		return this
	}
	
	public EditAccountInfoPopup verifyErrorEmptyMessage() {
		WebUI.verifyElementText(errorCompanyNameText, Message.EMPTY_COMPANY_NAME_ERROR)
		return this
	}
	
	public EditAccountInfoPopup verifyErrorInvalidEmailMessage() {
		WebUI.verifyElementText(errorEmailText, Message.INVALID_EMAIL_ERROR)
		return this
	}
	
}
