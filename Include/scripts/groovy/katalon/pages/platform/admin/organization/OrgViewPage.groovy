package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.admin.Message


public class OrgViewPage extends OrganizationManagementPage{
	private def orgNameButton = css("div[id='admin.organizationManagement.info.name.editTextField']>button")
	private def orgNameText = css("div[id='admin.organizationManagement.info.name.editTextField']>button>p")
	private def orgNameTextBox = css("div[id='admin.organizationManagement.info.name.editTextField'] input[placeholder]")
	private def clearOrgNameButton = xpath("//*[@id='admin.organizationManagement.info.name.editTextField']//button[@data-testid='clear-input']")
	private def emptyErrorMessage = xpath("//*[@id='admin.organizationManagement.info.name.editTextField']//p[contains(@class,'Mui-error')]")
	
	
	// == ACTION ==

	public OrgViewPage hoverToOrgName() {
		waitUntilElementVisibleWithWebDriverWait(orgNameButton, 60)
		WebUI.mouseOver(orgNameButton)
		return this
	}

	public OrgViewPage clickOrgName() {
		click(orgNameButton)
		return this
	}

	public OrgViewPage inputToOrgNameTextBox(String orgName) {
		clearTextAndSendKeysByActions(orgNameTextBox, orgName)
		return this
	}
	
	public OrgViewPage clearOrgName(){
		click(clearOrgNameButton)
		return this
	}

	// == VERIFY ==

	public OrgViewPage verifyOrgName(String orgName) {
		def element = orgNameText
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.verifyElementText(element, orgName)
		return this
	}
	
	public OrgViewPage verifyErrorEmptyOrgName() {
		waitUntilElementVisibleWithWebDriverWait(emptyErrorMessage, 5)
		WebUI.verifyElementText(emptyErrorMessage, Message.EMPTY_FIELD_GUIDE)
		return this
	}

}
