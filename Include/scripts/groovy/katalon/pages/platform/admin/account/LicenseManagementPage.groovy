package katalon.pages.platform.admin.account

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class LicenseManagementPage extends BasePage<LicenseManagementPage> {
	
	private assignLicenseButton = id("licenseManagement.dialog.licenseSource.assign.button")
	private licenseTab = {String name -> xpath("//button[@role='tab'][text()='$name']")}
	private licenseCardTitle = {String name -> xpath("//span[contains(@class,'MuiCardHeader-title')][text()='$name']")}
	private licenseCardContent = {String name -> xpath("//div[contains(@class,'MuiCardContent-root')]//*[text()='$name']")}
	private def assignedMembersButton = {String text -> xpath("//p[text()='$text']/ancestor::div[@role='gridcell']/following-sibling::div[@data-field='assignedUser']/button")}
	private def purchaseLicenseButton = id("licenseManagement.button.purchaseLicense")
	
	public LicenseManagementPage clickLicenseTab(String tabName) {
		click(licenseTab(tabName))
		return this
	}
	
	public LicenseManagementPage clickAssignedMemberButton(String objectName) {
		click(assignedMembersButton(objectName))
		return this
	}
	
	public LicenseManagementPage clickAssignedLicenseButton() {
		click(assignLicenseButton)
		return this
	}
	
	public LicenseManagementPage verifySeatBasedLicensesPresent() {
		verifyElementVisible(licenseCardTitle("Seat Based Licenses"), 5)
		WebUI.verifyElementVisible(licenseCardContent('Katalon Studio Enterprise'))
		WebUI.verifyElementVisible(licenseCardContent("TestOps - Full"))
		return this
	}
	
	public LicenseManagementPage verifyTestCloudSessionBasedLicensesPresent() {
		verifyElementVisible(licenseCardTitle("TestCloud - Session Based Licenses"), 5)
		WebUI.verifyElementVisible(licenseCardContent('TestCloud Desktop Browser'))
		WebUI.verifyElementVisible(licenseCardContent("TestOps - Full"))
		WebUI.verifyElementVisible(licenseCardContent('Katalon Studio Enterprise'))
		WebUI.verifyElementVisible(licenseCardContent("TestOps - Full"))
		return this
	}
	
	public LicenseManagementPage verifyKRESessionBasedLicensesPresent() {
		verifyElementVisible(licenseCardTitle("KRE - Session Based Licenses"), 5)
		WebUI.verifyElementVisible(licenseCardContent("Katalon Runtime Engine"))
		return this
	}
	
	public LicenseManagementPage verifyAUTBasedLicensePresent() {
		verifyElementVisible(licenseCardTitle("Application Under Test Based Licenses"), 5)
		WebUI.verifyElementVisible(xpath("//div[contains(@class,'MuiCardHeader-root')]/following-sibling::div/p[text()='TrueTest']"))
		return this
	}
	
	public LicenseManagementPage verifyLicenseTabClickable(String tabName) {
		WebUI.verifyElementClickable(licenseTab(tabName))
		return this
	}
	
	public LicenseManagementPage verifyAssignDedicatedLicensesButtonClickable() {
		WebUI.verifyElementClickable(assignLicenseButton)
		return this
	}	
	
	public LicenseManagementPage verifyPurchaseButtonClickable() {
		WebUI.verifyElementClickable(purchaseLicenseButton)
		return this
	}
	
	public LicenseManagementPage verifyOrgsWithDedicatedLicensePresent() {
		WebUI.verifyElementVisible(xpath("//div[@role='columnheader']//p[text()='ORGANIZATIONS']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='dedicated']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='pool']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='updatedAt']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='updatedBy']"))
		return this
	}


}
