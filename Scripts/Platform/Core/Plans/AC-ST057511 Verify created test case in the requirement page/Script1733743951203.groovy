import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.RequirementDetailPage
import katalon.pages.platform.tests.CreateTestCasePopUp
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.plans.PlansService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)

'Navigate to Test Requirement Detail Page tab'
Integer currentNumTCs = Page.nav(RequirementDetailPage).navigateToReqDetailPage(user.projectId, reqId.toString()).getCurrentNumTCs()
Page.nav(RequirementDetailPage).clickCreateTestCase()

'Input Test Case Name(require) > Input Description > Input Precondition'
Page.nav(CreateTestCasePopUp).inputTestCaseName(testCaseName)
							 .inputContentOfTestCase(description, precondition)

'Click Create button'
Page.nav(CreateTestCasePopUp).clickCreateButton()

'Get test case Id'
Long repoId = Page.nav(SearchService).searchTestProjectByName("Katalon Cloud", Long.parseLong(user.projectId))
	 .parseResponseBodyToJsonObject()
	 .content[0].id

testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, repoId, Long.parseLong(user.projectId))
	.parseResponseBodyToJsonObject()
	.content[0].id

'Verify the name of test case, number of test cases is displayed on requiremnent details page'	
Page.nav(RequirementDetailPage).verifyTestCaseIsLinked(testCaseName)
	.verifyNumOfTestCases(currentNumTCs + 1)
		
'Updated test case value'
String updatedSuffix = new DateTimeUtility().getCurrentDateTime()
newTestCaseName = "Test Case " + updatedSuffix
newStatus = TestCaseStatus.PUBLISHED.toString()

testCase = [
	"id": testCaseId,
	"name": newTestCaseName,
	"status": newStatus,
	"path": "Test Cases"
]

'Edit the test case name, update the status'
Page.nav(TestCaseService)
	.renameTestCase(repoId, testCase)
	.updateStatus(repoId, testCase)

'Back to Requiment detail page to verify the updated information'

Page.nav(RequirementDetailPage).refreshPage()
	.verifyTestCaseName(newTestCaseName)
	.verifyTestCaseStatus(newTestCaseName, newStatus)
	
@SetUp
def setUp() {	
	'Pre-condition: Find a user to log in'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
	
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
			
	Page.nav(UserService).getRequestHeader(user.projectId)

	testCaseName = "Test Case - " + new DateTimeUtility().getCurrentDateTime()
	
	reqId = Page.nav(PlansService).getRequirements()
		.parseResponseBodyToJsonObject()[0]
		.id
}

@TearDown
def tearDown() {
	Page.nav(TestCaseService).deleteTestCase(repoId, testCaseId)
}