package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage

public class AzureDevOpsIntegrationSetupPage extends BasePage<AzureDevOpsIntegrationSetupPage> {
	
	private def createButton = id("main_layout.button.action")
	private def cancelButton = id("main_layout.button.cancel")
	private def testConnectionButton =  xpath("//button[text()='Test Connection']")
	private def patTextbox = id("alm.connection.fields.pat")
	private def orgUrlTextbox = id("alm.connection.fields.organizationAccountUrl")
	private def integrationNameTextbox = id("alm.connection.fields.integrationName")
	private def nameErrorText = id("alm.connection.fields.integrationName-helper-text")
	private def orgUrlErrorText = id("alm.connection.fields.organizationAccountUrl-helper-text")
	private def patErrorText = id("alm.connection.fields.pat-helper-text")
	private def descriptionTextbox = id("alm.connection.fields.description")
	private def connectionMessageText = xpath("//button[text()='Test Connection']/following-sibling::div/div")
	
	public AzureDevOpsIntegrationSetupPage inputIntegrationNameTextbox(String inetgrationName) {
		clearTextAndSendKeysByActions(integrationNameTextbox, inetgrationName)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage inputOrgUrlTextbox(String orhUrl) {
		clearTextAndSendKeysByActions(orgUrlTextbox, orhUrl)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage inputPATTextbox(String token, boolean isEncrypted = true) {
		if(isEncrypted) {
			clearTextByActions(patTextbox)
			WebUI.setEncryptedText(patTextbox, token)
		}else {
			clearTextAndSendKeysByActions(patTextbox, token)
		}
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage inputDescriptionTextbox(String description) {
		clearTextAndSendKeysByActions(descriptionTextbox, description)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage clickCreate() {
		click(createButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage clickCancel() {
		click(cancelButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage clickTestConnection() {
		click(testConnectionButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyTestConnectionButtonClickable() {
		WebUI.verifyElementClickable(testConnectionButton)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyTitle() {
		WebUI.verifyElementVisible(text("Azure DevOps Integration Setup"))
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyIntegrationNameTextboxPresent() {
		WebUI.verifyElementVisible(integrationNameTextbox)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyValueIntegrationNameTextbox(String value) {
		WebUI.verifyElementAttributeValue(integrationNameTextbox, "value", value, 5)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyOrgUrlTextboxPresent() {
		WebUI.verifyElementVisible(orgUrlTextbox)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyOrgUrlTextboxDisabled() {
		WebUI.verifyElementHasAttribute(orgUrlTextbox, "disabled", 5)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyDescriptionTextboxPresent() {
		WebUI.verifyElementVisible(descriptionTextbox)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyPATTextboxPresent() {
		WebUI.verifyElementVisible(patTextbox)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyNameErrorText(String error) {
		WebUI.verifyElementText(nameErrorText, error)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyOrgUrlErrorText(String error, String type = "") {
		
		if(type.length() == 0) {
			WebUI.verifyElementText(orgUrlErrorText, error)
			return this
		}
		
		String url, typeText;
		switch(type) {
			case IntegrationTypeEnum.JIRA.toString():
				url = "http(s)://your-domain.atlassian.net"
				typeText = "Jira"
				break
			default:
				url = "http(s)://dev.azure.com/your-organization"
				typeText = "Azure DevOps"
		}
		
		WebUI.verifyElementText(orgUrlErrorText, String.format(error, typeText, url))
		return this
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyPATErrorText(String error) {
		WebUI.verifyElementText(patErrorText, error)
		return this
	}
	
	public AzureDevOpsIntegrationSetupPage verifyIntegrationMessage(String message) {
		WebUI.verifyElementText(connectionMessageText, message)
		return this
	}
	
	
}
