package katalon.pages.platform.admin.project

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.pages.platform.admin.organization.UserManagementPage




public class ProjectMemberPage extends UserManagementPage{
	private def removeButton = {email -> css("div[data-id*='$email'] button[aria-label='Remove Member From Project']")}
	private def editRoleButton = {email -> css("div[data-id*='$email'] button[aria-label='Edit Role']")}
	private def addMemberButton = id("projectMember.positiveButton.addUser")
	private def roleCombobox = id("user-management-panel-search-filter-role")
	private def resetFilterButton = id("projectMember.positiveButton.resetFilter")

	public ProjectMemberPage clickAddMemberBtn() {
		click(addMemberButton)
		return this
	}
	
	public ProjectMemberPage hoverUser(String email) {
		def element = css("div[data-id*='$email']")
		waitUntilElementVisibleWithWebDriverWait(element, 10)
		WebUI.mouseOver(element)
		return this
	}

	public ProjectMemberPage clickRemoveUser(String email) {
		hoverUser(email)
		click(removeButton(email))
		return this
	}

	public ProjectMemberPage clickEditRole(String email) {
		hoverUser(email)
		click(editRoleButton(email))
		return this
	}
	
	public String getUserNameByEmail(String email) {
		return WebUI.getText(css("div[data-id*='$email'] div[data-field='user'] p"))
	}

	public ProjectMemberPage verifyThereIsNoData() {
		WebUI.verifyElementVisible(css("div[data-field='user']"))
		WebUI.verifyElementVisible(text("There is no data to display"))
		return this
	}
	
	public ProjectMemberPage verifyRoleFilterPresent() {
		verifyElementVisible(roleCombobox, 30)
		return this
	}
	
	public ProjectMemberPage verifyResetFilterButtonDisabled() {
		WebUI.verifyElementNotClickable(resetFilterButton)
		return this
	}
	
	public ProjectMemberPage verifyAddMemberButtonClickable() {
		WebUI.verifyElementClickable(addMemberButton)
		return this
	}
	
	public ProjectMemberPage verifyUserTablePresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div[role='grid']"), 30)
		WebUI.verifyElementVisible(xpath("//div[@role='columnheader']//p[contains(text(),'USER')]"))
		WebUI.verifyElementVisible(columnHeaderText("STATUS"))
		WebUI.verifyElementVisible(columnHeaderText("START DATE"))
		WebUI.verifyElementVisible(columnHeaderText("ROLE"))
		WebUI.verifyElementVisible(columnHeaderText("ORGANIZATION"))
		WebUI.verifyElementVisible(columnHeaderText("LICENSE"))
		return this
	}
	
	public ProjectMemberPage verifyMemberExistWithRole(String email, String role) {
		WebUI.verifyElementVisible(xpath("//div[contains(@data-id,'$email')]/div[@data-field='role']/p[text()='$role']"))
		return this
	}
	
	
}
