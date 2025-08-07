import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.plans.PlansService
import katalon.services.platform.reports.DefectService
import katalon.services.platform.tests.TestCaseService

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'Link defect to test result'
def payload = [
	"issueId": "$reqIssueId",
	"objectType": "EXECUTION_TEST_RESULT",
	"testResultId": testResultId
]

'Verify that API responses with status code 200'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/tm/defects/link")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(payload)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyPropertyValue("issueId", reqIssueId)

externalIssues = Page.nav(SearchService)
	.searchExecutionTestResultById(testResultId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].externalIssues

'Verify that defect is linked'
assert externalIssues.any{ it -> it.id == reqExternalIssueId }

'Unlink defect'
payload = [
	"externalIssueId": reqExternalIssueId,
	"testResultId": testResultId
]

'Verify that API responses with status code 204'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/tm/defects/link")
	.setBearerAuthorizationHeader()
	.setHeaders(GlobalVariable.requestHeader)
	.setPayLoad(payload)
	.sendDeleteRequest()
	.verifyStatusCode(200)
	
externalIssues = Page.nav(SearchService)
	.searchExecutionTestResultById(testResultId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].externalIssues

'Verify that defect is unlinked'
assert !externalIssues.any{ it -> it.id == reqExternalIssueId }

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
	
	'Search test result'
	def testResult = Page.nav(SearchService).searchExecutionTestResult(Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testResultId = testResult.id
		
	'Get defect'
	def defect = Page.nav(PlansService)
		.getDefectsOfJira()
		.parseResponseBodyToJsonObject()[0]
	
	reqExternalIssueId = defect.id
	reqIssueId = defect.issueId
}

@TearDown
def tearDown() {
	Page.nav(DefectService).removeDefectLink(Long.parseLong(reqExternalIssueId), testResultId)
}