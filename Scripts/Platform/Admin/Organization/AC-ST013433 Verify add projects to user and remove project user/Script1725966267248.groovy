import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Role
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AddToProjectPopup
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.admin.project.ProjectMemberPage
import katalon.pages.platform.admin.project.RemoveMemberFromProjectPopup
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

'Navigate to Organization > User Management page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + OrganizationSubTab.USER_MANAGEMENT_URL)

'Filter and select user'
Page.nav(UserManagementPage).clickProjectFilter()
							.selectProjectOptionInFilter("-1")
							.pressEsc()
							.clickStatusFilter()
							.selectStatusOptionInFilter(StatusEnum.ACTIVE.toString())
							.selectStatusOptionInFilter(StatusEnum.PENDING.toString())
							.pressEsc()
							.searchUser(emailUser)
							.selectUser(emailUser)
							
'Click Add to Project'							
Page.nav(UserDetailPage).clickAddToProjectButton()

'Select project'
Page.nav(AddToProjectPopup).searchAndSelectProject(user.projectId)
							.pressEsc()
							
'Click Add button'
Page.nav(AddToProjectPopup).clickAddButton()

'Verify project is added to user successfully'
Page.nav(UserDetailPage).verifyProjectRole(user.projectId, Role.TESTER)

'Switch to Project > Member tab'
Page.nav(NavBar).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.PROJECT_MEMBER_URL(user.projectId))

'Remove user from project'
Page.nav(ProjectMemberPage).searchUser(emailUser).clickRemoveUser(emailUser)

'Click confirm'
Page.nav(RemoveMemberFromProjectPopup).clickConfirm()

'Verify there is no data'
Page.nav(ProjectMemberPage).verifyThereIsNoData()

