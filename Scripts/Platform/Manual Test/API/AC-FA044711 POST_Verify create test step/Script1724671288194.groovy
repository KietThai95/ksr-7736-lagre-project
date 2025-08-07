import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestCase
import katalon.services.common.LoginService
import katalon.services.platform.manualtest.TestCaseService

'Pre-condition: Find test case with name'
TestCase testcase = Page.nav(TestCase)
	.getTestCases()
	.withTSCName("Verify Generate Steps for Existing Test Case")
	.getFirst()
		
'Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Manual Test")
						.getFirst()
						
'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()
						
'Verify create manual test step'
Page.nav(TestCaseService).initRequestObject()
					.setUrl("${GlobalVariable.katalonApiUrl}/v2/authoring/test-cases/${testcase.tscId}/manual/test-steps")
					.setBearerAuthorizationHeader()
					.setHeader("x-account-id", user.accountUUID)
					.setHeader("x-organization-id", user.orgId)
					.setHeader("x-project-id", user.projectId)
					.setJsonContentTypeHeader()
					.sendPostRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["version", "steps", "expected_result",  "metadata", "name", "data"])
					