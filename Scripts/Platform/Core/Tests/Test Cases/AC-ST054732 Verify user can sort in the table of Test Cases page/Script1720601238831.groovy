import org.apache.commons.lang.RandomStringUtils
import org.apache.commons.lang.math.RandomUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.utilities.DateTimeUtility

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'-- KATALON CLOUD --'
'Click Folder API'
Page.nav(TestCasesPage).clickSubFolderInTreeView("API")

'-- Sort by Name --'
'Get default list of test case name'
listOfTestCaseName = Page.nav(TestCasesPage).getListOfTestCaseName()

'Click column header: Name'
Page.nav(TestCasesPage).clickColumnHeader("Name")

'Get list of test case name'
ascList = Page.nav(TestCasesPage).getListOfTestCaseName()

'Verify'
'- List of test case is ascending'
Page.nav(TestCasesPage).verifyListOfStringAscending(ascList)

'Click column header: Name'
Page.nav(TestCasesPage).clickColumnHeader("Name")

'Get list of test case name'
descList = Page.nav(TestCasesPage).getListOfTestCaseName()

'Verify'
'- List of test case is descending'
Page.nav(TestCasesPage).verifyListOfStringDescending(descList)

'Click column header: Name'
Page.nav(TestCasesPage).clickColumnHeader("Name")

'Verify'
'- List of test case name is as same as default'
Page.nav(TestCasesPage).verifyListExactEqual(Page.nav(TestCasesPage).getListOfTestCaseName(), listOfTestCaseName)

'Get default list of test case last updated'
listOfLastUpdated = Page.nav(TestCasesPage).getListOfTestCaseLastUpdated()

'-- Sort by Last Updated --'
'Click column header: Last Updated'
Page.nav(TestCasesPage).clickColumnHeader("Last Updated")

'Get list of test case last updated'
ascList = Page.nav(TestCasesPage).getListOfTestCaseLastUpdated()

'Verify'
'- List of test case is ascending'
Page.nav(TestCasesPage).verifyListOfDateAscending(ascList)

'Click column header: Last Updated'
Page.nav(TestCasesPage).clickColumnHeader("Last Updated")

'Get list of test case last updated'
descList = Page.nav(TestCasesPage).getListOfTestCaseLastUpdated()

'Verify'
'- List of test case is descending'
Page.nav(TestCasesPage).verifyListOfDateDescending(descList)

'Click column header: Last Updated'
Page.nav(TestCasesPage).clickColumnHeader("Last Updated")

'Verify'
'- List of test case last updated is as same as default'
Page.nav(TestCasesPage).verifyListExactEqual(Page.nav(TestCasesPage).getListOfTestCaseLastUpdated(), listOfLastUpdated)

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
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	lstCreatedTestCaseId = []
	'Create manual Test case'
	for(int i = 0; i<5 ; i++) {
		def status = ['DRAFT', 'PUBLISHED', 'INACTIVE', 'READY_TO_REVIEW', 'IN_REVIEW'][RandomUtils.nextInt(5)]
		manualTestCaseName = RandomStringUtils.randomAlphabetic(4) + " - Test Case 054732 - " + new DateTimeUtility().getCurrentDateTime()
		
		def manualTestCase = [
			"name": manualTestCaseName,
			"path": testCasePath,
			"description": "",
			"preCondition": "",
			"testType": "MANUAL",
			"status": status
		]
		
		def testCaseId = Page.nav(TestCaseService)
			.createTestCase(testProjectId, manualTestCase)
			.parseResponseBodyToJsonObject()[0].testEntities[0].data.id
		
		Page.nav(TestCaseService).getTestCaseDetail(testCaseId)
		lstCreatedTestCaseId.add(testCaseId)
	}
}

@TearDown
def tearDown() {
	'Delete test case'
	for (testCaseId in lstCreatedTestCaseId) {
		Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	}
}