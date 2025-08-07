package katalon.pages.platform.admin.user

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.pages.platform.admin.project.ProjectIntegrationPage



public class PersonalIntegrationPage extends ProjectIntegrationPage {

	private def katalonApiKeyTab = id("apiKey")
	private def adoTable = xpath("//p[text()='ALM & Test Management']/following-sibling::div/div[@role='grid']")
	private def commonActionButtonLocator = { String name,type,actionName -> xpath("//*[text()='$name']/../preceding-sibling::div[text()='$type']/ancestor::div[@data-field='name']/following-sibling::div//button[@aria-label='$actionName']")}
	private def configurationButton = { String name, type -> commonActionButtonLocator(name, type, 'Configure')}
	private def editButton = { String name, type -> commonActionButtonLocator(name, type, 'New configuration')}
	private def deleteButton = { String name, type -> commonActionButtonLocator(name, type, 'Delete')}
	private def titleDialog = id("userSetting.userIntegration.deleteDialog.message")
	private def contentDialog = xpath("//*[@id='userSetting.userIntegration.deleteDialog.message']/following-sibling::div/p")
	private def confirmButton = id("userSetting.userIntegration.deleteDialog.confirm")
	private def cancelButton = id("userSetting.userIntegration.deleteDialog.cancel")
	
	public PersonalIntegrationPage clickAPIKeyTab() {
		WebUI.click(katalonApiKeyTab)
		return this
	}
	
	public PersonalIntegrationPage clickConfigureButton(String integrationUrl, String type) {
		WebUI.click(configurationButton(integrationUrl, type))
		return this
	}
	
	public PersonalIntegrationPage clickEditButton(String integrationUrl, String type) {
		WebUI.click(editButton(integrationUrl, type))
		return this
	}
	
	public PersonalIntegrationPage clickDeleteButton(String integrationUrl, String type) {
		WebUI.click(deleteButton(integrationUrl, type))
		return this
	}
	
	public PersonalIntegrationPage clickConfirmButton() {
		WebUI.click(confirmButton)
		return this
	}
	
	public PersonalIntegrationPage clickCancelButton() {
		WebUI.click(cancelButton)
		return this
	}

	public PersonalIntegrationPage verifyADOTable() {
		WebUI.verifyElementVisible(almHeader)
		WebUI.verifyElementVisible(adoTable)
		WebUI.verifyElementVisible(urlColumnHeader)
		WebUI.verifyElementVisible(descriptionColumnHeader)
		WebUI.verifyElementVisible(statusColumnHeader)
		return this
	}

	public PersonalIntegrationPage verifyConfigureButtonClickable(String integrationUrl, String type) {
		WebUI.verifyElementClickable(configurationButton(integrationUrl, type))
		return this
	}
	
	public PersonalIntegrationPage verifyTitleDeleteDialog() {
		WebUI.verifyElementText(titleDialog, "Remove Personal Access Token")
		return this
	}
	
	public PersonalIntegrationPage verifyContentDeleteDialog() {
		WebUI.verifyElementText(contentDialog, "Are you sure you want to remove this personal access token? This action cannot be undone!")
		return this
	}
	
}
