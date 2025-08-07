import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.AddMemberProjectPopup
import katalon.pages.platform.admin.organization.ProjectDetailsPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().inAccount("G3 Admin").withRole("Owner").getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > Organization menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.ORGANIZATION, OrganizationSubTab.ORGANIZATION_MANAGEMENT)

'Click project name'
Page.nav(AccountViewPage).inputSearchField(user.projectId).clickProjectNameText(user.projectId)

'Verify project detail page'
Page.nav(ProjectDetailsPage).verifyProjectId(user.projectId)
							.verifyProjectName(user.projectName)
							.verifyMemberButtonClickable()
							.verifyAddMemberButtonClickable()
							.verifyAdminButtonClickable()
							.verifySearchMemberPresent()
							.verifyUserTablePresent()

'Verify Add Member popup'
Page.nav(ProjectDetailsPage).clickAddMember()
Page.nav(AddMemberProjectPopup).verifyTitle()
