package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage

public class GitRepoIntegrationSetupPage extends BasePage<GitRepoIntegrationSetupPage> {

	private def createButton = id("main_layout.button.action")
	private def cancelButton = id("main_layout.button.cancel")
	private def testConnectionButton =  id("repository.item.connection.button.testConnection.id")
	private def patTextbox = id("repository.item.connection.fields.pat")
	private def orgUrlTextbox = id("repository.item.connection.fields.organizationAccountUrl")
	private def integrationNameTextbox = id("repository.item.connection.fields.integrationName")
	private def nameErrorText = id("repository.item.connection.fields.integrationName-helper-text")
	private def orgUrlErrorText = id("repository.item.connection.fields.organizationAccountUrl-helper-text")
	private def patErrorText = id("repository.item.connection.fields.pat-helper-text")
	private def descriptionTextbox = id("repository.item.description.textField.id")
	private def connectionMessageText = xpath("//button[text()='Test Connection']/following-sibling::div/div")

	public GitRepoIntegrationSetupPage inputIntegrationNameTextbox(String inetgrationName) {
		clearTextAndSendKeysByActions(integrationNameTextbox, inetgrationName)
		return this
	}

	public GitRepoIntegrationSetupPage inputOrgUrlTextbox(String orhUrl) {
		clearTextAndSendKeysByActions(orgUrlTextbox, orhUrl)
		return this
	}

	public GitRepoIntegrationSetupPage inputPATTextbox(String token, boolean isEncrypted = true) {
		if(isEncrypted) {
			clearTextByActions(patTextbox)
			WebUI.setEncryptedText(patTextbox, token)
		}else {
			clearTextAndSendKeysByActions(patTextbox, token)
		}
		return this
	}

	public GitRepoIntegrationSetupPage inputDescriptionTextbox(String description) {
		clearTextAndSendKeysByActions(descriptionTextbox, description)
		return this
	}

	public GitRepoIntegrationSetupPage clickCreate() {
		click(createButton)
		return this
	}

	public GitRepoIntegrationSetupPage clickCancel() {
		click(cancelButton)
		return this
	}

	public GitRepoIntegrationSetupPage clickTestConnection() {
		click(testConnectionButton)
		return this
	}

	public GitRepoIntegrationSetupPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public GitRepoIntegrationSetupPage verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public GitRepoIntegrationSetupPage verifyTestConnectionButtonClickable() {
		WebUI.verifyElementClickable(testConnectionButton)
		return this
	}

	public GitRepoIntegrationSetupPage verifyTitle() {
		WebUI.verifyElementVisible(text("Azure DevOps Integration Setup"))
		return this
	}

	public GitRepoIntegrationSetupPage verifyIntegrationNameTextboxPresent() {
		WebUI.verifyElementVisible(integrationNameTextbox)
		return this
	}

	public GitRepoIntegrationSetupPage verifyValueIntegrationNameTextbox(String value) {
		WebUI.verifyElementAttributeValue(integrationNameTextbox, "value", value, 5)
		return this
	}

	public GitRepoIntegrationSetupPage verifyOrgUrlTextboxPresent() {
		WebUI.verifyElementVisible(orgUrlTextbox)
		return this
	}

	public GitRepoIntegrationSetupPage verifyOrgUrlTextboxDisabled() {
		WebUI.verifyElementHasAttribute(orgUrlTextbox, "disabled", 5)
		return this
	}

	public GitRepoIntegrationSetupPage verifyDescriptionTextboxPresent() {
		WebUI.verifyElementVisible(descriptionTextbox)
		return this
	}

	public GitRepoIntegrationSetupPage verifyPATTextboxPresent() {
		WebUI.verifyElementVisible(patTextbox)
		return this
	}

	public GitRepoIntegrationSetupPage verifyNameErrorText(String error) {
		WebUI.verifyElementText(nameErrorText, error)
		return this
	}

	public GitRepoIntegrationSetupPage verifyOrgUrlErrorText(String error, String type = "") {
		
		if(type.length() == 0) {
			WebUI.verifyElementText(orgUrlErrorText, error)
			return this
		}
		
		String url, typeText;
		switch(type) {
			case IntegrationTypeEnum.AZURE_REPO.toString():
				url = "https://dev.azure.com/organization"
				typeText = "Azure"
				break
			default:
				url = "https://github.com/organization"
				typeText = "GitHub"
		}
		WebUI.verifyElementText(orgUrlErrorText, String.format(error, typeText, url))
		return this
	}

	public GitRepoIntegrationSetupPage verifyPATErrorText(String error) {
		WebUI.verifyElementText(patErrorText, error)
		return this
	}

	public GitRepoIntegrationSetupPage verifyIntegrationMessage(String message, String type = "") {
		if(type.length() == 0) {
			WebUI.verifyElementText(connectionMessageText, message)
			return this
		}
		
		WebUI.verifyElementText(connectionMessageText, String.format(message, getErrorType(type)))
		
		return this
	}
	
	private String getErrorType(String type) {
		switch(type) {
			case IntegrationTypeEnum.AZURE_REPO.toString():
				return "Azure"
			default:
				return "GitHub"
		}
	}
}
