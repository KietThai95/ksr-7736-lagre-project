import com.kms.katalon.core.annotation.SetUp

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateTestSuitePopUp
import katalon.pages.platform.tests.TestSuiteDetailPage
import katalon.pages.platform.tests.TestSuitesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Suites tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestSuitesTab()
	.hoverExpand()
	
'Click "+ TEST SUITE" button'
Page.nav(TestSuitesPage).clickCreateTestSuite()

'Create Test Suite pop up'
'Click Folder API'
Page.nav(CreateTestSuitePopUp).clickFolder("API")

'Click Type filter > Automated'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Type")
	.selectFilterOption("Manual")
	.pressEsc()
	
'Verify'
'- Manual test suite is not displayed'
'- Clear filter button is clickable'
Page.nav(CreateTestSuitePopUp)
	.verifyAutomatedTestCaseNotVisible()
	.verifyManualTestCaseVisible()
	.verifyClearFilterBtnClickable()
	.verifyFolderVisible(folderName)

'Click Type filter > Manual'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Manual")
	.selectFilterOption("Manual")
	.selectFilterOption("Automated")
	.pressEsc()
	
'Verify'
'- Manual test suite is not displayed'
Page.nav(CreateTestSuitePopUp)
	.verifyManualTestCaseNotVisible()
	.verifyAutomatedTestCaseVisible()

'Select Author filter'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Author")
	.selectFilterOption(author)
	.pressEsc()
	
'Verify'
'- Test suite author is correct'
Page.nav(CreateTestSuitePopUp)
	.verifyTestCaseAuthorVisible(author)
	.verifyManualTestCaseNotVisible()
	
'Select Author filter'
Page.nav(CreateTestSuitePopUp)
	.clickFilter(author)
	.selectFilterOption(author)
	.selectFilterOption("Katalon")
	.pressEsc()
	
'Verify'
'- Test suite author is not displayed'
Page.nav(CreateTestSuitePopUp).verifyTestCaseAuthorNotVisible(author)
	
'Click Clear Filter button'
Page.nav(CreateTestSuitePopUp).clickClearFilterButton()

'Click Status filter > Draft'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Status")
	.selectFilterOption("Draft")
	.pressEsc()
	
'Verify'
'- All test case statuses are DRAFT'
Page.nav(CreateTestSuitePopUp).verifyAllTestCaseStatuses("DRAFT")

'Click Status filter > Published'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Draft")
	.selectFilterOption("Draft")
	.selectFilterOption("Published")
	.pressEsc()
	
'Verify'
'- All test case statuses are PUBLISHED'
Page.nav(CreateTestSuitePopUp).verifyAllTestCaseStatuses("PUBLISHED")

'Click Status filter > Ready To Review'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Published")
	.selectFilterOption("Published")
	.selectFilterOption("Ready To Review")
	.pressEsc()
	
'Verify'
'- All test case statuses are READY TO REVIEW'
Page.nav(CreateTestSuitePopUp).verifyAllTestCaseStatuses("READY TO REVIEW")

'Click Status filter > In Review'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("Ready To Review")
	.selectFilterOption("Ready To Review")
	.selectFilterOption("In Review")
	.pressEsc()
	
'Verify'
'- All test case statuses are IN REVIEW'
Page.nav(CreateTestSuitePopUp).verifyAllTestCaseStatuses("IN REVIEW")

'Click Status filter > In Active'
Page.nav(CreateTestSuitePopUp)
	.clickFilter("In Review")
	.selectFilterOption("In Review")
	.selectFilterOption("Inactive")
	.pressEsc()
	
'Verify'
'- All test case statuses are INACTIVE'
Page.nav(CreateTestSuitePopUp).verifyAllTestCaseStatuses("INACTIVE")

'Click Cancel button'
Page.nav(CreateTestSuitePopUp).clickCancelButton()

'Get first test suite name'
String testSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1)

'Click test suite name'
Page.nav(TestSuitesPage).clickTestSuiteName(testSuiteName)

'Test Suite Detail page'
'Click Add Test Case tab'
Page.nav(TestSuiteDetailPage).clickAddTestCaseTab()

'Click Folder API'
Page.nav(TestSuiteDetailPage).clickFolder("API")

'Click Type filter > Automated'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Type")
	.selectFilterOption("Manual")
	.pressEsc()
	
'Verify'
'- Manual test suite is not displayed'
'- Clear filter button is clickable'
Page.nav(TestSuiteDetailPage)
	.verifyAutomatedTestCaseNotVisible()
	.verifyManualTestCaseVisible()
	.verifyClearFilterBtnClickable()
	.verifyFolderVisible(folderName)

'Click Type filter > Manual'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Manual")
	.selectFilterOption("Manual")
	.selectFilterOption("Automated")
	.pressEsc()
	
'Verify'
'- Manual test suite is not displayed'
Page.nav(TestSuiteDetailPage)
	.verifyManualTestCaseNotVisible()
	.verifyAutomatedTestCaseVisible()

'Select Author filter'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Author")
	.selectFilterOption(author)
	.pressEsc()
	
'Verify'
'- Test suite author is correct'
Page.nav(TestSuiteDetailPage)
	.verifyTestCaseAuthorVisible(author)
	.verifyManualTestCaseNotVisible()
	
'Select Author filter'
Page.nav(TestSuiteDetailPage)
	.clickFilter(author)
	.selectFilterOption(author)
	.selectFilterOption("Katalon")
	.pressEsc()
	
'Verify'
'- Test suite author is not displayed'
Page.nav(TestSuiteDetailPage).verifyTestCaseAuthorNotVisible(author)
	
'Click Clear Filter button'
Page.nav(TestSuiteDetailPage).clickClearFilterButton()

'Click Status filter > Draft'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Status")
	.selectFilterOption("Draft")
	.pressEsc()
	
'Verify'
'- All test case statuses are DRAFT'
Page.nav(TestSuiteDetailPage).verifyAllTestCaseStatuses("DRAFT")

'Click Status filter > Published'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Draft")
	.selectFilterOption("Draft")
	.selectFilterOption("Published")
	.pressEsc()
	
'Verify'
'- All test case statuses are PUBLISHED'
Page.nav(TestSuiteDetailPage).verifyAllTestCaseStatuses("PUBLISHED")

'Click Status filter > Ready To Review'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Published")
	.selectFilterOption("Published")
	.selectFilterOption("Ready To Review")
	.pressEsc()
	
'Verify'
'- All test case statuses are READY TO REVIEW'
Page.nav(TestSuiteDetailPage).verifyAllTestCaseStatuses("READY TO REVIEW")

'Click Status filter > In Review'
Page.nav(TestSuiteDetailPage)
	.clickFilter("Ready To Review")
	.selectFilterOption("Ready To Review")
	.selectFilterOption("In Review")
	.pressEsc()
	
'Verify'
'- All test case statuses are IN REVIEW'
Page.nav(TestSuiteDetailPage).verifyAllTestCaseStatuses("IN REVIEW")

'Click Status filter > In Active'
Page.nav(TestSuiteDetailPage)
	.clickFilter("In Review")
	.selectFilterOption("In Review")
	.selectFilterOption("Inactive")
	.pressEsc()
	
'Verify'
'- All test case statuses are INACTIVE'
Page.nav(TestSuiteDetailPage).verifyAllTestCaseStatuses("INACTIVE")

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
		
	'Search Test project Katalon Cloud'
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	'Search Test Folder API'
	Long testFolderId = Page.nav(SearchService).searchTestFolderByName("API", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	'Get name of folder inside folder API'
	folderName = Page.nav(SearchService).searchTestFolderInsideFolder(testFolderId, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].name
}