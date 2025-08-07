package katalon.pages.platform.admin.organization

import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message
import katalon.fw.lib.BasePage



public class CreateProjectPopup extends BasePage<CreateProjectPopup> {

	private def nameTextBox = css("input[placeholder='Add name']")
	private def createButton = id("organizationManagement.dialog.actions.create.button")
	private def cancelButton = id("organizationManagement.dialog.actions.cancel.button")
	private def clearAllEmailsButton = css("button[aria-label='Clear']")
	private def closeDropdownButton = css("button[aria-label='Close']")
	private def emailCheckbox = { email -> xpath("//ul[@role='listbox']//p[text()='$email']/parent::div/following-sibling::span/input[@type='checkbox']")}
	private def descriptionTextarea = css("textarea[placeholder='Add description']")

	/* -- ACTION -- */

	public CreateProjectPopup inputProjectName(String projectName) {
		clearTextAndSendKeysByActions(nameTextBox, projectName)
		return this
	}

	public CreateProjectPopup inputDescription(String description) {
		clearTextAndSendKeysByActions(descriptionTextarea, description)
		return this
	}

	public CreateProjectPopup clickCancelButton() {
		click(cancelButton)
		return this
	}

	public CreateProjectPopup clickCreateButton() {
		click(createButton)
		return this
	}

	public CreateProjectPopup clickRemoveAllEmails() {
		List<WebElement> removeEmailIcon = WebUI.findWebElements(xpath("//div[contains(@class,'MuiChip-root')]//*[local-name()='svg' and @data-icon='xmark']"), 10, FailureHandling.STOP_ON_FAILURE)
		removeEmailIcon.forEach({ e -> e.click()})
		return this
	}

	public CreateProjectPopup clickAdminField() {
		click(css("button[aria-label='Open']"))
		return this
	}

	public CreateProjectPopup closeAdminField() {
		click(closeDropdownButton)
		return this
	}

	public CreateProjectPopup selectEmail(String email) {
		WebUI.sendKeys(xpath("//div[contains(@class,'MuiBox-root')]/p[.='Admin']/following-sibling::div//input[@role='combobox']"), email.split('@')[0])
		checkElement(emailCheckbox(email))
		return this
	}

	public CreateProjectPopup unSelectEmail(String email) {
		uncheckElement(emailCheckbox(email))
		return this
	}
	
	public CreateProjectPopup selectOrg(String orgId) {
		click(xpath("//div[contains(@class,'MuiDialogContent-root')]//p[contains(text(),'OG-$orgId')]"))
		return this
	}

	/* -- VERIFY -- */

	public CreateProjectPopup verifyTitle() {
		waitForDialogPresent()
		WebUI.verifyElementText(css("div[role='dialog']>div"), "Create Project")
		return this
	}

	public CreateProjectPopup verifyCancelButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(cancelButton, 60)
		WebUI.verifyElementClickable(cancelButton)
		return this
	}

	public CreateProjectPopup verifyCreateButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(createButton, 60)
		WebUI.verifyElementClickable(createButton)
		return this
	}

	public CreateProjectPopup verifyCreateButtonPresent() {
		verifyElementVisible(createButton, 10)
		return this
	}

	public CreateProjectPopup verifyNameTextBoxPresent() {
		waitForDialogPresent()
		WebUI.verifyElementVisible(nameTextBox)
		return this
	}

	public CreateProjectPopup verifyAdminDropdownFieldPresent() {
		waitForDialogPresent()
		WebUI.verifyElementVisible(xpath("//div[contains(@class,'MuiBox-root')]/p[.='Admin']/following-sibling::div//div[@role='button']"))
		WebUI.verifyElementVisible(xpath("//div[contains(@class,'MuiBox-root')]/p[.='Admin']/following-sibling::div//input[@role='combobox']"))
		return this
	}

	public CreateProjectPopup verifyParentOrganizationPresent() {
		waitForDialogPresent()
		WebUI.verifyElementVisible(xpath("//div[contains(@class,'MuiBox-root')]/p[.='Parent Organization']/following-sibling::ul"))
		return this
	}

	public CreateProjectPopup verifyDescriptionTextareaPresent() {
		waitForDialogPresent()
		WebUI.verifyElementVisible(descriptionTextarea)
		return this
	}

	public CreateProjectPopup verifyInvalidProjectNameField() {
		WebUI.verifyElementText(xpath("//input[@placeholder='Add name']/parent::div/following-sibling::p"), Message.EMPTY_PROJECT_NAME)
		return this
	}

	public CreateProjectPopup verifyCreateButtonDisabled() {
		WebUI.verifyElementNotClickable(createButton)
		return this
	}

	public CreateProjectPopup verifyInvalidAdminField() {
		WebUI.verifyElementText(xpath("//input[@role='combobox']/parent::div/following-sibling::p"), Message.EMPTY_ADMIN)
		return this
	}

	private void waitForDialogPresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div[role='dialog']"), 60)
	}
}
