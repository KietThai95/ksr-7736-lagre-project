import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestSuiteService
import katalon.utilities.DateTimeUtility

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole("Owner")
	.inProject("Platform General")
	.getFirst()
	
'Verify the duplicate test suite API response with status code 200 and contains correct name'
def body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DUPLICATE",
				"resource": "TEST_SUITE",
				"data": [
					"id": testSuiteId,
					"name": testSuiteName + " (1)"
				]
			]
		]
	]
]

Page.nav(TestSuiteService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(
						['x-account-id': user.accountUUID,
						'x-project-id': user.projectId]
				)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"name\":\"$testSuiteName (1)\"")
	
'Verify the rename test suite API response with status code 200 and contains updated name'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "RENAME",
				"resource": "TEST_SUITE",
				"data": [
					"id": testSuiteId,
					"name": "$testSuiteName updated"
				]
			]
		]
	]
]

Page.nav(TestSuiteService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(
						['x-account-id': user.accountUUID,
						'x-project-id': user.projectId]
				)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"name\":\"$testSuiteName updated\"")
	
'Verify the delete test suite API response with status code 200'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DELETE",
				"resource": "TEST_SUITE",
				"data": [
					"id": testSuiteId
				]
			]
		]
	]
]

Page.nav(TestSuiteService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(
						['x-account-id': user.accountUUID,
						'x-project-id': user.projectId]
				)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	
isDeleted = true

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
		
	testSuiteName = "Test Suite created by API - " + new DateTimeUtility().getCurrentDateTime()
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName("", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create new Test suite to delete'
	def body = [
		"name": testSuiteName,
		"path": "Test Suites",
		"description": null,
		"preCondition": null,
		"content": "",
		"testType": "MANUAL",
		"testCaseIds": [
			testCaseId
		]
	]
	
	Page.nav(TestSuiteService).createTestSuite(testProjectId, body)
	
	testSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	if(!isDeleted) {
		Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
	}
	
	duplidatedTestSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, duplidatedTestSuiteId)
}