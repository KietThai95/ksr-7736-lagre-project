import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.ProjectSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.AddMemberPopup
import katalon.pages.platform.admin.project.ProjectMemberPage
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

'User navigate to Admin > Project menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.SETTINGS, ProjectSubTab.PROJECT_MEMBER)

'Verify Project Member page'
Page.nav(ProjectMemberPage).verifyAddMemberButtonClickable()
							.verifyUserTablePresent()
							.verifyRoleFilterPresent()
							.verifySearchUserFieldPresent()
							.verifyOrganizationFilterPresent()
							.verifyStatusFilterPresent()
							.verifyLicenseFilterPresent()
							.verifyResetFilterButtonDisabled()
							
'Click Add member button'
Page.nav(ProjectMemberPage).clickAddMemberBtn()

'Verify Add Member popup'
Page.nav(AddMemberPopup).verifyTitle()
						.verifySelectMemberDropdownPresent()
						.verifySelectRoleDropdownPresent()
						.verifyCancelButtonClickable()
						.verifyAddButtonPresent()
