import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.ProjectDetailsPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().inAccount("G3 Admin").withRole("Owner").getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Org page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Click project name'
Page.nav(AccountViewPage).inputSearchField(user.projectId).clickProjectNameText(user.projectId)
						
'Check accessibility'						
Page.nav(ProjectDetailsPage).verifyAddMemberButtonClickable().checkAccessibility()