package katalon.pages.platform.admin.project

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage



public class ConfigureGitHubIntegrationPage extends BasePage<ConfigureGitHubIntegrationPage>{

	private def cancelButton = id("main_layout.button.cancel")
	private def saveButton = id("main_layout.button.secondary.action")
	private def proceedButton = id("main_layout.button.action")
	private def nameInputField = id("repository.item.integration.directoryName.id")
	private def errorNameText = id("repository.item.integration.directoryName.id-helper-text")
	private def urlInputField = id("repository.item.integration.directory.id")
	private def errorUrlText = id("repository.item.integration.directory.id-helper-text")
	private def descriptionInputField = id("repository.item.integration.description.id")
	private def linkTestExecutionCheckbox = id("repository.item.integration.linkTestExecution.id")
	private def repoNameReviewText = xpath("//*[local-name()='svg'][@data-icon='folder-tree']/following-sibling::p[2]")
	private def repoIcon = xpath("//*[local-name()='svg'][@data-icon='folder-tree']")
	private def branchReviewText = xpath("//*[local-name()='svg'][@data-icon='code-branch']/following-sibling::p[2]")
	private def directoryReviewText = xpath("//*[local-name()='svg'][@data-icon='folder']/following-sibling::p[2]")
	 
	
	public ConfigureGitHubIntegrationPage inputName(String name) {
		WebUI.waitForElementVisible(nameInputField, 5)
		WebUI.sendKeys(nameInputField, name)
		return this
	}

	public ConfigureGitHubIntegrationPage inputUrl(String url) {
		WebUI.waitForElementVisible(urlInputField, 5)
		clearTextAndSendKeysByActions(urlInputField, url)
		return this
	}

	public ConfigureGitHubIntegrationPage inputDescription(String description) {
		WebUI.waitForElementVisible(descriptionInputField, 5)
		clearTextAndSendKeysByActions(descriptionInputField, description)
		return this
	}

	public ConfigureGitHubIntegrationPage clickCancel() {
		WebUI.click(cancelButton)
		return this
	}

	public ConfigureGitHubIntegrationPage clickSave() {
		WebUI.click(saveButton)
		return this
	}

	public ConfigureGitHubIntegrationPage clickProceed() {
		WebUI.click(proceedButton)
		return this
	}

	public ConfigureGitHubIntegrationPage checkLinkTestExecution() {
		WebUI.waitForElementVisible(linkTestExecutionCheckbox, 10)
		checkElement(linkTestExecutionCheckbox)
		return this
	}

	public ConfigureGitHubIntegrationPage uncheckLinkTestExecution() {
		WebUI.waitForElementVisible(linkTestExecutionCheckbox, 10)
		uncheckElement(linkTestExecutionCheckbox)
		return this
	}

	public ConfigureGitHubIntegrationPage waitForReviewSectionVisible() {
		waitUntilElementVisibleWithWebDriverWait(repoIcon, 30)
		return this
	}
	
	public ConfigureGitHubIntegrationPage verifyErrorMessageName(String message) {
		WebUI.verifyElementText(errorNameText, message, FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
	
	public ConfigureGitHubIntegrationPage verifyErrorMessageUrl(String message, String type = "") {
		println type
		println getErrorType(type)
		waitUntilElementVisibleWithWebDriverWait(errorUrlText, 30)
		
		if(type.length() == 0) {
			WebUI.verifyElementText(errorUrlText, message, FailureHandling.CONTINUE_ON_FAILURE)
			return this
		}
		
		WebUI.verifyElementText(errorUrlText, String.format(message, getErrorType(type)), FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
	
	public ConfigureGitHubIntegrationPage verifyReviewSection(String repoName, String branch, String directory = "/") {
		WebUI.verifyElementText(repoNameReviewText, repoName)
		WebUI.verifyElementText(branchReviewText, branch)
		WebUI.verifyElementText(directoryReviewText, directory)
		return this
	}
	
	public ConfigureGitHubIntegrationPage waitForPageLoad(){
		waitUntilElementInvisibleWithWebDriverWait(css("[role='progressbar']"), 30)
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
