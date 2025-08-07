import katalon.constants.platform.admin.SystemSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.SystemPage
import katalon.pages.platform.admin.system.PermissionPage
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

'User navigate to Admin > System menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.SYSTEM, SystemSubTab.PERMISSION)

'Verify UI Permission page'
Page.nav(PermissionPage).verifyPermissionTablePresent()
						.verifyViewGuideBtnClickable()
						//.verifyAddRoleBtnClickable()
						//.verifyResetBtnClickable()

// Comment for not release Beta G3						
/*						
'Click Add Role button'
Page.nav(PermissionPage).clickAddRole()

'Verify Add Role popup'
Page.nav(AddRolePopup).verifyTitle()
						.verifyRoleNameTextBoxPresent()
						.verifyTypeRadioPresent()
						.verifySaveBtnClickable()
						.verifyCancelBtnClickable()
*/