import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.MoveToPopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.services.platform.tests.TestFolderService
import katalon.utilities.DateTimeUtility

'Login to get the token'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
'Valid login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'Hover test case -> Click Kebab menu icon -> Move to option'
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName)
	.clickTestCaseCheckBox(testCaseName)
	.clickTestCaseCheckBox(deletedTestCaseName)
	.selectBulkOperationOption("Move to")
	
'Select Folder -> Click Move button'
Page.nav(MoveToPopUp).selectNewFolder(testFolderName).clickMoveBtn()

'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully moved 2 selected Test Cases.")

isMoved = true

'Verify'
'- Test case is displayed'
Page.nav(TestCasesPage)
	.verifyTestCaseVisible(testCaseName)
	.verifyTestCaseVisible(deletedTestCaseName)
	
'Use API to delete test case before perform delete action'
Page.nav(TestCaseService).deleteTestCase(testProjectId, deletedTestCaseId)

'Hover test case -> Click Kebab menu icon -> Move option'
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName)
	.clickTestCaseCheckBox(testCaseName)
	.clickTestCaseCheckBox(deletedTestCaseName)
	.selectBulkOperationOption("Move to")
	
'Verify'
'- Error message is displayed'
Page.nav(MoveToPopUp).verifyErrorMessage("Test case has been deleted since you last took action. Please reload the page and try again.")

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
		
	'Create 3 Test cases to move'
	String date = new DateTimeUtility().getCurrentDateTime()
	testCaseName = "Test Case AC-ST054714 - " + date
	deletedTestCaseName = "Deleted AC-ST054714 - " + date
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	def body = [
		"name": testCaseName,
		"path": "Test Cases/$folderName",
		"testProject": [
			"id": testProjectId
		],
		"project": [
			"id": user.projectId
		]
	]
	
	Page.nav(TestCaseService).create(body)
	
	body.name = deletedTestCaseName
	Page.nav(TestCaseService).create(body)
	
	deletedTestCaseId = Page.nav(SearchService).searchTestCaseByName(deletedTestCaseName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create test folder to move'
	testFolderName = "AC-ST054714 " + new DateTimeUtility().getCurrentDateTime()
	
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
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	'Delete test folder'
	Long testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
	
	'Delete 2 test cases if they are not deleted'
	if(!isMoved) {
		testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, Long.parseLong(user.projectId))
			.parseResponseBodyToJsonObject()
			.content[0].id
			
		Page.nav(TestCaseService).deleteTestCase(testProjectId, deletedTestCaseId)
		Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
	}
}