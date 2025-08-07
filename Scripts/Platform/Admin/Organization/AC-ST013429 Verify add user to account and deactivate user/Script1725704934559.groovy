import internal.GlobalVariable
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Role
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AddUserPopup
import katalon.pages.platform.admin.organization.DeactivateUserPopup
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.services.platform.admin.UserManagementService
import katalon.utilities.CommonUtility

List<String> invalidEmails = Page.nav(UserManagementService).getInvalidEmails()

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole(role)
					.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization > User Management page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + OrganizationSubTab.USER_MANAGEMENT_URL)

'Click Add user button'
Page.nav(UserManagementPage).clickAddUser()

'Input invalid email'
if(id.toString().equalsIgnoreCase("1")) {
	Page.nav(AddUserPopup).inputEmails(invalidEmails)
							.verifyInvalidEmailError(noInvalidEmail+" invalid email addresses")
							.clickCancel()
	Page.nav(UserManagementPage).clickAddUser()
}

String email
if(status.toString().equalsIgnoreCase(StatusEnum.PENDING.toString()) && isActiveBefore.toString().equalsIgnoreCase("false")) {
	email = "auto_"+ CommonUtility.generateFormattedString().substring(0, 3).toLowerCase() + "@katalon.com"
}else {
	email = katalonMail
}
					
'Input valid email with different domain'
Page.nav(AddUserPopup).inputEmails(email)
						.selectKSELicense(user.accountName)
						.selectTestOpsLicense(user.accountName)
						.clickOrgDropdown().selectOrgItem(user.orgId)
						.clickProjectDropdown()
						.searchAndSelectProject(user.projectId)
						.pressEsc()
						.clickAdd()
						
'Search new user'						
Page.nav(UserManagementPage).searchUser(email)
							.verifyUserLicense(email, "TestOps, KSE")
							.verifyUserOrganization(email, user.orgName)
							.verifyUserProjects(email, user.projectName)
							.selectUser(email)
							
'Verify user detail'						
Page.nav(UserDetailPage).verifyAccountRole(Role.USER)
						.verifyUserInfo(email, status)
						.verifyKSELicenseSource(user.accountName)
						.verifyTestOpsLicenseSource(user.accountName)
						.verifyOrganization(user.orgName)
						.verifyProjectRole(user.projectId, Role.TESTER)
						
'Click deactivate user'					
Page.nav(UserDetailPage).clickDeactivateUserButton()
Page.nav(DeactivateUserPopup).clickDeactivate()

'Verify user info after deactiving'
if(status.toString().equalsIgnoreCase(StatusEnum.ACTIVE.toString())) {
	Page.nav(UserDetailPage).verifyUserInfo(email, StatusEnum.INACTIVE.toString())
							.verifyAccountRole("-")
							.verifyKSELicenseSource("-")
							.verifyTestOpsLicenseSource("-")
							.verifyOrganization("-")
							.verifyNoDataToDisplay()
}else {
	if(isActiveBefore.toString().equalsIgnoreCase("false")) {
		Page.nav(UserManagementPage).verifyNoDataToDisplay()
	}else {
		Page.nav(UserManagementPage).verifyUserStatus(email, StatusEnum.INACTIVE.toString())
									.verifyUserLicense(email, "-")
									.verifyUserOrganization(email, "-")
									.verifyUserProjects(email, "-")
		}
}
