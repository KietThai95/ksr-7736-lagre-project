package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class AddToProjectPopup extends BasePage<UserDetailPage> {
	private def title = id("userManagement.dialog.addToProject.title")
	private def cancelButton = id("userManagement.dialog.addToProject.button.cancel")
	private def addButton = id("userManagement.dialog.addToProject.button.save")
	private def projectDropdown = id("userManagement.dialog.addToProject.selectProject")
	private def searchProjectInput = id("userManagement.dialog.addToProject.input.search")


	public AddToProjectPopup clickAddButton() {
		click(addButton)
		return this
	}

	public AddToProjectPopup clickCancelButton() {
		click(cancelButton)
		return this
	}
	
	public AddToProjectPopup searchAndSelectProject(String projectId) {
		click(projectDropdown)
		searchProject(projectId)
		selectProjectId(projectId)
		return this
	}

	public AddToProjectPopup searchProject(String projectId) {
		clearTextAndSendKeysByActions(searchProjectInput, projectId)
		return this
	}
	
	public AddToProjectPopup selectProjectId(String projectId) {
		click(xpath("//li[@role='treeitem']//p[contains(text(),'PJ-$projectId')]"))
		return this
	}

	public AddToProjectPopup verifyTitle() {
		WebUI.verifyElementText(title, "Add To Projects")
		return this
	}

	public AddToProjectPopup verifyCancelButtonPresent() {
		WebUI.verifyElementVisible(cancelButton)
		return this
	}

	public AddToProjectPopup verifyAddButtonPresent() {
		WebUI.verifyElementVisible(addButton)
		return this
	}

	public AddToProjectPopup verifyProjectDropdownPresent() {
		WebUI.verifyElementVisible(projectDropdown)
		return this
	}
}
