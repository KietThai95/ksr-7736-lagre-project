import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AddUserPopup
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > Organization menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.ORGANIZATION, OrganizationSubTab.USER_MANAGEMENT)

'Verify user management page'
Page.nav(UserManagementPage).verifySearchUserFieldPresent()
							.verifyOrganizationFilterPresent()
							.verifyProjectFilterPresent()
							.verifyStatusFilterPresent()
							.verifyLicenseFilterPresent()
							.verifyResetFilterButtonDisabled()
							.verifyExportButtonClickable()
							.verifyAddUserClickable()
							.verifyUserTablePresent()
							
'Verify organization, project and status filter'							
Page.nav(UserManagementPage).clickStatusFilter()
							.verifyStatusValuesInFilter()
							.verifyClearButtonClickable()
							.verifySelectAllButtonClickable()
							.pressEsc()
							.clickOrganizationFilter()
							.verifySearchOrgFieldPresent()
							.pressEsc()
							.clickProjectFilter()
							.verifySearchProjectFieldPresent()
							.pressEsc()
							
'Verify UI Add user popup'
Page.nav(UserManagementPage).clickAddUser()
Page.nav(AddUserPopup).verifyTitle()
						.verifyAddButtonPresent()
						.verifyCancelButtonClickable()
						.verifyEmailFieldPresent()
						.verifyOrganizationDropdownPresent()
						.verifyProjectDropdownPresent()
						.verifyTestOpsLicenseDropdownPresent()
						.verifyKSELicenseDropdownPresent()
						.verifyTestOpsGuestLicenseDropdownPresent()
							