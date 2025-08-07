package katalon.pages.platform.admin.organization

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class UserDetailPage extends BasePage<UserDetailPage>{

	private def changeRoleButton = btn("Change Role & Permission")
	private def addToProjectButton = btn("Add to Project")
	private def changeOrgButton = xpath("//p[text()='Organization']/following-sibling::div/button[text()='Change']")
	private def ellipseButton = xpath("//button[@id='userManagement.userDetail.button.addToProject']/preceding-sibling::div")
	private def removeUserButton = id("userManagement.userDetail.button.remove")
	private def copyLinkButton = id("userManagement.userDetail.table.tooltip.copyLink")
	private def resendInvitationButton = id("userManagement.userDetail.table.tooltip.resendLink")
	private def accountRole = xpath("//p[text()='Account Role']/following-sibling::p")
	private def changeProjectRoleButton = {id -> xpath("//p[text()='PJ-$id']/ancestor::div[@data-field='joinedProject']/following-sibling::div/button[text()='Change Role & Permission']")}
	private def projectRoleText = {id -> xpath("//p[text()='PJ-$id']/ancestor::div[@data-field='joinedProject']/following-sibling::div[@data-field='role']/p")}
	private def kseLicenseSourceText = xpath("//p[text()='KSE - License Source']/following-sibling::p")
	private def testopsLicenseSourceText = xpath("//p[text()='TestOps - License Source']/following-sibling::p")
	private def usernameText = xpath("//div[contains(@class,'MuiAvatar-root')]/../following-sibling::div/p")
	private def emailText = xpath("//*[local-name()='svg'][@data-icon='envelope']/following-sibling::p")
	private def searchInput = id("admin-organization-management-search-organization-project")
	private def changeLicenseSourceButton = {String name -> xpath("//p[text()='$name']/following-sibling::div/button")}

	
	public UserDetailPage clickChangeLicenseSource(String licenseType) {
		WebUI.click(changeLicenseSourceButton(licenseType + " - License Source"))
		return this
	}
	
	public UserDetailPage clickAddToProjectButton() {
		click(addToProjectButton)
		return this
	}

	public UserDetailPage clickChangeOrgButton() {
		click(changeOrgButton)
		return this
	}
	
	public UserDetailPage clickDeactivateUserButton() {
		click(ellipseButton)
		click(removeUserButton)
		return this
	}
	
	public UserDetailPage clickChangeProjectRoleButtonById(String projectId) {
		click(changeProjectRoleButton(projectId))
		return this
	}

	public UserDetailPage clickChangeAccountRoleButton() {
		click(changeRoleButton)
		return this
	}
	
	public String getUserName() {
		return WebUI.getText(usernameText)
	}
	
	public String getEmail() {
		return WebUI.getText(emailText)
	}
	
	public UserDetailPage searchProject(String searchText) {
		clearTextAndSendKeysByActions(searchInput, searchText)
		return this
	}

	public UserDetailPage verifyUserInfo(String email, String status){
		verifyElementVisible(xpath("//p[text()='$email']"), 10)
		WebUI.verifyElementVisible(xpath("//p[text()='$email']/ancestor::div/preceding-sibling::div//span[text()='$status']"), FailureHandling.STOP_ON_FAILURE)
		return this
	}

	public UserDetailPage verifyAccountRole(String role){
		String actualRole = WebUI.getText(accountRole)
		
		if(role.equals("-")) {
			WebUI.verifyEqual(actualRole, role)
			return this
		}
		
		List<String> roleItem = role.split(',')
		roleItem.each { e ->  verifyTrue(actualRole.contains(e)) }
		return this
	}
	
	public UserDetailPage verifyProjectRole(String projectId, String expectedRoles) {
		String actualRole = WebUI.getText(projectRoleText(projectId))
		List<String> roleItem = expectedRoles.split(',')
		roleItem.each { e ->  verifyTrue(actualRole.contains(e)) }
		return this
	}
	
	public UserDetailPage verifyAccountRoleLabel(){
		verifyElementVisible(text("Account Role"), 10)
		return this
	}

	public UserDetailPage verifyOrganization(String orgName){
		verifyElementVisible(text("Organization"), 10)
		verifyElementVisible(text(orgName), 10)
		return this
	}

	public UserDetailPage verifyAddToProjectButtonClickable(){
		WebUI.verifyElementClickable(addToProjectButton)
		return this
	}

	public UserDetailPage verifyChangeOrgButtonClickable(){
		WebUI.verifyElementClickable(changeOrgButton)
		return this
	}

	public UserDetailPage verifyChangeRoleAndPermissionButtonClickable(){
		WebUI.verifyElementClickable(changeRoleButton)
		return this
	}

	public UserDetailPage verifyRemoveUserButtonClickable(){
		click(ellipseButton)
		WebUI.verifyElementClickable(removeUserButton)
		pressEsc()
		return this
	}

	public UserDetailPage verifyProjectTablePresent() {
		verifyElementVisible(css("div[role='columnheader'][data-field='joinedProject']"), 10)
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='organization']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='role']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='startDate']"))
		return this
	}
	
	public UserDetailPage verifyKSELicenseSource(String licenseSource) {
		WebUI.verifyElementText(kseLicenseSourceText, licenseSource)
		return this
	}
	
	public UserDetailPage verifyTestOpsLicenseSource(String licenseSource) {
		WebUI.verifyElementText(testopsLicenseSourceText, licenseSource)
		return this
	}
	
	public UserDetailPage verifyNoDataToDisplay() {
		verifyElementVisible(css("div[role='columnheader'][aria-label='JOINED PROJECTS']"), 10)
		WebUI.verifyElementVisible(text("There is no data to display"))
		return this
	}
	
	public UserDetailPage verifyChangeLicenseSourceButtonPresent(String licenseType) {
		WebUI.verifyElementClickable(changeLicenseSourceButton(licenseType + " - License Source"))
		return this
	}
	
	public UserDetailPage verifyLicenseSourceValue(String licenseType, String licenseValue) {
		WebUI.verifyElementText(xpath("//p[text()='$licenseType - License Source']/following-sibling::p"), licenseValue)
		return this
	}
	
	
}
