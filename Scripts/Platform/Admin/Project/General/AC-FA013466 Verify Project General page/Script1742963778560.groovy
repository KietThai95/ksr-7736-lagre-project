import katalon.constants.platform.admin.ProjectSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ProjectGeneralPage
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
Page.nav(NavBar).naviagteToAdminItem(Tab.SETTINGS, ProjectSubTab.GENEREAL)

'Verify Project General page'
Page.nav(ProjectGeneralPage).verifyTitle()
							.verifyProjectNameVisible()
							.verifyDescriptionVisible()
							.verifyProjectAdminDropdownVisible()
							.verifyProjectInfo(user.orgId, user.orgName, user.projectId)
