import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginManualTestService
import katalon.services.platform.manualtest.TestCaseService
import katalon.utilities.DateTimeUtility
						
'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'User login to Manual Test Service'
Page.nav(LoginManualTestService).loginWithOpenId(user.grantType, user.email, user.clientId, user.scope, user.pwd).getToken()

@com.kms.katalon.core.annotation.SetUp
def setUp() {
			unique = new DateTimeUtility().getCurrentDateTime()
			testRunName = "Test Run - ${unique}"
		}
		
def bodyCreateExe = [
  "environments": [
    [
      "osName": "windows",
      "osVersion": "10",
      "browserName": "chrome",
      "browserVersion": "128"
    ]
  ],
  "testSuiteIds": [
    410261
  ],
  "name": testRunName
]

'Users create execution'
Page.nav(TestCaseService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/manual-test/executions")
					.setBearerAuthorizationHeader()
					.setHeader("x-account-id", user.accountUUID)
					.setHeader("x-project-id", user.projectId)
					.setHeader("x-organization-id", user.orgId)
					.setJsonContentTypeHeader()
					.setPayLoad(bodyCreateExe)
					.sendPostRequest()
					.verifyStatusCode(201)
					.verifyResponseBodyContentContainsProperties(["executionId", "environments"])

manualExecutionId = Page.nav(TestCaseService).parseResponseBodyToJsonObject().executionId
manualEnvironmentId = Page.nav(TestCaseService).parseResponseBodyToJsonObject().environments[0].id

def bodyCreateExeResult = [
	"testCaseResults": [
		[
			"testSuiteName": "Manual Regression Test Suite",
            "testSuiteId": 410261,
            "testSuiteTestProjectId": 33561,
            "testCaseId": 274054,
            "testCaseName": "MC001 - Verify payment method - 1723543906038",
			"environmentId": manualEnvironmentId,
			"testCaseResult": "PASSED",
			"testCasePath": "Test Cases",
			"testSuitePath": "Test Suites"
		]
	]
]

'Verify users can create manual execution result successful'
Page.nav(TestCaseService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/manual-test/executions/${manualExecutionId}/results")
					.setBearerAuthorizationHeader()
					.setHeader("x-account-id", user.accountUUID)
					.setHeader("x-project-id", user.projectId)
					.setHeader("x-organization-id", user.orgId)
					.setJsonContentTypeHeader()
					.setPayLoad(bodyCreateExeResult)
					.sendPostRequest()
					.verifyStatusCode(201)