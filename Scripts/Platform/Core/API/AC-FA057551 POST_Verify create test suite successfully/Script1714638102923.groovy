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
	
def body = [
    [
        "testProjectId": testProjectId,
        "testEntities": [
            [
                "action": "CREATE",
                "resource": "TEST_SUITE",
                "data": [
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
            ]
        ]
    ]
]
	
'Verify the create test suite API response with status code 200 and contains enough param'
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
	.verifyResponseBodyContentContains("\"name\":\"$testSuiteName\"")

@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
		
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	testSuiteName = "Test Suite - " + new DateTimeUtility().getCurrentDateTime()
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, testProjectId, Long.parseLong(user.projectId))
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
		
	String testSuiteId = Page.nav(SearchService).searchTestSuiteByName(testSuiteName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestSuiteService).deleteTestSuite(testProjectId, testSuiteId)
}