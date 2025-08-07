package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message
import katalon.fw.lib.BasePage



public class CreateOrganizationPopup extends BasePage<CreateOrganizationPopup>{
	
	private def nameTextBox = css("input[placeholder='Add name']")
	private def createButton = id("organizationManagement.dialog.actions.create.button")
	private def cancelButton = id("organizationManagement.dialog.actions.cancel.button")
	private def clearAllEmailsButton = css("button[aria-label='Clear']")
	private def closeDropdownButton = css("button[aria-label='Close']")
	private def emailCheckbox = { email -> xpath("//ul[@role='listbox']//p[text()='$email']/parent::div/following-sibling::span/input[@type='checkbox']")}
	
	/* -- ACTION -- */
	
	public CreateOrganizationPopup inputOrgName(String orgName) {
		clearTextAndSendKeysByActions(nameTextBox, orgName)
		return this
	}
	
	public CreateOrganizationPopup clickCancelButton() {
		click(cancelButton)
		return this
	}
	
	public CreateOrganizationPopup clickCreateButton() {
		click(createButton)
		return this
	}
	
	public CreateOrganizationPopup selectOrg(String orgId) {
		click(xpath("//ul[@role='tree'][@type='Organization']//p[contains(text(),'OG-$orgId')]"))
		return this
	}
	
	/* -- VERIFY -- */
	
	public CreateOrganizationPopup verifyTitle() {
		waitForDialogPresent()
		WebUI.verifyElementText(css("div[role='dialog']>div"), "Create Organization")
		return this
	}
	
	public CreateOrganizationPopup verifyNameTextBoxPresent() {
		waitForDialogPresent()
		WebUI.verifyElementVisible(nameTextBox)
		return this
	}
	
	public CreateOrganizationPopup verifyParentOrganizationPresent(String accountName) {
		waitForDialogPresent()
		WebUI.verifyElementVisible(xpath("//div[contains(@class,'MuiBox-root')]/p[.='Parent Organization']/following-sibling::ul"))
		WebUI.verifyElementText(css("ul[role='tree'] li div div.MuiTreeItem-label"), accountName)
		return this
	}
	
	public CreateOrganizationPopup verifyCancelButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(cancelButton, 60)
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public CreateOrganizationPopup verifyCreateButtonPresent() {
		verifyElementVisible(createButton, 10)
		return this
	}
	
	public CreateOrganizationPopup verifyCreateButtonClickable() {
		waitUntilElementClickableWithWebDriverWait(createButton, 60)
		WebUI.verifyElementClickable(createButton)
		return this
	}
	
	public CreateOrganizationPopup verifyCreateButtonDisabled() {
		WebUI.verifyElementNotClickable(createButton)
		return this
	}
	
	public CreateOrganizationPopup verifyInvalidOrgNameField() {
		WebUI.verifyElementText(xpath("//input[@placeholder='Add name']/parent::div/following-sibling::p"), Message.EMPTY_ORG_NAME)
		return this
	}
	
	private void waitForDialogPresent() {
		waitUntilElementVisibleWithWebDriverWait(css("div[role='dialog']"), 60)
	}
}
