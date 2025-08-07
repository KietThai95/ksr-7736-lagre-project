
import com.kms.katalon.core.annotation.TearDownIfFailed

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.ChangeOrganizationPopup
import katalon.pages.platform.admin.organization.UserDetailPage
import katalon.pages.platform.admin.organization.UserManagementPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.services.common.LoginService
import katalon.services.platform.admin.UserManagementService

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
						
email = user.email
pwd = user.pwd
accountId = user.accountId
orgId = user.orgId
userId = member.userId

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_MANAGEMENT_URL)

'Search and select user'
Page.nav(UserManagementPage).searchUser(member.email).selectUser(member.email.toLowerCase())

'Click change Org button'
Page.nav(UserDetailPage).clickChangeOrgButton()

'Select empty Org'
Page.nav(ChangeOrganizationPopup).verifyTitle()
								.verifySaveButtonDisabled()
								.selectOrg("Sub Org 2")
								.verifyOrganizationDropdownValue("Sub Org 2")
								.selectOrg("None")
								.verifyOrganizationDropdownValue("None")
								.clickSave()
								
'Verify change empty Org successfully'								
Page.nav(UserDetailPage).verifyOrganization("-")

'Change to default Org'
Page.nav(UserDetailPage).clickChangeOrgButton()
Page.nav(ChangeOrganizationPopup).selectOrg(user.orgName).clickSave()
Page.nav(UserDetailPage).verifyOrganization(user.orgName)
	
@TearDownIfFailed
def resetOrg() {
	Page.nav(LoginService).loginWithEncryptedPwd(email, pwd).getToken()
	Page.nav(UserManagementService).changeOrg(accountId, orgId, userId)
}
