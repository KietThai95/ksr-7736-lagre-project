import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.tests.DeletePopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestFolderService
import katalon.utilities.DateTimeUtility

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Platform General")
	.getFirst()

Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Hover test folder -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestFolder(firstTestFolderName)
	.clickTestFolderCheckBox(firstTestFolderName)
	.hoverTestFolder(secondTestFolderName)
	.clickTestFolderCheckBox(secondTestFolderName)
	.selectBulkOperationOption("Delete")
	
'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully deleted 2 Test Folders.")

'Verify'
'Test folder is deleted'
Page.nav(TestCasesPage).verifyTestFolderNotVisible(firstTestFolderName)
					   .verifyTestFolderNotVisible(secondTestFolderName)

'Hover test folder -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.hoverTestFolder(thirdTestFolderName)
	.clickTestFolderCheckBox(thirdTestFolderName)
	.hoverTestFolder(fourthTestFolderName)
	.clickTestFolderCheckBox(fourthTestFolderName)
	.selectBulkOperationOption("Delete")
	
'Use API to delete test folder before perform delete action'
Page.nav(TestFolderService).deleteTestFolder(testProjectId, thirdTestFolderId)
						   .deleteTestFolder(testProjectId, fourthTestFolderId)
isDeleted = true

'Click Delete button'
Page.nav(DeletePopUp).clickDeleteButton()

'Verify'
'Error message is displayed'
Page.nav(DeletePopUp).verifyErrorMessage("Test folder has been deleted since you last took action. Please reload the page and try again.")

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
		
	firstTestFolderName = "Test Folder AC-ST002212" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	secondTestFolderName = "Test Folder AC-ST002212" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
										   .parseResponseBodyToJsonObject()
										   .content[0].id
		
	'Create test folder to delete'
	'First folder'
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
	
	'Second folder'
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
													 
	'Create Test folders for deleting not existent test folders'
	thirdTestFolderName = "Deleted Test Folder AC-ST002212" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	fourthTestFolderName = "Deleted Test Folder AC-ST002212" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
		body = [
			[
				"testProjectId": testProjectId,
				"testEntities": [
					[
						"action": "CREATE",
						"resource": "TEST_FOLDER",
						"data": [
							"path": "Test Cases/$thirdTestFolderName"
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
							"path": "Test Cases/$fourthTestFolderName"
						]
					]
				]
			]
		]
		Page.nav(TestFolderService).create(body)
		
		thirdTestFolderId = Page.nav(SearchService).searchTestFolderByName(thirdTestFolderName, testProjectId, Long.parseLong(user.projectId))
												   .parseResponseBodyToJsonObject()
												   .content[0].id

		fourthTestFolderId = Page.nav(SearchService).searchTestFolderByName(fourthTestFolderName, testProjectId, Long.parseLong(user.projectId))
			   										.parseResponseBodyToJsonObject()
													.content[0].id
}

@TearDown
def tearDown() {
	if(isDeleted)
		return
	
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject("Platform General")
		.getFirst()
		
	'Delete test folder after test'
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, firstTestFolderId)
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, secondTestFolderId)
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, thirdTestFolderId)
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, fourthTestFolderId)
}