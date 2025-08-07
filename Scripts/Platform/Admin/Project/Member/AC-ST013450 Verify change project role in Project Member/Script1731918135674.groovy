import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.constants.platform.admin.Role
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.ChangeProjectRolePopup
import katalon.pages.platform.admin.organization.ProjectDetailsPage
import katalon.pages.platform.admin.project.ProjectMemberPage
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

memberEmail = member.email
						
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
						
'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.PROJECT_MEMBER_URL(user.projectId))

'Click Edit role button'
String username = Page.nav(ProjectMemberPage).searchUser(memberEmail).getUserNameByEmail(memberEmail)
Page.nav(ProjectMemberPage).clickEditRole(memberEmail)

'Verify description'
String description = "Permission for $username - PJ-${user.projectId} ${user.projectName}"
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
						.selectProjectRole(Role.TEST_LEAD)
						.selectProjectRole(Role.TESTER)
						.selectProjectRole(Role.PROJECT_ADMIN)
						.pressEsc()
						.verifyProjectRoleValue("$Role.PROJECT_ADMIN,$Role.TEST_LEAD,$Role.TESTER")
						
'Click Update'
Page.nav(ChangeProjectRolePopup).clickUpdate()

'Verify user changed role successfully'
Page.nav(ProjectMemberPage).verifyMemberExistWithRole(memberEmail, "$Role.PROJECT_ADMIN, $Role.TEST_LEAD, $Role.TESTER")

@TearDown
def resetRole() {
	Page.nav(ProjectMemberPage).refreshPage().searchUser(memberEmail).clickEditRole(memberEmail)
	Page.nav(ChangeProjectRolePopup).clickProjectRole()
							.selectProjectRole(Role.MEMBER)
							.unSelectProjectRole(Role.TESTER)
							.unSelectProjectRole(Role.PROJECT_ADMIN)
							.unSelectProjectRole(Role.TEST_LEAD)
							.pressEsc()
							.clickUpdate()
							.sleepALittleTime()
}