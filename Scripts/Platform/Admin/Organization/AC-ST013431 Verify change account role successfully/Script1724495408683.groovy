import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.Message
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Role
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.ChangeAccountRolePopup
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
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

'Navigate to Organization > User Management page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + OrganizationSubTab.USER_MANAGEMENT_URL)

'Search and select user'
Page.nav(UserManagementPage).searchUser(member.email).selectUser(member.email.toLowerCase())
String userName = Page.nav(UserDetailPage).verifyUserInfo(member.email, "ACTIVE").getUserName()

'Click change Role button'
Page.nav(UserDetailPage).clickChangeAccountRoleButton()

'Verify description'
String description = "Permission for $userName - AC-${user.accountId} ${user.accountName}"
Page.nav(ChangeAccountRolePopup).verifyDescription(description)

'Remove all roles and verify error message'
Page.nav(ChangeAccountRolePopup).clickAccountRole()
						.unSelectAccountRole(Role.ACCOUNT_ADMIN)
						.unSelectAccountRole(Role.SYSTEM_ADMIN)
						.unSelectAccountRole(Role.USER)
						.pressEsc()
						.verifyErrorMessage(Message.EMPTY_ROLE_ERROR)

'Select role'
Page.nav(ChangeAccountRolePopup).clickAccountRole()
						.selectAccountRole(Role.ACCOUNT_ADMIN)
						.selectAccountRole(Role.SYSTEM_ADMIN)
						.pressEsc()
						.verifyAccountRoleValue("$Role.ACCOUNT_ADMIN,$Role.SYSTEM_ADMIN")
						
'Click Update'
Page.nav(ChangeAccountRolePopup).clickUpdate()

'Verify Account role is updated'
Page.nav(UserDetailPage).verifyAccountRole("$Role.SYSTEM_ADMIN,$Role.ACCOUNT_ADMIN")
	
@TearDown
def resetRole() {
	Page.nav(UserDetailPage).refreshPage().clickChangeAccountRoleButton()
	Page.nav(ChangeAccountRolePopup).clickAccountRole()
							.selectAccountRole(Role.USER)
							.unSelectAccountRole(Role.SYSTEM_ADMIN)
							.unSelectAccountRole(Role.ACCOUNT_ADMIN)
							.pressEsc()
							.clickUpdate()
							.sleepALittleTime()
}					


