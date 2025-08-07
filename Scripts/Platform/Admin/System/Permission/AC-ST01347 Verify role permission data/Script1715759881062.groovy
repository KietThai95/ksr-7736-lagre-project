import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.SystemSubTab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.SystemPage
import katalon.pages.platform.admin.system.PermissionPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Admin")
	.withRole("Owner")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_PERMISSION_URL)

'Verify permision in test data'
Page.nav(PermissionPage).getPermissionData().verifyPermsionData(Role, RowIndex as int).refreshPage()

//Comment for not release in G3 Beta
'Verify dropdown options'
//Page.nav(PermissionPage).hoverAndClickActionRoleButton(Role).clickEditItem().verifyOptionsInPermsionDropdown(Role)
