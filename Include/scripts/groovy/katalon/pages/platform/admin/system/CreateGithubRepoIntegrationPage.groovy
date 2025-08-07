package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class CreateGithubRepoIntegrationPage extends BasePage<CreateGithubRepoIntegrationPage>{

	private def createButton = id("main_layout.button.action")
	private def cancelButton = id("main_layout.button.cancel")
	private def testConnectionButton = id("repository.item.connection.button.testConnection.id")
	private def patTextbox = id("repository.item.connection.fields.pat")
	private def orgUrlTextbox = id("repository.item.connection.fields.organizationAccountUrl")
	private def integrationNameTextbox = id("repository.item.connection.fields.integrationName")
	private def descriptionTextarea = id("repository.item.description.textField.id")
	private def linkExecutionCheckbox = xpath("//*[@id='repository.item.linkExecution.checkbox.id']/..")
	private def linkExecutionCheckboxLabel = xpath("//input[@id='repository.item.linkExecution.checkbox.id']/../following-sibling::span")
	
	
	public CreateGithubRepoIntegrationPage clickCreate() {
		click(createButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage clickCancel() {
		click(cancelButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage clickTestConnection() {
		click(testConnectionButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyTitle() {
		WebUI.verifyElementVisible(text("GitHub Repository Integration"))
		return this
	}
	
	
	public CreateGithubRepoIntegrationPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyTestConnectionButtonClickable() {
		WebUI.verifyElementClickable(testConnectionButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyIntegrationNameTextboxPresent() {
		WebUI.verifyElementVisible(integrationNameTextbox)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyOrgUrlTextboxPresent() {
		WebUI.verifyElementVisible(orgUrlTextbox)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyPATTextboxPresent() {
		WebUI.verifyElementVisible(patTextbox)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyDescriptionTextareaPresent() {
		WebUI.verifyElementVisible(descriptionTextarea)
		return this
	}
	
	public CreateGithubRepoIntegrationPage verifyLinkExecutionCheckboxPresent() {
		WebUI.verifyElementVisible(linkExecutionCheckbox)
		WebUI.verifyElementText(linkExecutionCheckboxLabel, "Link existing test execution results with test cases having the exact same paths and names.")
		return this
	}
}
