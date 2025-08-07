import com.kms.katalon.core.annotation.SetUp

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.FileService
import katalon.services.platform.tests.TestCaseService

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
'Get test case id of automated test case'
def body = [
	"filePath": filePath,
	"testCasePath": "Test Cases",
	"testProjectId": testProjectId,
	"mappingStrategy": [
		"fieldMappings": [
			[
				"field": "name",
				"mappedField": "Test Case Name"
			],
			[
				"field": "description",
				"mappedField": "Description"
			],
			[
				"field": "preCondition",
				"mappedField": "Precondition"
			],
			[
				"field": "stepDescription",
				"mappedField": "Step Description"
			],
			[
				"field": "expectedResult",
				"mappedField": "Expected Result"
			],
			[
				"field": "testData",
				"mappedField": "Test data"
			],
			[
				"field": "status",
				"mappedField": "Status"
			]
		],
		"valueMappings": [
			[
				"field": "status",
				"values":
				[
					[
						"value": "DRAFT",
						"mappedValue": ["DRAFT"]
					],
					[
						"value": "INACTIVE",
						"mappedValue": ["INACTIVE"]
					],
					[
						"value": "READY_TO_REVIEW",
						"mappedValue": ["READY TO REVIEW"]
					],
					[
						"value": "IN_REVIEW",
						"mappedValue": ["IN REVIEW"]
					],
					[
						"value": "PUBLISHED",
						"mappedValue": ["PUBLISHED"]
					]
				],
				"defaultValue": "DRAFT"
			]
		]
	],
	"fileSettings": [
		"fileExtension": ".csv",
		"delimitor": ",",
		"encoding": "UTF-8"
	],
	"dryRun": false,
	"ignoreDuplicate": true,
	"ignoreSpecialCharacters": true
]
	
'Verify that API responses with status code 200'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/test-cases/import")
	.setJsonContentTypeHeader()
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	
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
	
	testProjectId = Page.nav(SearchService)
		.searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
						
	def fileServiceResponseObject = Page.nav(FileService)
		.getFilePath(user.projectId)
		.parseResponseBodyToJsonObject()
	
	filePath = fileServiceResponseObject.path
		
	Page.nav(FileService).uploadFileFromUrl(fileServiceResponseObject.uploadUrl)
}