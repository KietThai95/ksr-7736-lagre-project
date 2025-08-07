import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Role
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.AddMemberProjectPopup
import katalon.pages.platform.admin.organization.ProjectDetailsPage
import katalon.pages.platform.admin.organization.RemoveUserFromProjectPopup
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

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Click project name'
Page.nav(AccountViewPage).inputSearchField(user.projectId).clickProjectNameText(user.projectId)

'Click remove user from project'
Page.nav(ProjectDetailsPage).searchUser(member.email).clickRemoveUser()

'Click confirm in remove user popup'
Page.nav(RemoveUserFromProjectPopup).verifyTitle().verifyDescription().clickConfirm()

'Verify user is removed successfully'
Page.nav(ProjectDetailsPage).verifyThereIsNoDataToDisplay()

'Click Add member button'
Page.nav(ProjectDetailsPage).clickAddMember()

'Select user'
Page.nav(AddMemberProjectPopup).clickMemberDropdown().selectMembers(member.email).pressEsc()

'Select project role'
Page.nav(AddMemberProjectPopup).clickProjectRoleDropdown()
								.selectRole(Role.TEST_LEAD)
								.selectRole(Role.TESTER)
								.selectRole(Role.PROJECT_ADMIN)
								.selectRole(Role.MEMBER)
								.pressEsc()
								
'Click Add button'
Page.nav(AddMemberProjectPopup).clickAddButton()

'Verify user is added successfully'
Page.nav(ProjectDetailsPage).verifyMemberExistInListWithRole(1, "$Role.MEMBER,$Role.TEST_LEAD,$Role.TESTER,$Role.PROJECT_ADMIN")
