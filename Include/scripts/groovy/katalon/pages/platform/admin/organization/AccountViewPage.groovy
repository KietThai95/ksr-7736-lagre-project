package katalon.pages.platform.admin.organization

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

public class AccountViewPage extends OrganizationManagementPage{
	private def orgIdText = { String id -> xpath("//p[text()='OG-$id']")}
	protected def expandOrgIcon = { String id -> css("button[aria-label*='$id']")}

	// == ACTION ==

	public AccountViewPage hoverToOrgNameById(String orgId) {
		def element = orgNameText(orgId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.mouseOver(element)
		return this
	}

	public AccountViewPage clickEditOrgNameIcon(String orgId) {
		click(editOrgNameIcon(orgId))
		return this
	}

	public AccountViewPage inputToOrgNameTextBox(String orgId, String newName) {
		clearTextAndSendKeysByActions(orgNameEditTextBox(orgId), newName)
		return this
	}

	public AccountViewPage clickOrgIdText(String orgId) {
		click(orgIdText(orgId))
		return this
	}
	
	public AccountViewPage clickExpandOrgById(String orgId) {
		click(expandOrgIcon(orgId))
		return this
	}

	// == VERIFY ==

	public AccountViewPage verifyOrgName(String orgId, String orgName) {
		def element = orgNameText(orgId)
		waitUntilElementVisibleWithWebDriverWait(element, 60)
		WebUI.verifyElementText(element, orgName)
		return this
	}

}
