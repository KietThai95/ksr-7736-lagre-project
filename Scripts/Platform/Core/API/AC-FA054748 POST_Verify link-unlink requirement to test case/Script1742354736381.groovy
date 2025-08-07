import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.plans.PlansService
import katalon.services.platform.tests.TestCaseService

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'Link requirement'
'Verify that API responses with status code 204'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/tm/test-cases/$testCaseId/link-requirements?requirementIds=$reqId")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.sendPostRequest()
	.verifyStatusCode(204)
	
externalIssues = Page.nav(SearchService)
	.searchTestCaseByName(testCaseName, testProjectId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].externalIssues

assert externalIssues.any{ it -> it.id == reqExternalId }

'Unlink requirement'
'Verify that API responses with status code 204'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/tm/test-cases/$testCaseId/unlink-requirements?requirementIds=$reqId")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.sendPostRequest()
	.verifyStatusCode(204)
	
externalIssues = Page.nav(SearchService)
	.searchTestCaseByName(testCaseName, testProjectId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].externalIssues

assert !externalIssues.any{ it -> it.id == reqExternalId }

@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	'Search test case'
	def testCase = Page.nav(SearchService).searchTestCaseByName("", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testCaseName = testCase.name
	testCaseId = testCase.id
		
	'Get requirement'
	def requirement = Page.nav(PlansService)
		.getRequirements()
		.parseResponseBodyToJsonObject()[0]
	
	reqId = requirement.id
	reqExternalId = requirement.externalIssueId
}

@TearDown
def tearDown() {
	Page.nav(TestCaseService).unlinkRequirement(testCaseId, reqId)
}