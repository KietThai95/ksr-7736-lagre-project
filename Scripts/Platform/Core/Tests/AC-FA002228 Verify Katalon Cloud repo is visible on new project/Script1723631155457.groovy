import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.pages.platform.tests.TestSuitesPage
import katalon.services.common.LoginService
import katalon.services.platform.admin.OrganizationManagementService
import katalon.utilities.CommonUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("circle-ci")
	.withRole("Owner")
	.inProject(newProjectName)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Verify Katalon Cloud Repo is visible'
Page.nav(TestCasesPage).verifyKatalonCloudRepoVisible()

'Navigate to Test Suites tab'
url = "${GlobalVariable.platformUrl}project/${projectId}/tests/test-suites"
Page.nav(HomePage).navigateToUrl(url)

'Verify Katalon Cloud Repo is visible'
Page.nav(TestSuitesPage).verifyKatalonCloudRepoVisible()

@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.inAccount("circle-ci")
		.withRole("Owner")
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
	
	String newProjectName = "Auto project "+ CommonUtility.generateFormattedString().substring(0, 3)			   
	body = [
				"name": "${newProjectName}",
				"description": "new auto description",
				"organizationId": "${user.orgId}",
				"defaultAdminEmail":"${user.email}"
		]
		
	projectId = Page.nav(OrganizationManagementService).createProject(user.accountId, body)
						.getProjectId()
}

@TearDown
def tearDown() {
	'Delete project after test'
	Page.nav(OrganizationManagementService).deleteProject(projectId)
}