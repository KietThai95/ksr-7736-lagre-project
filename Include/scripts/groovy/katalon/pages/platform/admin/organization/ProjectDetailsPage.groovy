package katalon.pages.platform.admin.organization

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BasePage

public class ProjectDetailsPage extends BasePage<ProjectDetailsPage> {

	private def addMemberButton = id("admin-project-detail-add-member-id")
	private def projectNameText = css("[id='admin.organizationManagement.projectName.editTextField'] p")
	private def memberButton = xpath("//*[@id='admin.organizationManagement.projectName.editTextField']/following-sibling::button[contains(text(),'members')]")
	private def adminButton = xpath("//div[text()='Admin']/following-sibling::div//button")
	private def descriptionText = xpath("//div[text()='Description']/following-sibling::div")
	private def searchInputField = id("admin-project-detail-search-id")
	private def columnHeaderText = { name -> xpath("//div[@role='columnheader']//div[text()='$name']")}
	private def projectNameButton = css("[id='admin.organizationManagement.projectName.editTextField'] button")
	private def projectNameInputField = css("input[placeholder='Enter Project Name']")
	private def saveEditProjectNameButton = id("admin.organizationManagement.info.name.editTextField.save.button")
	private def cancelEditProjectNameButton = id("admin.organizationManagement.info.name.editTextField.cancel.button")


	public ProjectDetailsPage searchUser(String email) {
		clearTextAndSendKeysByActions(searchInputField, email)
		return this
	}

	public ProjectDetailsPage clickSaveEditName() {
		click(saveEditProjectNameButton)
		return this
	}

	public ProjectDetailsPage clickCancelEditName() {
		click(cancelEditProjectNameButton)
		return this
	}

	public ProjectDetailsPage clickProjectName() {
		click(projectNameButton)
		return this
	}

	public ProjectDetailsPage clickAddMember() {
		click(addMemberButton)
		return this
	}

	public ProjectDetailsPage clickRemoveUser() {
		TestObject userRow = css("div[data-field='user'][role='gridcell']")
		WebUI.verifyElementVisible(userRow)
		WebUI.mouseOver(userRow)
		click(css("div[data-field='actions'][role='gridcell'] button[aria-label='Remove Member From Project']"))
		return this
	}

	public ProjectDetailsPage clickEditRole() {
		TestObject userRow = css("div[data-field='user'][role='gridcell']")
		WebUI.verifyElementVisible(userRow)
		WebUI.mouseOver(userRow)
		click(css("div[data-field='actions'][role='gridcell'] button[aria-label='Edit Role']"))
		return this
	}

	public String getUserNameAfterSearch() {
		return WebUI.getText(css("div[data-field='user'][role='gridcell'] p"))
	}

	public ProjectDetailsPage inputProjectName(String projectName) {
		clearTextAndSendKeysByActions(projectNameInputField, projectName)
		return this
	}

	public ProjectDetailsPage verifyProjectId(String projectId){
		WebUI.verifyElementVisible(text("PJ-$projectId"))
		return this
	}

	public ProjectDetailsPage verifyProjectName(String projectName){
		WebUI.verifyElementText(projectNameText, projectName)
		return this
	}

	public ProjectDetailsPage verifyMemberButtonClickable() {
		WebUI.verifyElementClickable(memberButton)
		return this
	}

	public ProjectDetailsPage verifyAddMemberButtonClickable() {
		WebUI.verifyElementClickable(addMemberButton)
		return this
	}

	public ProjectDetailsPage verifyAdminButtonClickable() {
		WebUI.verifyElementClickable(adminButton)
		return this
	}

	public ProjectDetailsPage verifyDescription(String description) {
		WebUI.verifyElementText(descriptionText, description)
		return this
	}

	public ProjectDetailsPage verifyUserTablePresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div[role='grid']"), 30)
		WebUI.verifyElementVisible(xpath("//div[@role='columnheader']//p[contains(text(),'USERS')]"))
		WebUI.verifyElementVisible(columnHeaderText("START DATE"))
		WebUI.verifyElementVisible(columnHeaderText("ROLE"))
		WebUI.verifyElementVisible(columnHeaderText("STATUS"))
		return this
	}

	public ProjectDetailsPage verifySearchMemberPresent() {
		WebUI.verifyElementVisible(searchInputField)
		return this
	}

	public ProjectDetailsPage verifyThereIsNoDataToDisplay() {
		WebUI.verifyElementText(css("div.MuiDataGrid-overlay"), "There is no data to display")
		return
	}

	public ProjectDetailsPage verifyMemberExistInListWithRole(int numberOfMember, String expectedRoles = '') {
		WebUI.verifyElementVisible(xpath("//div[@data-field='user'][@role='columnheader']//p[text()='USERS (${numberOfMember.toString()})']"))
		if(expectedRoles.length() > 0) {
			String actualRole = WebUI.getText(css("div[role='gridcell'][data-field='role'] p"))
			List<String> roleItem = expectedRoles.split(',')
			roleItem.each { e ->  verifyTrue(actualRole.contains(e)) }
		}

		return this
	}
}
