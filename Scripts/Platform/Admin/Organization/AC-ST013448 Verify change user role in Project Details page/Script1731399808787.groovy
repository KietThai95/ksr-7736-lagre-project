import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.constants.platform.admin.Role
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.ChangeProjectRolePopup
import katalon.pages.platform.admin.organization.ProjectDetailsPage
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
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Click project name'
Page.nav(AccountViewPage).inputSearchField(user.projectId).clickProjectNameText(user.projectId)

'Click edit role'
String userName = Page.nav(ProjectDetailsPage).searchUser(memberEmail).getUserNameAfterSearch()
Page.nav(ProjectDetailsPage).clickEditRole()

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
						.selectProjectRole(Role.TEST_LEAD)
						.selectProjectRole(Role.TESTER)
						.selectProjectRole(Role.PROJECT_ADMIN)
						.pressEsc()
						.verifyProjectRoleValue("$Role.PROJECT_ADMIN,$Role.TEST_LEAD,$Role.TESTER")
						
'Click Update'
Page.nav(ChangeProjectRolePopup).clickUpdate()

'Verify role'
Page.nav(ProjectDetailsPage).verifyMemberExistInListWithRole(1, "$Role.PROJECT_ADMIN,$Role.TEST_LEAD,$Role.TESTER")

@TearDown
def resetRole() {
	Page.nav(ProjectDetailsPage).refreshPage().searchUser(memberEmail).clickEditRole()
	Page.nav(ChangeProjectRolePopup).clickProjectRole()
							.selectProjectRole(Role.MEMBER)
							.unSelectProjectRole(Role.TESTER)
							.unSelectProjectRole(Role.PROJECT_ADMIN)
							.unSelectProjectRole(Role.TEST_LEAD)
							.pressEsc()
							.clickUpdate()
							.sleepALittleTime()
}