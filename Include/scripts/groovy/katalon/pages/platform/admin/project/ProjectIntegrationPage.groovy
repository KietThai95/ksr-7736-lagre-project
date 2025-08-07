package katalon.pages.platform.admin.project

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ProjectIntegrationPage extends BasePage<ProjectIntegrationPage>{

	protected def almHeader = xpath("//p[text()='ALM & Test Management']")
	private def adoTable = xpath("//p[text()='ALM & Test Management']/following-sibling::div/div[@role='treegrid']")
	private String commonTableXpath = "//p[text()='ALM & Test Management']/following-sibling::div"
	private def integrationColumnHeader = xpath(commonTableXpath+"//div[@role='columnheader'][@data-field='__tree_data_group__']")
	protected def urlColumnHeader = xpath(commonTableXpath+"//div[@role='columnheader'][@data-field='url']")
	protected def descriptionColumnHeader = xpath(commonTableXpath+"//div[@role='columnheader'][@data-field='description']")
	protected def statusColumnHeader = xpath(commonTableXpath+"//div[@role='columnheader'][@data-field='status']")
	private def adoRow = {String text -> xpath("//div[contains(@data-id,'ALM and Test Management')]//p[text()='$text']")}
	private def gitRow = {String text -> xpath("//div[contains(@data-id,'Repository')]//p[text()='$text']")}
	private def newALMConfigurationButton = {String url -> xpath("//div[contains(@data-id,'ALM and Test Management.')]//p[text()='$url']/ancestor::div[@data-field='url']/following-sibling::div//button[@aria-label='New configuration']")}
	private def newRepoConfigurationButton = {String url -> xpath("//div[contains(@data-id,'Repository.')]//p[text()='$url']/ancestor::div[@data-field='url']/following-sibling::div//button[@aria-label='New configuration']")}
	private def editButton = {String name -> xpath("//p[text()='$name']/ancestor::div[@role='gridcell']/following-sibling::div[@data-field='action']//button[@aria-label='Configure']")}
	private def archiveButton = {String name -> xpath("//p[text()='$name']/ancestor::div[@role='gridcell']/following-sibling::div[@data-field='action']//button[@aria-label='Archive']")}
	private def unarchiveButton = {String name -> xpath("//p[text()='$name']/ancestor::div[@role='gridcell']/following-sibling::div[@data-field='action']//button[@aria-label='Unarchive']")}
	private def statusRowData = {String name -> xpath("//div[@role='gridcell'][@data-field='__tree_data_group__'][.//p[text()='$name']]/following-sibling::div[@data-field='status']")}
	private def descriptionRowData = {String name -> xpath("//div[@role='gridcell'][@data-field='__tree_data_group__'][.//p[text()='$name']]/following-sibling::div[@data-field='description']")}

	public ProjectIntegrationPage clickNewConfigurationRepoButton(String integrationUrl) {
		click(newRepoConfigurationButton(integrationUrl))
		return this
	}

	public ProjectIntegrationPage clickNewConfigurationALMButton(String integrationUrl) {
		click(newALMConfigurationButton(integrationUrl))
		return this
	}

	public ProjectIntegrationPage clickArchiveButton(String configurationName) {
		click(archiveButton(configurationName))
		return this
	}

	public ProjectIntegrationPage clickUnarchiveButton(String configurationName) {
		click(unarchiveButton(configurationName))
		return this
	}

	public ProjectIntegrationPage clickEditButton(String configurationName) {
		click(editButton(configurationName))
		return this
	}

	public ProjectIntegrationPage verifyNewConfigurationRepoButtonClickable(String integrationUrl) {
		WebUI.verifyElementClickable(newRepoConfigurationButton(integrationUrl))
		return this
	}
	
	public ProjectIntegrationPage verifyNewConfigurationALMButtonClickable(String integrationUrl) {
		WebUI.verifyElementClickable(newALMConfigurationButton(integrationUrl))
		return this
	}

	public ProjectIntegrationPage verifyEditButtonClickable(String configurationName) {
		WebUI.verifyElementClickable(editButton(configurationName))
		return this
	}

	public ProjectIntegrationPage verifyArchiveButtonClickable(String configurationName) {
		WebUI.verifyElementClickable(archiveButton(configurationName))
		return this
	}

	public ProjectIntegrationPage verifyADOConfgurationTable() {
		WebUI.verifyElementVisible(almHeader)
		WebUI.verifyElementVisible(adoTable)
		WebUI.verifyElementVisible(urlColumnHeader)
		WebUI.verifyElementVisible(integrationColumnHeader)
		WebUI.verifyElementVisible(descriptionColumnHeader)
		WebUI.verifyElementVisible(statusColumnHeader)
		return this
	}

	public ProjectIntegrationPage verifyStatus(String configurationName, String status) {
		WebUI.verifyElementText(statusRowData(configurationName), status)
		return this
	}

	public ProjectIntegrationPage verifyDescription(String configurationName, String description) {
		WebUI.verifyElementText(descriptionRowData(configurationName), description)
		return this
	}
}
