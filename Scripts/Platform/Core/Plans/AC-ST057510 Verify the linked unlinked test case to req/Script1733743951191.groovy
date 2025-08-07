import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.RequirementDetailPage
import katalon.pages.platform.tests.TestCaseDetailPage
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

'Navigate to Test Cases tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/tests/test-cases/${testCaseId}"
Page.nav(TestCaseDetailPage).navigateToUrl(url)

'Click Linkage tab'
Page.nav(TestCaseDetailPage).clickLinkagesTab()
	
List<String> reqsInTableSelectedList = ["${reqObj[0].sourceId} ${reqObj[0].summary}", "${reqObj[1].sourceId} ${reqObj[1].summary}"]
List<String> reqsInDiagramList = [reqObj[0].summary, reqObj[1].summary]

'Select test case to requirement'
Page.nav(TestCaseDetailPage).clickLinkRequirementBtn()
	.linkRequirement(reqsInDiagramList)
	.verifySelectedReqList(reqsInTableSelectedList)
	.clickLinkBtn()
	.verifySelectedReqInDiagram(reqsInDiagramList)
	.navigateToReqDetail(reqsInDiagramList[0])
	.switchTab(1)
	
String urlReq = Page.nav(RequirementDetailPage).getReqUrl()

'Verify the name of test case is displayed on requiremnent details page'
Page.nav(RequirementDetailPage).verifyTestCaseIsLinked(testCaseName)
	.clickTestCase(testCaseName)

'Navigate to the testcase detail page'
Page.nav(TestCaseDetailPage).clickLinkagesTab()
	.unlinkRequirement(reqsInDiagramList)
	.verifyUnlinkReqInDiagram(reqsInDiagramList)
	.navigateToUrl(urlReq)

'Verify test cases do not display in the requirement detail page'
Page.nav(RequirementDetailPage).verifyTestCaseIsUnLinked(testCaseName)
	
@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject("Platform General")
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	testCaseName = "Test Case - " + new DateTimeUtility().getCurrentDateTime() 
	
	repoId = Page.nav(SearchService).searchTestProjectByName(repoName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create Test case to delete'
	def body = [
		"name": testCaseName,
		"path": "Test Cases",
		"description": "",
		"preCondition": ""
	]
	
	testCaseId = Page.nav(TestCaseService).createTestCase(repoId, body).parseResponseBodyToJsonObject()[0].testEntities[0].data.id
	
	reqObj = Page.nav(PlansService).getRequirements()
		.parseResponseBodyToJsonObject()
}

@TearDown
def tearDown() {
	Page.nav(TestCaseService).deleteTestCase(repoId, testCaseId)
}