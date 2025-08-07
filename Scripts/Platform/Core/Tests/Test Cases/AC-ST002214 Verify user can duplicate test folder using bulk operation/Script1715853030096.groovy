import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService
import katalon.utilities.DateTimeUtility

'Login to get the token'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()
	
'Valid login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'First duplication'
'Hover test folder -> Click test folder checkboxes -> Duplicate option'
Page.nav(TestCasesPage)
	.hoverTestFolder(firstTestFolderName)
	.clickTestFolderCheckBox(firstTestFolderName)
	.hoverTestFolder(secondTestFolderName)
	.clickTestFolderCheckBox(secondTestFolderName)
	.selectBulkOperationOption("Duplicate")
		
'Verify'
'Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully duplicated 2 Test Folders.")

'Verify'
'Test folders are duplicated'
Page.nav(TestCasesPage)
	.verifyTestFolderVisible(firstTestFolderName + " (1)")
	.verifyTestFolderVisible(secondTestFolderName + " (1)")

'Second duplication'
'Hover test folder -> Click test folder checkboxes -> Duplicate option'
	Page.nav(TestCasesPage)
		.hoverTestFolder(firstTestFolderName)
		.clickTestFolderCheckBox(firstTestFolderName)
		.hoverTestFolder(secondTestFolderName)
		.clickTestFolderCheckBox(secondTestFolderName)
		.selectBulkOperationOption("Duplicate")
		
'Verify'
'Test folders are duplicated'
Page.nav(TestCasesPage)
	.verifyTestFolderVisible(firstTestFolderName + " (2)")
	.verifyTestFolderVisible(secondTestFolderName + " (2)")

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
	
	firstTestFolderName = "Test Folder AC-ST002214" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	secondTestFolderName = "Test Folder AC-ST002214" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
						.parseResponseBodyToJsonObject()
						.content[0].id
						
	'Create 2 test folders to duplicate'
	body = [
		[
			"testProjectId": testProjectId,
			"testEntities": [
				[
					"action": "CREATE",
					"resource": "TEST_FOLDER",
					"data": [
						"path": "Test Cases/$firstTestFolderName"
					]
				]
			]
		]
	]
	Page.nav(TestFolderService).create(body)
	
	body = [
		[
			"testProjectId": testProjectId,
			"testEntities": [
				[
					"action": "CREATE",
					"resource": "TEST_FOLDER",
					"data": [
						"path": "Test Cases/$secondTestFolderName"
					]
				]
			]
		]
	]
	Page.nav(TestFolderService).create(body)
	
	firstTestFolderId = Page.nav(SearchService).searchTestFolderByName(firstTestFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	secondTestFolderId = Page.nav(SearchService).searchTestFolderByName(secondTestFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject("Platform General")
		.getFirst()
		
	'Search and delete test folders after execute test'
	Page.nav(TestFolderService)
		.deleteTestFolder(testProjectId, firstTestFolderId)
		.deleteTestFolder(testProjectId, secondTestFolderId)
	
	testFolderId = Page.nav(SearchService).searchTestFolderByName(firstTestFolderName + " (1)", testProjectId, Long.parseLong(user.projectId))
										  .parseResponseBodyToJsonObject()
										  .content[0].id
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)

	testFolderId = Page.nav(SearchService).searchTestFolderByName(secondTestFolderName + " (1)", testProjectId, Long.parseLong(user.projectId))
										  .parseResponseBodyToJsonObject()
										  .content[0].id
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
	
	testFolderId = Page.nav(SearchService).searchTestFolderByName(firstTestFolderName + " (2)", testProjectId, Long.parseLong(user.projectId))
										  .parseResponseBodyToJsonObject()
										  .content[0].id
    Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)

	testFolderId = Page.nav(SearchService).searchTestFolderByName(secondTestFolderName + " (2)", testProjectId, Long.parseLong(user.projectId))
										  .parseResponseBodyToJsonObject()
										  .content[0].id
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
}