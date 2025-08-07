package katalon.pages.platform.common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class HeaderBar extends BasePage<HeaderBar> {
	private def userAvatar = css("div#toolbar div.MuiAvatar-root")
	private def itemLink = {String text -> xpath("//a[@role='menuitem'][./*[text()='$text']]") }
	private def logoutText = xpath("//li[@role='menuitem'][./div[text()='Logout']]")
	private def projectSelector = xpath("//button[contains(@class,'MuiButtonBase-root')]//*[local-name()='svg' and @data-icon='angle-down']")
	private def searchProjectDropdown = xpath("//div[contains(@class,'KuiAutocomplete-container')]")
	private def searchProjectInput = xpath("//input[@placeholder='Search project']")
	private def assignedProjectName = xpath("//ul[contains(@class,'MuiAutocomplete-groupUl')]//a[contains(@class,'MuiButtonBase-root')]")
	private def notFoundProject = xpath("//input[contains(@class,'MuiInputBase-input') and (@aria-expanded='false')]")
	private def projectDashboardBreadcrumbs = xpath("//li[contains(@class,'MuiBreadcrumbs')]")
	private def backToProjectBtn = xpath("//a[contains(@class,'MuiButtonBase-root')][text()='Back to Project']")
	private def adminIcon = css("a[aria-label='Admin']")
	String homeBreadcrumbs = "Home"

	public HeaderBar clickUserAvatar() {
		WebUI.click(userAvatar)
		return this
	}

	public HeaderBar clickAdminIcon() {
		WebUI.delay(1)
		WebUI.click(adminIcon)
		return this
	}

	public HeaderBar clickUserProfileLink() {
		WebUI.click(itemLink("User Profile"))
		return this
	}

	public HeaderBar clickUserSettingsLink() {
		WebUI.click(itemLink("User Settings"))
		return this
	}

	public HeaderBar clickSubmitSupportTicketsLink() {
		WebUI.click(itemLink("Submit Support Tickets"))
		return this
	}

	public HeaderBar clickLogout() {
		WebUI.click(logoutText)
		return this
	}

	public HeaderBar verifyProjectSelectorIsVisible() {
		WebUI.verifyElementVisible(projectSelector)
		return this
	}

	public HeaderBar clickOnProjectSelector() {
		click(projectSelector)
		return this
	}

	public HeaderBar verifySearchProjectInputIsVisible() {
		WebUI.verifyElementVisible(searchProjectDropdown)
		return this
	}

	public HeaderBar enterProjectName(String projectName) {
		click(searchProjectInput)
		clearTextAndSendKeys(searchProjectInput, projectName)
		return this
	}

	public HeaderBar clickOnAssignedProjectName() {
		click(assignedProjectName)
		return this
	}

	public HeaderBar verifyAssignedProjectDashboardIsVisible() {
		WebUI.verifyElementText(projectDashboardBreadcrumbs, homeBreadcrumbs)
		return this
	}

	public HeaderBar verifyProjectIsNotFound() {
		WebUI.verifyElementVisible(searchProjectDropdown)
		WebUI.verifyElementVisible(notFoundProject)
		return this
	}

	public HeaderBar verifyBackToProjectButtonIsDisplayed() {
		WebUI.verifyElementVisible(backToProjectBtn)
		return this
	}

	public HeaderBar verifyBackToProjectButtonIsNotDisplayed() {
		WebUI.verifyElementNotPresent(backToProjectBtn, currentWindowIndex)
		return this
	}
	public HeaderBar clickOnBackToProject() {
		click(backToProjectBtn)
		return this
	}
}
