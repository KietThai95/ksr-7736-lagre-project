package katalon.pages.platform.admin.account

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class VerifyDomainPopup extends BasePage<VerifyDomainPopup> {
	private def title = id("systemGeneral.businessDomain.dialog.verify.title")
	private def closeButton = css("[id='systemGeneral.businessDomain.dialog.verify.title'] button")
	private def cancelButton = id("systemGeneral.businessDomain.dialog.verify.action.cancel")
	private def nextButton = id("systemGeneral.businessDomain.dialog.verify.action.next")
	private def backButton = id("systemGeneral.businessDomain.dialog.verify.action.back")
	private def copyButton = btn("Copy")
	private def domainInputField = id("systemGeneral.businessDomain.dialog.verify.content.enterDomain.input")
	private def txtRecordInputField = xpath("//*[@id='systemGeneral.businessDomain.dialog.verify.content.setupVerification.step1Description']/following-sibling::div//input")
	private def domainNameInputField = id("systemGeneral.businessDomain.dialog.verify.content.enterDomain.input")
	
	public VerifyDomainPopup inputDomainName(String domain) {
		clearTextAndSendKeysByActions(domainNameInputField, domain)
		return this
	}
	
	public VerifyDomainPopup clickNext() {
		click(nextButton)
		return this
	}
	
	public VerifyDomainPopup verifyTitle() {
		WebUI.verifyElementText(title, "Verify Domain")
		return this
	}
	
	public VerifyDomainPopup verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelButton)
		return this
	}
	
	public VerifyDomainPopup verifyBackButtonClickable() {
		WebUI.verifyElementClickable(backButton)
		return this
	}
	
	public VerifyDomainPopup verifyNextButtonClickable() {
		WebUI.verifyElementClickable(nextButton)
		WebUI.verifyElementText(nextButton, "Next")
		return this
	}
	
	public VerifyDomainPopup verifyVerifyButtonClickable() {
		WebUI.verifyElementClickable(nextButton)
		WebUI.verifyElementText(nextButton, "Verify")
		return this
	}
	
	public VerifyDomainPopup verifyCopyButtonClickable() {
		WebUI.verifyElementClickable(copyButton)
		return this
	}
	
	public VerifyDomainPopup verifySeptUpVerificationDescription() {
		WebUI.verifyElementText(id("systemGeneral.businessDomain.dialog.verify.content.setupVerification.description"), "Choose DNS verification if you have straightforward access to DNS settings and prefer a method that doesn't require web server access.")
		WebUI.verifyElementText(id("systemGeneral.businessDomain.dialog.verify.content.setupVerification.step1Description"), "Add the TXT record below to the DNS host of the domains you want to verify")
		WebUI.verifyElementText(id("systemGeneral.businessDomain.dialog.verify.content.setupVerification.step1Note"), "Please note: You can use the same record for multiple domains")
		WebUI.verifyElementText(id("systemGeneral.businessDomain.dialog.verify.content.setupVerification.step2Description"), "After you add the TXT record, please click \"Next\" to start verify domain. If you encounter any issues, please contact your IT department for assistance.")
		return this
	}
	
	public VerifyDomainPopup verifyTextRecordInputFieldDisabled() {
		WebUI.verifyElementHasAttribute(txtRecordInputField, "disabled", 5)
		return this
	}
	
	public VerifyDomainPopup verifyDomainDescription() {
		WebUI.verifyElementText(id("systemGeneral.businessDomain.dialog.verify.content.enterDomain.description"), "Complete the following details. We'll check for the record to verify your ownership of the domain.")
		return this
	}
	
	public VerifyDomainPopup verifyDomainNameInputFieldPresent() {
		WebUI.verifyElementVisible(domainNameInputField)
		return this
	}
	
	public VerifyDomainPopup verifyError(String errorMsg) {
		WebUI.verifyElementVisible(text(errorMsg))
		return this
	}
	
}
