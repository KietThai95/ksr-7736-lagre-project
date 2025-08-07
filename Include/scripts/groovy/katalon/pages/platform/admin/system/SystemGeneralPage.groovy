package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class SystemGeneralPage extends BasePage<SystemGeneralPage>{
	private def saveChangesButton = id("admin.dialog.saveChanges.button")
	private def customDomainField = id("systemGeneral.customDomainAndSso.customDomain")
	private def enableSSOToggle = xpath("//input[@id='systemGeneral.customDomainAndSso.enableSso']/../../following-sibling::span")
	private def metaDataTextarea = xpath("//*[text()='Metadata']/../div//textarea[@placeholder]")
	private def requiredSSORadio = xpath("//input[@id='systemGeneral.customDomainAndSso.requiredSso']/../following-sibling::span")
	private def optionalSSORadio = xpath("//input[@id='systemGeneral.customDomainAndSso.optionalSso']/../following-sibling::span")
	
	private def sessionTimeoutToggle = xpath("//input[@id='systemGeneral.sessionTimeout.automaticallyLogoutInactiveUsers']/../../following-sibling::span")
	private def selectDurationTOCombobox = id("systemGeneral.idleTimeout.timeoutLimitInMinute.TESTOPS")
	
	private def idleTimeoutToggle = xpath("//input[@id='systemGeneral.idleTimeout.automaticallyLogoutInactiveUsers']/../../following-sibling::span")
	private def selectDurationKSCombobox = id("systemGeneral.idleTimeout.timeoutLimitInMinute.KSE")
	private def idleBypassLimitToggle = xpath("//input[@id='systemGeneral.sessionTimeout.idleTimeoutBypassLimit']/../../following-sibling::span")
	private def idleBypassLimitTextbox = xpath("//*[@id='systemGeneral.sessionTimeout.idleTimeoutBypassLimit']/ancestor::label/following-sibling::div//input")
	private def notifyKSVersion = xpath("//input[@id='systemGeneral.ksSetting.notification']/../../following-sibling::span")
	
	private def generalSettingButton = btn("General Settings")
	private def businessDomainsButton = btn("Business Domains")
	private def aiSettingToggle = xpath("//input[contains(@id,'systemGeneral.aiSetting.switch')]/../../following-sibling::span")
	private def ipRestrictionTextarea = id("systemGeneral.ipAddressRestriction.title")
	
	private def verifyDomainButton = id("admin.dialog.verify.domain.button")
	private def commonDomainCellLocator = {String domain -> "//div[@data-field='domain'][@title='$domain'][@role='gridcell']"} 
	private def domainCell = { String domain -> xpath(commonDomainCellLocator(domain))}
	private def methodCell = { String domain -> xpath("${commonDomainCellLocator(domain)}/following-sibling::div[@data-field='method']")}
	private def statusCell = { String domain -> xpath("${commonDomainCellLocator(domain)}/following-sibling::div[@data-field='status']//span")}
	private def userCell = { String domain -> xpath("${commonDomainCellLocator(domain)}/following-sibling::div[@data-field='userCount']")}
	private def disownButton = {String domain -> xpath("${commonDomainCellLocator(domain)}/following-sibling::div[@data-field='action']//button[@aria-label='Disown']")}
	private def reVerifyButton = {String domain -> xpath("${commonDomainCellLocator(domain)}/following-sibling::div[@data-field='action']//button[@aria-label='Re-verify']")}
	
	
	public SystemGeneralPage clickGeneralSettingButton() {
		click(generalSettingButton)
		return this
	}
	
	public SystemGeneralPage clickBusinessDomaingButton() {
		click(businessDomainsButton)
		return this
	}
	
	public SystemGeneralPage clickVerifyDomainButton() {
		click(verifyDomainButton)
		return this
	}
	
	public SystemGeneralPage clickDisownButton(String domain) {
		WebUI.mouseOver(domainCell(domain))
		click(disownButton(domain))
		return this
	}
	
	public SystemGeneralPage verifyGeneralSettingsButtonClickable() {
		WebUI.verifyElementClickable(generalSettingButton)
		return this
	}
	
	public SystemGeneralPage verifyBusinessDomainButtonClickable() {
		WebUI.verifyElementClickable(businessDomainsButton)
		return this
	}
	
	public SystemGeneralPage verifyVerifyDomainButtonClickable() {
		WebUI.verifyElementClickable(verifyDomainButton)
		return this
	}
	
	
	public SystemGeneralPage verifySaveChangesButtonPresent() {
		WebUI.verifyElementVisible(saveChangesButton)
		return this
	}
	
	public SystemGeneralPage verifyCustomDomainAndSSOPresent() {
		WebUI.verifyElementVisible(text("Custom Domain and SSO (Single Sign-On)"))
		WebUI.verifyElementVisible(customDomainField)
		WebUI.verifyElementText(enableSSOToggle, "Enable SSO")
		WebUI.verifyElementVisible(metaDataTextarea)
		WebUI.verifyElementText(requiredSSORadio, "Require SSO: All users must sign in using SSO")
		WebUI.verifyElementText(optionalSSORadio, "Optional SSO: Users can choose to sign in with SSO or standard login")
		return this
	}
	
	public SystemGeneralPage verifySessionTimeoutPresent() {
		WebUI.verifyElementVisible(text("TestOps"))
		WebUI.verifyElementVisible(text("Session Time-out"))
		WebUI.verifyElementText(sessionTimeoutToggle,"Automatically log out inactive users")
		WebUI.verifyElementVisible(text("Time-out limit (minutes)"))
		WebUI.verifyElementVisible(selectDurationTOCombobox)
		return this
	}
	
	public SystemGeneralPage verifyIdleTimeoutPresent() {
		WebUI.verifyElementVisible(text("Katalon Studio Enterprise"))
		WebUI.verifyElementVisible(text("Idle Time-out"))
		WebUI.verifyElementText(idleTimeoutToggle,"Automatically log out inactive users")
		WebUI.verifyElementVisible(selectDurationKSCombobox)
		WebUI.verifyElementText(idleBypassLimitToggle,"Allow user to continue after the timeout")
		WebUI.verifyElementVisible(idleBypassLimitTextbox)
		WebUI.verifyElementText(notifyKSVersion,"Notify the latest Katalon Studio version")
		return this
	}
	
	public SystemGeneralPage verifyAISettingPresent() {
		WebUI.verifyElementVisible(text("AI Features Setting"))
		WebUI.verifyElementVisible(text("By default, all AI features are disabled, ensuring compliance with specific policy requirements you may have regarding AI usage. If you wish to enable AI-powered features in Katalon for your account, you can opt to activate them. Once enabled, all users in your account will have access to these AI driven tools"))
		WebUI.verifyElementText(aiSettingToggle, "Enable third party AI features (OpenAI and Azure) across your account")
		return this
	}
	
	public SystemGeneralPage verifyIPRestrictionsPresent() {
		WebUI.verifyElementVisible(text("IP Address Configuration"))
		WebUI.verifyElementVisible(text("Whitelist IP Addresses"))
		WebUI.verifyElementVisible(ipRestrictionTextarea)
		return this
	}
	
	public SystemGeneralPage verifyDomainListPresent() {
		WebUI.verifyElementVisible(text("Domain list"))
		WebUI.verifyElementVisible(text("Please do not delete the DNS record from your server as it needs to be validated periodically."))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='id']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='domain']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='method']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='status']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='userCount']"))
		return this
	}
	
	public SystemGeneralPage verifyBusinessDomainPresentInList(String domain) {
		waitUntilElementVisibleWithWebDriverWait(domainCell(domain), 10)
		WebUI.verifyElementText(statusCell(domain), "UNVERIFIED")
		WebUI.verifyElementText(userCell(domain), "0")
		WebUI.verifyElementText(methodCell(domain), "DNS")
		return this
	}
	
	public SystemGeneralPage verifyBusinessDomainNotInDomainList(String domain) {
		waitUntilElementVisibleWithWebDriverWait(text("Domain list"), 10)
		WebUI.verifyEqual(WebUI.findWebElements(domainCell(domain), 5).size(), 0)
		return this
	}
	
	
	
}
