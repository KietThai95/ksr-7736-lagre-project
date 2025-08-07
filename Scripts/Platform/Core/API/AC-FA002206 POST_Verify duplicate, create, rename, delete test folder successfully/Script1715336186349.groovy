import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService

'Find a user to login'
Credential user = Page.nav(Credential)
					  .getCredentials()
					  .withRole("Owner")
					  .inProject("Platform General")
					  .getFirst()
	
'Verify the duplicate test folder API response with status code 200 and contains correct name'
def body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DUPLICATE",
				"resource": "TEST_FOLDER",
				"data": [
					"id": testFolderId,
					"name": testFolderName + " (1)"
				]
			]
		]
	]
]

Page.nav(TestFolderService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"name\":\"$testFolderName (1)\"")
isDuplicated = true
	
'Verify the create test folder API response with status code 200 and contains path'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "CREATE",
				"resource": "TEST_FOLDER",
				"data": [
					"path": path
				]
			]
		]
	]
]

Page.nav(TestFolderService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"path\":\"$path\"")
	
testFolderExists = false
	
'Verify the rename test folder API response with status code 200 and contain correct name'
String renamedTestFolderId = Page.nav(SearchService).searchTestFolderByName(newFolder, testProjectId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].id

body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "RENAME",
				"resource": "TEST_FOLDER",
				"data": [
					"id": renamedTestFolderId,
					"name": newTestFolderName
				]
			]
		]
	]
]

Page.nav(TestFolderService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"name\":\"$newTestFolderName\"")
	
'Verify the move test folder API response with status code 200 and contain correct name'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "MOVE",
				"resource": "TEST_FOLDER",
				"data": [
					"id": renamedTestFolderId,
					"path": "$path/$testFolderName (1)"
				]
			]
		]
	]
]

Page.nav(TestFolderService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	
'Verify the delete test folder API response with status code 200'
body = [
	[
		"testProjectId": testProjectId,
		"testEntities": [
			[
				"action": "DELETE",
				"resource": "TEST_FOLDER",
				"data": [
					"id": renamedTestFolderId
				]
			]
		]
	]
]

Page.nav(TestFolderService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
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
	
	newFolder = "New Folder"
		
	'Get test project Id'
		testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
											   .parseResponseBodyToJsonObject()
											   .content[0].id
	'Get test folder Id'
		testFolderId = Page.nav(TestFolderService).createTestFolder(testProjectId, ["path": "Test Cases/${testFolderName}"])
			.parseResponseBodyToJsonObject()[0].testEntities[0].data.id.toString()
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	'Clear created folder and duplicated folder'
	if(testFolderId.compareTo("") == 0) {
		testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName, testProjectId, Long.parseLong(user.projectId))
			.parseResponseBodyToJsonObject()
			.content[0].id.toString()
	}
	
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
	
	String duplidatedTestFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, duplidatedTestFolderId)
		
	if(testFolderExists) {
		String existingFolderId = Page.nav(SearchService).searchTestFolderByName(newFolder, testProjectId, Long.parseLong(user.projectId))
			.parseResponseBodyToJsonObject()
			.content[0].id
			
		Page.nav(TestFolderService).deleteTestFolder(testProjectId, existingFolderId)
	}
	
	if(!isDeleted) {
		Long renamedTestFolderId = Page.nav(SearchService).searchTestFolderByName(newTestFolderName, testProjectId, Long.parseLong(user.projectId))
			.parseResponseBodyToJsonObject()
			.content[0].id
		
		Page.nav(TestFolderService).deleteTestFolder(testProjectId, renamedTestFolderId)
	}
}