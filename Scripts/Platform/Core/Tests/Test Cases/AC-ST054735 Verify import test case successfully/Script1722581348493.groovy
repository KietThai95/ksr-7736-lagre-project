import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestDataReader
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.ImportTestCasesPopup
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService

'Pre-condition: Get value from CSV file to compare'
def testCaseData = Page.nav(TestDataReader)
	.getTestDataReader("Platform/Tests/Test Cases/AC-ST054735")
	.withConditionNotEqual(["Test Case Name": ""])
	.getAll()

'Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click Folder to Import Test Cases'
Page.nav(TestCasesPage).clickSubFolderInTreeView(testFolderName)

'Click on the CREATE button > Import Test Cases'
Page.nav(TestCasesPage).clickCreateButton()
	
Page.nav(DropdownList).clickItem("Import Test Cases")

'Upload csv file'
Page.nav(ImportTestCasesPopup).uploadCSV().clickNextButton()

'Field mapping'
'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Value mapping'
'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Preview'
'Click on Duplicated test cases tab > Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickPreviewSubTab('Invalid status')
	.clickImportButton()

'Wait for Import process completes'
Page.nav(ImportTestCasesPopup).waitForImportProcessCompleted()

'Verify'
'- Number of imported test cases are correct'
Page.nav(ImportTestCasesPopup).verifyNumberOfImportedTestCases(testCaseData.size())

'Click View button'
Page.nav(ImportTestCasesPopup).clickViewButton()

'Verify'
'- All test cases are imported successfully'
for (testCase in testCaseData) {
	String testCaseName = testCase.get("Test Case Name").replaceAll("[^A-Za-z0-9(),\\.\\-_\\s]+", "_")
	String testCaseStatus = testCase.get("Status")
	Page.nav(TestCasesPage)
		.verifyTestCaseStatusVisible(testCaseName, testCaseStatus.compareTo("") == 0 ? TestCaseStatus.PUBLISHED.toString() : testCaseStatus)
		.verifyTestCaseAuthorVisible(testCaseName, author)
		.verifyTestCaseTypeVisible(testCaseName, "MANUAL")
}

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
	
	testFolderName = "Folder AC-ST054735"
	testProjectId = Page.nav(SearchService)
		.searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
						
	'Create test folder to import test cases'
	body = [
		[
			"testProjectId": testProjectId,
			"testEntities": [
				[
					"action": "CREATE",
					"resource": "TEST_FOLDER",
					"data": [
						"path": "Test Cases/$testFolderName"
					]
				]
			]
		]
	]
	Page.nav(TestFolderService).create(body)
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Platform General")
		.getFirst()
		
	testFolderId = Page.nav(SearchService)
		.searchTestFolderByName(testFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	'Delete test folder'
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
}