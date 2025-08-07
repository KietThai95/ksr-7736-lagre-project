package katalon.pages.platform.admin.organization

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class AddUserPopup extends BasePage<AddUserPopup>{

	private def title = xpath("//div[@role='dialog']//*[text()='Add Users']")
	private def addButton = id("userManagement.dialog.actions.add.button")
	private def cancelButton = id("userManagement.dialog.actions.cancel.button")
	private def emailTextarea = xpath("//div[@role='dialog']//*[text()='Email']/following-sibling::div//textarea")
	private def orgDropdown = xpath("//div[@role='dialog']//*[contains(text(),'Organization')]/following-sibling::div//div[@role='combobox']")
	private def projectDropdown = xpath("//div[@role='dialog']//*[contains(text(),'Project')]/following-sibling::div//div[@role='combobox']")
	private def testopsLicenseDropdown = xpath("//div[@role='dialog']//*[contains(text(),'TestOps license')]/parent::div/div//div[@role='combobox']")
	private def testopsGuestLicenseDropdown = xpath("//div[@role='dialog']//*[contains(text(),'TestOps - Guest')]/parent::div/div//div[@role='combobox']")
	private def kseLicenseDropdown = xpath("//div[@role='dialog']//*[contains(text(),'KSE license')]/parent::div/div//div[@role='combobox']")
	private def orgSelectionItem = {String text -> xpath("//li[@role='treeitem'][contains(@id,'$text')]")}
	private def searchProjectInput = id("admin-user-management-search-project")
	private def projectSelectionItem = {String projectId -> xpath("//p[contains(text(),'PJ-$projectId')]/preceding-sibling::label//input[@type='checkbox']")}
	private def orgItem = {String name -> xpath("//ul[@role='listbox']//*[contains(text(),'$name')]") }


	public AddUserPopup clickCancel() {
		click(cancelButton)
		return this
	}

	public AddUserPopup clickAdd() {
		click(addButton)
		waitUntilElementInvisibleWithWebDriverWait(title, 10)
		return this
	}

	public AddUserPopup selectKSELicense(String nodeName) {
		click(kseLicenseDropdown)
		click(orgItem(nodeName))
		return this
	}

	public AddUserPopup selectTestOpsLicense(String nodeName) {
		click(testopsLicenseDropdown)
		click(orgItem(nodeName))
		return this
	}

	public AddUserPopup searchProject(String projectId) {
		WebUI.verifyElementVisible(searchProjectInput)
		clearTextAndSendKeys(searchProjectInput, projectId)
		return this
	}

	public AddUserPopup searchAndSelectProject(String projectId) {
		WebUI.verifyElementVisible(searchProjectInput)
		WebUI.sendKeys(searchProjectInput, projectId)
		selectProjectItem(projectId)
		WebUI.click(css("button[data-testid='clear-input']"))
		WebUI.delay(1)
		return this
	}

	public AddUserPopup inputEmails(String emails) {
		WebUI.verifyElementVisible(emailTextarea)
		clearTextAndSendKeysByActions(emailTextarea, emails + " ")
		return this
	}

	public AddUserPopup inputEmails(List<String> emails) {
		inputEmails(emails.join(' '))
		return this
	}

	public AddUserPopup clickOrgDropdown() {
		click(orgDropdown)
		return this
	}

	public AddUserPopup clickProjectDropdown() {
		click(projectDropdown)
		return this
	}

	public AddUserPopup selectOrgItem(String orgId) {
		click(orgSelectionItem(orgId))
		return this
	}

	public AddUserPopup selectProjectItem(String projectId) {
		WebUI.waitForElementVisible(projectSelectionItem(projectId), 10)
		checkElement(projectSelectionItem(projectId))
		return this
	}

	public AddUserPopup unselectProjectItem(String projectId) {
		WebUI.waitForElementVisible(projectSelectionItem(projectId), 10)
		uncheckElement(projectSelectionItem(projectId))
		return this
	}

	public AddUserPopup verifyTitle() {
		WebUI.verifyElementVisible(title)
		return this
	}

	public AddUserPopup verifyEmailFieldPresent() {
		WebUI.verifyElementVisible(emailTextarea)
		WebUI.verifyElementAttributeValue(emailTextarea, "placeholder", "Enter multiple email addresses, separated by space", 5, FailureHandling.STOP_ON_FAILURE)
		return this
	}

	public AddUserPopup verifyOrganizationDropdownPresent() {
		WebUI.verifyElementVisible(orgDropdown)
		return this
	}

	public AddUserPopup verifyProjectDropdownPresent() {
		WebUI.verifyElementVisible(projectDropdown)
		return this
	}

	public AddUserPopup verifyTestOpsLicenseDropdownPresent() {
		WebUI.verifyElementVisible(testopsLicenseDropdown)
		return this
	}
	
	public AddUserPopup verifyTestOpsGuestLicenseDropdownPresent() {
		WebUI.verifyElementVisible(testopsGuestLicenseDropdown)
		return this
	}

	public AddUserPopup verifyKSELicenseDropdownPresent() {
		WebUI.verifyElementVisible(kseLicenseDropdown)
		return this
	}

	public AddUserPopup verifyAddButtonPresent() {
		WebUI.verifyElementVisible(addButton)
		return this
	}

	public AddUserPopup verifyAddButtonClickable() {
		WebUI.verifyElementClickable(addButton)
		return this
	}

	public AddUserPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public AddUserPopup verifyInvalidEmailError(String errorMessage) {
		WebUI.verifyElementText(xpath("//p[contains(text(),'invalid email')]"), errorMessage)
		return this
	}
}
