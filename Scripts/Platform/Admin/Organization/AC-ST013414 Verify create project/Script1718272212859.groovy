import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.CreateProjectPopup
import katalon.pages.platform.admin.organization.OrganizationManagementPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.platform.admin.OrganizationManagementService
import katalon.services.platform.admin.RoleService
import katalon.utilities.CommonUtility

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
String userId = Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken().getUserId()
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'Click create organization'
Page.nav(OrganizationManagementPage).clickCreateButton().selectProjectItem()

'Leave the org name field blank and click Create button'
Page.nav(CreateProjectPopup).inputProjectName(" ").clickCreateButton()

'Verify error message for empty org name'
Page.nav(CreateProjectPopup).verifyInvalidProjectNameField()
							.verifyCreateButtonDisabled()


'Verify error message for empty admin field'
Page.nav(CreateProjectPopup).clickRemoveAllEmails()
							.verifyInvalidAdminField()
							.verifyCreateButtonDisabled()
							
'User input valid Project name'
String newProjectName = "Auto project "+ CommonUtility.generateFormattedString().substring(0, 3)
Page.nav(CreateProjectPopup).inputProjectName(newProjectName)

'User input description (optional)'
Page.nav(CreateProjectPopup).inputDescription(description)

'User select Admin'
Page.nav(CreateProjectPopup).clickAdminField()
								.selectEmail(member.email)
								.selectEmail(user.email)
								.pressEsc()
								.verifyCreateButtonClickable()
								.clickCreateButton()

'Verify project is shown in org/project table'	
projectId = Page.nav(AccountViewPage).inputSearchField(newProjectName)
									.verifyProjectName(newProjectName)
									.getProjectIdByProjectName(newProjectName)
									
'Add project role to view Tests page'								
Page.nav(RoleService).updateProjectRole(user.accountId, projectId, "tester", userId)
									
'Navigate to Tests page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + "project/${projectId}/tests/test-cases")

'Verify Katalon Cloud repo is created'
Page.nav(TestCasesPage).verifyKatalonCloudRepoVisible()		
												
@TearDown
def teardown() {
	Page.nav(OrganizationManagementService).deleteProject(projectId)
}


