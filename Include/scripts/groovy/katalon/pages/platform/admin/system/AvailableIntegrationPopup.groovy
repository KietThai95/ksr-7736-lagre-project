package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.fw.lib.BasePage

public class AvailableIntegrationPopup extends BasePage<AvailableIntegrationPopup> {
	private def searchInput = id("admin.systemIntegration.search")
	private def requestIntegrationButton = id("systemIntegration.availableIntegration.requestButton")
	private def integrationHeader = {text -> xpath("//h6[text()='$text']")}

	private def githubCard = id('systemIntegration.availableIntegration.board.title.github')
	private def azureReposCard = id("systemIntegration.availableIntegration.board.title.azurerepos")
	private def gitlabCard = id('systemIntegration.availableIntegration.board.title.gitlab')
	private def bitbucketCard = id("systemIntegration.availableIntegration.board.title.bitbucket")
	private def otherCard = id("systemIntegration.availableIntegration.board.title.others")
	private def jiraCard = id("systemIntegration.availableIntegration.board.title.jira")
	private def xrayCard = id("systemIntegration.availableIntegration.board.title.xray")
	private def azureDevopsCard = id("systemIntegration.availableIntegration.board.title.azuredevops")

	public AvailableIntegrationPopup clickAzureDevopsCard() {
		click(azureDevopsCard)
		return this
	}

	public AvailableIntegrationPopup clickGithubCard() {
		click(githubCard)
		return this
	}

	public AvailableIntegrationPopup clickCard(String cardType) {
		switch(cardType) {
			case IntegrationTypeEnum.GITHUB.toString():
				click(githubCard)
				break;
			case IntegrationTypeEnum.ADO.toString():
				click(azureDevopsCard)
				break;
			case IntegrationTypeEnum.AZURE_REPO.toString():
				click(azureReposCard)
				break;
			case IntegrationTypeEnum.JIRA.toString():
				click(jiraCard)
				break;
		}

		return this
	}

	public AvailableIntegrationPopup verifyTitle(){
		WebUI.verifyElementVisible(text("Available Integration"))
		return this
	}


	public AvailableIntegrationPopup verifyRequestIntegrationButtonClickable() {
		WebUI.verifyElementClickable(requestIntegrationButton)
		return this
	}

	public AvailableIntegrationPopup verifySearchInputPresent() {
		WebUI.verifyElementVisible(searchInput)
		return this
	}

	public AvailableIntegrationPopup verifyCodelessAutomationToolSection() {
		WebUI.verifyElementVisible(integrationHeader("Codeless automation tool"))
		WebUI.verifyElementText(css("[id*='systemIntegration.availableIntegration.board.title.katalonstudio']"), "Katalon Studio")
		return this
	}

	public AvailableIntegrationPopup verifyRepositorySection() {
		WebUI.verifyElementVisible(integrationHeader("Repository"))
		WebUI.verifyElementText(githubCard, "GitHub")
		WebUI.verifyElementText(gitlabCard, "GitLab")
		WebUI.verifyElementText(bitbucketCard, "Bitbucket")
		return this
	}

	public AvailableIntegrationPopup verifyALMSection() {
		WebUI.verifyElementVisible(integrationHeader("ALM and Test management"))
		WebUI.verifyElementText(jiraCard, "Jira")
		WebUI.verifyElementText(xrayCard, "XRay")
		WebUI.verifyElementText(azureDevopsCard, "Azure DevOps")
		return this
	}
}
