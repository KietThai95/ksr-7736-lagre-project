import static com.kms.katalon.core.model.FailureHandling.CONTINUE_ON_FAILURE

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.RequirementDetailPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.plans.PlansService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Project'
Page.nav(HomePage).navigateTo(user.projectId)

'Click Plans tab'
Page.nav(NavBar).clickPlansTab()

'Navigate to Requirement Detail page then verify accessibility of it'
Page.nav(RequirementDetailPage).navigateToReqDetailPage(user.projectId, reqId.toString())
							   .checkAccessibility(CONTINUE_ON_FAILURE)

'Create test case and link to requirement'
Page.nav(TestCaseService).createTestCase(testProjectId, body)
							   
testCaseId = Page.nav(SearchService).searchTestCaseByName(body.name, Long.parseLong(user.projectId))
								   .parseResponseBodyToJsonObject()
								   .content[0].id
								   
Page.nav(TestCaseService).linkRequirement(testCaseId, reqId)

'Check accessibility testing'
Page.nav(RequirementDetailPage).checkAccessibility(CONTINUE_ON_FAILURE)

@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	projectId = Long.parseLong(user.projectId)
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
	
	'Test case information'
	String path = "Test Cases/API"
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName("Katalon Cloud", projectId)
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Body to Create test case'
	body = [
		"name": testCaseName + new DateTimeUtility().getCurrentDateTime(),
		"path": path,
		"description": "",
		"preCondition": "",
		"testProject": [
			"id": testProjectId
		]
	]
	
	'Get requirement'
	reqId = Page.nav(PlansService)
		.getRequirements()
		.parseResponseBodyToJsonObject()[0].id
}

@TearDown
def tearDown() {
	if(testCaseId.toString().isEmpty()) {
		testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, projectId)
			.parseResponseBodyToJsonObject()
			.content[0].id
	}
	
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}