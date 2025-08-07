package katalon.pages.platform.admin.organization


import org.openqa.selenium.WebElement

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class UserManagementPage extends BasePage<UserManagementPage>{
	
	private def exportBtn = id("userManagement.positiveButton.exportCsv")
	private def addUserBtn = id("userManagement.positiveButton.addUser")
	private def searchUserField = id("admin-user-management-search")
	private def resetFilterBtn = id("userManagement.positiveButton.resetFilter")
	private def organizationCombobox = id("user-management-panel-search-filter-organization")
	private def projectCombobox = id("user-management-panel-search-filter-project")
	private def statusCombobox = id("user-management-panel-search-filter-status")
	private def licenseCombobox = id("user-management-panel-search-filter-license")
	private def searchProjectField = css("input[placeholder='Search project']")
	private def searchOrgField = css("input[placeholder='Search organization']")
	private def clearButton = btn("Clear")
	private def selectAllButton = btn("Select all")
	private def statusFilter = {String status ->xpath("//li[@role='option']//span[text()='$status']") }
	private def licenseCell = {String email -> css("div[data-id*='$email'] div[data-field='license'] p")}
	private def orgCell = {String email -> css("div[data-id*='$email'] div[data-field='organization'] p")}
	private def projectCell = {String email -> css("div[data-id*='$email'] div[data-field='project'] p")}
	private def statusCell = {String email -> css("div[data-id*='$email'] div[data-field='status'] span")}
	protected def columnHeaderText = { name -> xpath("//div[@role='columnheader']//div[text()='$name']")}
	
	public UserManagementPage clickStatusFilter() {
		click(statusCombobox)
		return this
	}
	
	public UserManagementPage clickOrganizationFilter() {
		click(organizationCombobox)
		return this
	}
	
	public UserManagementPage clickProjectFilter() {
		click(projectCombobox)
		return this
	}
	
	public UserManagementPage selectProjectOptionInFilter(String projectId) {
		if( projectId.equals("-1")) {
			checkElement(css("li[role='option'][data-value='-1']"))
		}else {
			checkElement(css("li[role='option'][data-value='${projectId}']"))
		}
		return this
	}
	
	public UserManagementPage unselectProjectOptionInFilter(String projectId) {
		if( projectId.equals("-1")) {
			uncheckElement(css("li[role='option'][data-value='-1']"))
		}else {
			uncheckElement(css("li[role='option'][data-value='${projectId}']"))
		}
		return this
	}
	
	public UserManagementPage selectStatusOptionInFilter(String status) {
		checkElement(xpath("//li[@role='option']//span[text()='$status']"))
		return this
	}
	
	public UserManagementPage unselectStatusOptionInFilter(String status) {
		uncheckElement(xpath("//li[@role='option']//span[text()='$status']"))
		return this
	}
	
	public UserManagementPage searchUser(String email) {
		clearTextAndSendKeysByActions(searchUserField, email)
		return this
	}
	
	public UserManagementPage selectUser(String email) {
		click(xpath("//div[contains(@data-id,'$email')]"))
		return this
	}
	
	public UserManagementPage selectUser(int index) {
		List<WebElement> eleList = WebUI.findWebElements(css("div[role='rowgroup']>div[data-id]"), 5) 
		if(eleList.size() > 0) {
			eleList.get(index).click()
		}
		return this
	}
	
	public UserManagementPage clickAddUser() {
		click(addUserBtn)
		return this
	}
	
	public UserManagementPage verifyStatusValuesInFilter(){
		WebUI.verifyElementVisible(statusFilter('ACTIVE'))
		WebUI.verifyElementVisible(statusFilter('PENDING'))
		WebUI.verifyElementVisible(statusFilter('INACTIVE'))
		return this
	}
	
	
	public UserManagementPage verifySearchUserFieldPresent() {
		verifyElementVisible(searchUserField, 30)
		return this
	}
	
	public UserManagementPage verifySearchOrgFieldPresent() {
		verifyElementVisible(searchOrgField, 30)
		return this
	}
	
	public UserManagementPage verifySearchProjectFieldPresent() {
		verifyElementVisible(searchProjectField, 30)
		return this
	}
	
	public UserManagementPage verifyOrganizationFilterPresent() {
		verifyElementVisible(organizationCombobox, 30)
		return this
	}
	
	public UserManagementPage verifyLicenseFilterPresent() {
		verifyElementVisible(licenseCombobox, 30)
		return this
	}
	
	public UserManagementPage verifyProjectFilterPresent() {
		verifyElementVisible(projectCombobox, 30)
		return this
	}
	
	public UserManagementPage verifyStatusFilterPresent() {
		verifyElementVisible(statusCombobox, 30)
		return this
	}
	
	public UserManagementPage verifyResetFilterButtonDisabled() {
		waitUntilElementVisibleWithWebDriverWait(resetFilterBtn, 30)
		WebUI.verifyElementNotClickable(resetFilterBtn)
		return this
	}
	
	public UserManagementPage verifyExportButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(exportBtn, 30)
		WebUI.verifyElementClickable(exportBtn)
		return this
	}
	
	public UserManagementPage verifyAddUserClickable() {
		waitUntilElementClickableWithWebDriverWait(addUserBtn, 30)
		WebUI.verifyElementClickable(addUserBtn)
		return this
	}
	
	public UserManagementPage verifyClearButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(clearButton, 30)
		WebUI.verifyElementClickable(clearButton)
		return this
	}
	
	public UserManagementPage verifySelectAllButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(selectAllButton, 30)
		WebUI.verifyElementClickable(selectAllButton)
		return this
	}
	
	public UserManagementPage verifyUserTablePresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div[role='grid']"), 30)
		WebUI.verifyElementVisible(xpath("//div[@role='columnheader']//p[contains(text(),'USER')]"))
		WebUI.verifyElementVisible(columnHeaderText("STATUS"))
		WebUI.verifyElementVisible(columnHeaderText("PROJECT"))
		WebUI.verifyElementVisible(columnHeaderText("ORGANIZATION"))
		WebUI.verifyElementVisible(columnHeaderText("LICENSE"))
		return this
	}
	
	public UserManagementPage verifyNoDataToDisplay() {
		verifyElementVisible(xpath("//div[@role='columnheader']//p[contains(text(),'USER')]"), 10)
		WebUI.verifyElementVisible(text("There is no data to display"))
		return this
	}
	
	public UserManagementPage verifyUserLicense(String email, String license) {
		WebUI.verifyElementText(licenseCell(email), license)
		return this
	}
	
	public UserManagementPage verifyUserOrganization(String email, String org) {
		WebUI.verifyElementText(orgCell(email), org)
		return this
	}
	
	public UserManagementPage verifyUserProjects(String email, String projects) {
		WebUI.verifyElementText(projectCell(email), projects)
		return this
	}
	
	public UserManagementPage verifyUserStatus(String email, String status) {
		WebUI.verifyElementText(statusCell(email), status.toUpperCase())
		return this
	}
	
}
