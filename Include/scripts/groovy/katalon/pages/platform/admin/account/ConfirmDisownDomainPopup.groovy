package katalon.pages.platform.admin.account

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class ConfirmDisownDomainPopup extends BasePage<ConfirmDisownDomainPopup>{
	private def title = id("systemGeneral.businessDomain.dialog.disown.title")
	private def description = id("systemGeneral.businessDomain.dialog.disown.textContent")
	private def cancelButton = id("systemGeneral.businessDomain.dialog.disown.action.cancel")
	private def saveButton = id("systemGeneral.businessDomain.dialog.disown.action.disown")
	
	public ConfirmDisownDomainPopup clickDisown() {
		click(saveButton)
		return this
	}
	
	public ConfirmDisownDomainPopup clickCancel() {
		click(cancelButton)
		return this
	}
	
	public ConfirmDisownDomainPopup verifyTitle() {
		WebUI.verifyElementText(title, "Confirm Disown Domain", FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
	
	public ConfirmDisownDomainPopup verifyDescription() {
		WebUI.verifyElementText(description, "Are you sure you want to disown this domain? This action will remove the domain from your account and it will no longer be associated with your organization.", FailureHandling.CONTINUE_ON_FAILURE)
		return this
	}
}
