import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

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
	
	def body = [
		[
			"testProjectId": GlobalVariable.testProjectId,
			"testEntities": [
				[
					"action": "CREATE",
					"resource": "TEST_CASE",
					"data": [
						"name": testCaseName,
						"path": path,
						"testType": "MANUAL"
					]
				]
			]
		]
	]
	
'Verify the create test case API response with status code 200 and contains enough param'
Page.nav(TestCaseService)
	.initRequestObject()
	.setUrl("${GlobalVariable.katalonApiUrl}/v1/tm/repositories/test-entities")
	.setBearerAuthorizationHeader()
	.setHeaders(
						['x-account-id': user.accountUUID,
						 'x-project-id': user.projectId]
				)
	.setPayLoad(body)
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContains("\"name\":\"$testCaseName\"")

@com.kms.katalon.core.annotation.SetUp
def setUp() {
			unique = new DateTimeUtility().getCurrentDateTime()
			testCaseName = "Test Case - ${unique}"
		}