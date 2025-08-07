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
	
'Verify the duplicate test case API response with status code 200 and contains correct name'
def body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DUPLICATE",
				"resource": "TEST_CASE",
				"data": [
					"id": testCaseId,
					"name": testCaseName + " (1)"
				]
			]
		]
	]
]

Page.nav(TestCaseService)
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
	.verifyResponseBodyContentContains("\"name\":\"$testCaseName (1)\"")
	
'Verify the rename test case API response with status code 200 and contains updated name'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "RENAME",
				"resource": "TEST_CASE",
				"data": [
					"id": testCaseId,
					"name": "$testCaseName updated"
				]
			]
		]
	]
]

Page.nav(TestCaseService)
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
	.verifyResponseBodyContentContains("\"name\":\"$testCaseName updated\"")
	
'Verify the move test case API response with status code 200 and contains updated name'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "MOVE",
				"resource": "TEST_CASE",
				"data": [
					"id": testCaseId,
					"path": updatedPath
				]
			]
		]
	]
]

Page.nav(TestCaseService)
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
	.verifyResponseBodyContentContains("\"path\":\"$updatedPath\"")
	
'Verify the delete test case API response with status code 200'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DELETE",
				"resource": "TEST_CASE",
				"data": [
					"id": testCaseId
				]
			]
		]
	]
]

Page.nav(TestCaseService)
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
		
	testCaseName = "Test Case - " + new DateTimeUtility().getCurrentDateTime()
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create new Test case to delete'
	def body = [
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
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	if(!isDeleted) {
		Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	}
	
	duplidatedTestCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName + " (1)", Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	Page.nav(TestCaseService).deleteTestCase(testProjectId, duplidatedTestCaseId)
}