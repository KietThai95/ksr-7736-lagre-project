import katalon.constants.platform.admin.LicenseTab
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AddToProjectPopup
import katalon.pages.platform.admin.organization.ChangeAccountRolePopup
import katalon.pages.platform.admin.organization.ChangeOrganizationPopup
import katalon.pages.platform.admin.organization.DeactivateUserPopup
import katalon.pages.platform.admin.organization.UserDetailPage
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
					
Credential member = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Member")
					.getFirst()
					
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > Organization menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.ORGANIZATION, OrganizationSubTab.USER_MANAGEMENT)

'Search user'
Page.nav(UserManagementPage).searchUser(member.email).selectUser(member.email)

'Verify UI User details page'
Page.nav(UserDetailPage).verifyUserInfo(member.email, "ACTIVE")
						.verifyAccountRoleLabel()
						.verifyOrganization(user.orgName)
						.verifyChangeRoleAndPermissionButtonClickable()
						.verifyChangeOrgButtonClickable()
						.verifyAddToProjectButtonClickable()
						.verifyRemoveUserButtonClickable()
						.verifyChangeLicenseSourceButtonPresent(LicenseTab.TESTOPS)
						.verifyChangeLicenseSourceButtonPresent(LicenseTab.KSE)
						.verifyChangeLicenseSourceButtonPresent(LicenseTab.TESTOPS_GUEST)
						.verifyProjectTablePresent()
						
'Verify UI Add To Project popup'
Page.nav(UserDetailPage).clickAddToProjectButton()
Page.nav(AddToProjectPopup).verifyTitle()
							.verifyCancelButtonPresent()
							.verifyAddButtonPresent()
							.verifyProjectDropdownPresent()
							.clickCancelButton()
							
'Verify UI Change Org popup'
Page.nav(UserDetailPage).clickChangeOrgButton()
Page.nav(ChangeOrganizationPopup).verifyTitle()
								.verifyCancelButtonPresent()
								.verifySaveButtonPresent()
								.verifyOrganizationDropdownPresent()
								.clickCancel()
								
'Verify UI Change account role popup'
Page.nav(UserDetailPage).clickChangeAccountRoleButton()
Page.nav(ChangeAccountRolePopup).verifyTitle()
						.verifyCancelButtonPresent()
						.verifyUpdateButtonPresent()
						.verifyAccountRoleSelectionPresent()
						.verifyPermissionTablePresent()
						.clickCancel()
						
'Verify UI Deactivate User popup'
String username = Page.nav(UserDetailPage).clickDeactivateUserButton().getUserName()
Page.nav(DeactivateUserPopup).verifyTitle()
							.verifyCancelButtonClickable()
							.verifyDeactivateButtonClickable()
							.verifyContent(username)
