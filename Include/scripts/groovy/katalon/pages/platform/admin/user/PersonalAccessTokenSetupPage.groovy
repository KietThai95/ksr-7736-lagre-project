package katalon.pages.platform.admin.user

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class PersonalAccessTokenSetupPage extends BasePage<PersonalAccessTokenSetupPage> {
	private def integrationNameText = xpath("//p[text()='Integration']/following-sibling::p")
	private def integrationUrlText = xpath("//p[text()='Integration']/following-sibling::a/p")
	private def emailInputField = id("user.setting_credential.email")
	private def tokenInputField = id("user.setting_credential")
	private def cancelButton = id("main_layout.button.cancel")
	private def saveButton = id("main_layout.button.action")
	private def tokenErrorMsg = id("user.setting_credential-helper-text")
	private def emailErrorMsg = id("user.setting_credential.email-helper-text")
	
	
	public PersonalAccessTokenSetupPage clickCancelButton() {
		WebUI.click(cancelButton)
		return this
	}
	
	public PersonalAccessTokenSetupPage clickSaveButton() {
		WebUI.click(saveButton)
		return this
	}
	
	public PersonalAccessTokenSetupPage enterEmail(String email) {
		sendKeysByActions(emailInputField, email)
		return this
	}
	
	public PersonalAccessTokenSetupPage enterToken(String token, boolean isEncrypted = true) {
		if(isEncrypted) {
			clearTextByActions(tokenInputField)
			WebUI.setEncryptedText(tokenInputField, token)
		}else {
			clearTextAndSendKeysByActions(tokenInputField, token)
		}
		
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyADOTitle() {
		WebUI.verifyElementVisible(text("Azure DevOps Personal Access Token"))
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyGitTitle() {
		WebUI.verifyElementVisible(text("GitHub Personal Access Token"))
		return this
	}
	
	public PersonalAccessTokenSetupPage verifySaveButtonClickable() {
		WebUI.verifyElementClickable(saveButton)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyTextHelper() {
		WebUI.verifyElementVisible(text("Use your Personal Access Token to securely connect Katalon with Azure DevOps"), FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementVisible(text("Authorizes data exchange between Azure DevOps and Katalon"), FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementVisible(text("Automates issue updates, collaboration, and real-time tracking"), FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyIntegrationNameAndUrl(String name, String url) {
		WebUI.verifyElementText(integrationNameText, name)
		WebUI.verifyElementText(integrationUrlText, url) ;
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyEmailInputField() {
		WebUI.verifyElementVisible(emailInputField)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyValueEmailInputField(String email) {
		WebUI.verifyEqual(email, WebUI.getAttribute(emailInputField, "value"))
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyTokenInputField() {
		WebUI.verifyElementVisible(tokenInputField)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyTokenErrorMsg(String error) {
		WebUI.verifyElementText(tokenErrorMsg, error)
		return this
	}
	
	public PersonalAccessTokenSetupPage verifyEmailErrorMsg(String error) {
		WebUI.verifyElementText(emailErrorMsg, error)
		return this
	}

}
