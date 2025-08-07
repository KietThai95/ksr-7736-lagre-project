package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message
import katalon.fw.lib.BasePage



public class OrganizationManagementPage extends BasePage<OrganizationManagementPage>{

	protected def createButton = xpath("//button[text()='Create']")
	protected def organizationItem = css("li[id='organization.create.org']")
	protected def projectItem = css("li[id='organization.create.project']")
	protected def accountNameText = { name -> xpath("//div[@id='admin.organizationManagement.info.id.label']/following-sibling::div/p[text()='$name']")}
	protected def saveButton = id("admin.organizationManagement.info.name.editTextField.save.button")
	protected def cancelButton = id("admin.organizationManagement.info.name.editTextField.cancel.button")

	protected def commonOrgXpath =  { String id -> "//p[text()='OG-$id']/following-sibling::div" }
	protected def orgNameText = { String id -> xpath(commonOrgXpath(id) + "//div[@aria-label]//p") }
	protected def editOrgNameIcon = { String id -> xpath(commonOrgXpath(id) + "//button[@aria-label='Edit Name']")}
	protected def orgNameEditTextBox = { String id -> xpath(commonOrgXpath(id) + "//input")}
	protected def emptyErrorMessage = xpath("//div[@role='tooltip']/div/div")

	protected def commonProjectXpath =  { String id -> "//p[text()='PJ-$id']/following-sibling::div" }
	protected def projectNameText = { String id -> xpath(commonProjectXpath(id) + "//div[@aria-label]//p") }
	protected def editProjectNameIcon = { String id -> xpath(commonProjectXpath(id) + "//button[@aria-label='Edit Name']")}
	protected def projectNameEditTextBox = { String id -> xpath(commonProjectXpath(id) + "//input")}


	protected def commonDescriptionXpath =  { String id -> "//p[text()='PJ-$id']/ancestor::div[@role='gridcell']/following-sibling::div[@data-field='description']" }
	protected def descriptionText = {String id -> xpath(commonDescriptionXpath(id))}
	protected def editDescriptionIcon = {String id -> xpath(commonDescriptionXpath(id) + "//button")}
	protected def descriptionEditTextBox = {String id -> xpath(commonDescriptionXpath(id) + "//input")}
	
	protected def searchField = id("admin-organization-management-search-organization-project")

	/* -- ACTION -- */

	public OrganizationManagementPage inputSearchField(String searchText) {
		WebUI.verifyElementVisible(searchField)
		clearTextAndSendKeysByActions(searchField, searchText)
		return this
	}
	
	public OrganizationManagementPage clickCreateButton() {
		click(createButton)
		return this
	}

	public OrganizationManagementPage selectOrganizationItem() {
		click(organizationItem)
		return this
	}

	public OrganizationManagementPage selectProjectItem() {
		click(projectItem)
		return this
	}

	public OrganizationManagementPage hoverToProjectDescriptionById(String projectId) {
		def element = descriptionText(projectId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.mouseOver(element)
		return this
	}

	public OrganizationManagementPage clickEditDescriptionIcon(String projectId) {
		click(editDescriptionIcon(projectId))
		return this
	}

	public OrganizationManagementPage inputProjectDescription(String projectId, String description) {
		clearTextAndSendKeysByActions(descriptionEditTextBox(projectId), description)
		return this
	}

	public OrganizationManagementPage clickSave() {
		click(saveButton)
		return this
	}

	public OrganizationManagementPage clickCancel() {
		click(cancelButton)
		return this
	}

	public OrganizationManagementPage hoverToProjectNameById(String projectId) {
		def element = projectNameText(projectId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.mouseOver(element)
		return this
	}

	public OrganizationManagementPage clickEditProjectNameIcon(String projectId) {
		click(editProjectNameIcon(projectId))
		return this
	}

	public OrganizationManagementPage inputProjectNameTextBox(String projectId, String newName) {
		clearTextAndSendKeysByActions(projectNameEditTextBox(projectId), newName)
		return this
	}

	public String getProjectIdByProjectName(String projectName) {
		String projectIdText = WebUI.getText(xpath("//div[@aria-label]//p[text()='$projectName']/ancestor::div/p[contains(text(),'PJ')]"))
		return projectIdText.substring(3)
	}
	
	public OrganizationManagementPage clickProjectNameText(String projectId) {
		click(projectNameText(projectId))
		return this
	}


	/* -- VERIFY -- */

	public OrganizationManagementPage verifyAccountId(String accountId) {
		waitUntilElementVisibleWithWebDriverWait(text("AC-$accountId"), 60)
		WebUI.verifyElementVisible(text("AC-$accountId"))
		return this
	}

	public OrganizationManagementPage verifyAccountName(String accountName) {
		waitUntilElementVisibleWithWebDriverWait(accountNameText(accountName), 60)
		WebUI.verifyElementVisible(accountNameText(accountName))
		return this
	}

	public OrganizationManagementPage verifyCreateButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(createButton, 60)
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public OrganizationManagementPage verifyOrgProjectStructureListPresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div.MuiDataGrid-main"), 60)
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='__tree_data_group__']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='description']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='admin']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='members']"))
		return this
	}

	public OrganizationManagementPage verifyProjectDescription(String projectId, String description) {
		def element = descriptionText(projectId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.verifyElementText(element, description)
		return this
	}

	public OrganizationManagementPage verifyProjectName(String projectId, String projectName) {
		def element = projectNameText(projectId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.verifyElementText(element, projectName)
		return this
	}

	public OrganizationManagementPage verifyProjectName(String projectName) {
		def element = xpath("//p[contains(text(),'PJ-')]/following-sibling::div//div[@aria-label]//p[text()='$projectName']")
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.verifyElementVisible(element)
		return this
	}

	public OrganizationManagementPage verifyErrorEmptyField() {
		waitUntilElementVisibleWithWebDriverWait(emptyErrorMessage, 5)
		WebUI.verifyElementText(emptyErrorMessage, Message.EMPTY_FIELD_GUIDE)
		return this
	}
}
