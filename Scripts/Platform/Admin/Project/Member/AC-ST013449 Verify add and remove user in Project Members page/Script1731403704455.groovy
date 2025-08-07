import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Role
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.AddMemberPopup
import katalon.pages.platform.admin.project.ProjectMemberPage
import katalon.pages.platform.admin.project.RemoveMemberFromProjectPopup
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

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.PROJECT_MEMBER_URL(user.projectId))

'Click Add member button'
Page.nav(ProjectMemberPage).searchUser(member).clickRemoveUser(member)

'Click confirm'
Page.nav(RemoveMemberFromProjectPopup).verifyTitle()
									.verifyContent()
									.clickConfirm()

'Verify there is no data'
Page.nav(ProjectMemberPage).verifyThereIsNoData()

'Click add member button'
Page.nav(ProjectMemberPage).clickAddMemberBtn()

'Select member'
Page.nav(AddMemberPopup).clickMemberDropdown().searchMember(member).selectMember(member).pressEsc()

'Select role'
Page.nav(AddMemberPopup).clickRoleDropdown()
						.selectProjectRole(Role.TEST_LEAD)
						.selectProjectRole(Role.PROJECT_ADMIN)
						.pressEsc()
					
'Click Add button'													
Page.nav(AddMemberPopup).clickAdd()

'Verify member is added successfully'
Page.nav(ProjectMemberPage).verifyMemberExistWithRole(member, "$Role.PROJECT_ADMIN, $Role.TEST_LEAD")
