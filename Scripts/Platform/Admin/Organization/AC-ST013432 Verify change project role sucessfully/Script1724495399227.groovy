import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.constants.platform.admin.OrganizationSubTab
import katalon.constants.platform.admin.Role
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.ChangeProjectRolePopup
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
						
projectId = user.projectId
projectName = user.projectName

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.USER_MANAGEMENT_URL)

'Search and select user'
Page.nav(UserManagementPage).searchUser(member.email).selectUser(member.email.toLowerCase())
String userName = Page.nav(UserDetailPage).verifyUserInfo(member.email, "ACTIVE").getUserName()

'Click change Project Role button'
Page.nav(UserDetailPage).searchProject(projectName).clickChangeProjectRoleButtonById(user.projectId)

'Verify description'
String description = "Permission for $userName - PJ-${user.projectId} ${user.projectName}"
Page.nav(ChangeProjectRolePopup).verifyDescription(description)

'Remove all roles and verify error message'
Page.nav(ChangeProjectRolePopup).clickProjectRole()
								.unSelectProjectRole(Role.MEMBER)
								.unSelectProjectRole(Role.TESTER)
								.unSelectProjectRole(Role.PROJECT_ADMIN)
								.unSelectProjectRole(Role.TEST_LEAD)
								.pressEsc()
								.verifyErrorMessage(Message.EMPTY_ROLE_ERROR)

'Select role'
Page.nav(ChangeProjectRolePopup).clickProjectRole()
						.selectProjectRole(Role.MEMBER)
						.selectProjectRole(Role.TEST_LEAD)
						.selectProjectRole(Role.TESTER)
						.selectProjectRole(Role.PROJECT_ADMIN)
						.pressEsc()
						.verifyProjectRoleValue("$Role.PROJECT_ADMIN,$Role.TEST_LEAD,$Role.TESTER,$Role.MEMBER")
						
'Click Update'
Page.nav(ChangeProjectRolePopup).clickUpdate()

'Verify Project role is updated'
Page.nav(UserDetailPage).verifyProjectRole(projectId, "$Role.MEMBER,$Role.TEST_LEAD,$Role.TESTER,$Role.PROJECT_ADMIN")

@TearDown
def resetRole() {
	Page.nav(UserDetailPage).refreshPage().searchProject(projectName).clickChangeProjectRoleButtonById(projectId)
	Page.nav(ChangeProjectRolePopup).clickProjectRole()
							.selectProjectRole(Role.MEMBER)
							.unSelectProjectRole(Role.TESTER)
							.unSelectProjectRole(Role.PROJECT_ADMIN)
							.unSelectProjectRole(Role.TEST_LEAD)
							.pressEsc()
							.clickUpdate()
							.sleepALittleTime()
}