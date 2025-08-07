package katalon.pages.platform.admin.project

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class ProjectGeneralPage extends BasePage<ProjectGeneralPage> {
	private def projectNameInputField = id("projectGeneral.projectName")
	private def descriptionTextarea = id("projectGeneral.description")
	private def projectAdminDropdown = id("project.general.assign.project_admin.select")
	private def orgInfoText = xpath("//*[text()='Belong to organization']/following-sibling::div[1]")
	private def projectInfoText = xpath("//*[text()='Project ID']/following-sibling::div")
	
	public ProjectGeneralPage verifyTitle() {
		WebUI.verifyElementVisible(text("Project General"))
		return this
	}
	
	public ProjectGeneralPage verifyProjectInfo(String orgId, String orgName, String projectId) {
		WebUI.verifyElementText(orgInfoText, "OG-$orgId $orgName")
		WebUI.verifyElementText(projectInfoText, "PJ-$projectId")
		return this
	}
	
	public ProjectGeneralPage verifyProjectNameVisible() {
		WebUI.verifyElementVisible(projectNameInputField)
		return this
	}
	
	public ProjectGeneralPage verifyDescriptionVisible() {
		WebUI.verifyElementVisible(descriptionTextarea)
		return this
	}
	
	public ProjectGeneralPage verifyProjectAdminDropdownVisible() {
		WebUI.verifyElementVisible(projectAdminDropdown)
		return this
	}
}
