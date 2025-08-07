import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.common.HomePage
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

'Navigate to User Management page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_MANAGEMENT_URL)

'Search user'
Page.nav(UserManagementPage).searchUser(member.email)
							.selectUser(member.email)

'Check accessibility'														
Page.nav(UserDetailPage).verifyAddToProjectButtonClickable().checkAccessibility()