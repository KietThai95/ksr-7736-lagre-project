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
	
'Get test case id of automated test case'
String testCaseId = Page.nav(SearchService).searchTestCaseByName(automatedTestCase.name, testProjectId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].id
	
'Verify that API responses with status code 200'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v2/tm/test-cases/${manualTestCaseId}/linked-test-cases")
	.setBearerAuthorizationHeader()
	.setHeaders(
						['x-account-id': user.accountUUID,
						'x-project-id': user.projectId]
				)
	.sendGetRequest()
	.verifyStatusCode(200)
	.verifyPropertyValue("[0].id", testCaseId)
	.verifyPropertyValue("[0].name", automatedTestCase.name)
	.verifyPropertyValue("[0].path", automatedTestCase.path)
	.verifyPropertyValue("[0].description", automatedTestCase.description)
	.verifyPropertyValue("[0].preCondition", automatedTestCase.preCondition)
	.verifyPropertyValue("[0].testType", automatedTestCase.testType)
	.verifyPropertyValue("[0].status", automatedTestCase.status)
	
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
		
	'Create manual test case'
	def manualTestCase = [
		"name": "Manual Test Case 054729 - " + new DateTimeUtility().getCurrentDateTime(),
		"path": testCasePath,
		"description": "",
		"preCondition": "",
		"testType": "MANUAL"
	]
	
	manualTestCaseId = Page.nav(TestCaseService)
		.createTestCase(testProjectId, manualTestCase)
		.parseResponseBodyToJsonObject()[0].testEntities[0].data.id
	
	'Create automated test case and Link to manual test case'
	automatedTestCase = [
        "name": "Automated Test Case 054729 - " + new DateTimeUtility().getCurrentDateTime(),
        "path": testCasePath,
        "description": "",
        "preCondition": "",
        "testType": "AUTOMATED",
		"status": "PUBLISHED"
    ]
	
	Page.nav(TestCaseService).createTestCase(testProjectId, automatedTestCase, manualTestCaseId)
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
	Long testCaseId = Page.nav(SearchService).searchTestCaseByName(automatedTestCase.name, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	
	'Delete manual test case'
	Page.nav(TestCaseService).deleteTestCase(testProjectId, manualTestCaseId)
}