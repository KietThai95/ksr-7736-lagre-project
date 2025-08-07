import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole("Owner")
	.inProject("Platform General")
	.getFirst()
	
'Verify update test case type API response with status code 200 and contains correct test type'
def body = [
	[
		"testEntities": [
			[
				"action": "UPDATE",
				"resource": "TEST_CASE",
				"data": [
					"id": testCaseId,
					"testType": "AUTOMATED"
				]
			]
		]
	]
]

Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities?publishStrategy=NORMAL")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"testType\":\"AUTOMATED\"")

@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
		
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	testCaseName = "Test Case - " + new DateTimeUtility().getCurrentDateTime()
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create new Test case to update type'
	body = [
		"name": testCaseName,
		"path": path,
		"description": "",
		"preCondition": ""
	]
	
	Page.nav(TestCaseService).createTestCase(testProjectId, body)
	
	testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	'Delete test case after test'
		Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}