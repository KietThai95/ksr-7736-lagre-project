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
	
'Get test case id of manual test case'
Long manualTestCaseId = Page.nav(SearchService).searchTestCaseByName(manualTestCaseName, testProjectId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].id
	
'Verify that API responses with status code 200'
def body = [
    [
        "testProjectId": testProjectId,
        "testEntities": [
            [
                "action": "CREATE",
                "resource": "TEST_CASE",
                "data": [
                    "name": automatedTestCaseName,
                    "path": testCasePath,
                    "description": "",
                    "preCondition": "",
                    "testType": "AUTOMATED",
                    "linkedTestCaseId": manualTestCaseId,
                ]
            ]
        ]
    ]
]

Long automatedTestCaseId = Page.nav(TestCaseService)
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
	.verifyPropertyValue("[0].testEntities[0].data.linkedTestCaseId", "$manualTestCaseId")
	.verifyPropertyValue("[0].testEntities[0].data.name", automatedTestCaseName)
	.verifyPropertyValue("[0].testEntities[0].data.path", testCasePath)
	.parseResponseBodyToJsonObject()[0].testEntities[0].data.id
	
'Verify linked test case id from manual test case'
Page.nav(TestCaseService).getLinkedTestCase(manualTestCaseId)
	.verifyPropertyValue("[0].id", automatedTestCaseId)
	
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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create manual Test case'
	manualTestCaseName = "Manual Test Case 054728 - " + new DateTimeUtility().getCurrentDateTime()
	
	def manualTestCase = [
        "name": manualTestCaseName,
        "path": testCasePath,
        "description": "",
        "preCondition": "",
        "testType": "MANUAL"
    ]
	
	Page.nav(TestCaseService).createTestCase(testProjectId, manualTestCase)
	
	automatedTestCaseName = "Automated Test Case 054728 - " + new DateTimeUtility().getCurrentDateTime()
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	'Delete automated test case'
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName(automatedTestCaseName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	
	'Delete manual test case'
	testCaseId = Page.nav(SearchService).searchTestCaseByName(manualTestCaseName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}