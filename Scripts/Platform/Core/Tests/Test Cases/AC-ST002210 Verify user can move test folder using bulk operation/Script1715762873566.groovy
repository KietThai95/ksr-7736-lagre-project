import org.apache.commons.lang.RandomStringUtils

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

'Hover test folder -> Click Kebab menu icon -> Move option'
Page.nav(TestCasesPage)
	.hoverTestFolder(firstTestFolderName)
	.clickTestFolderCheckBox(firstTestFolderName)
	.hoverTestFolder(secondTestFolderName)
	.clickTestFolderCheckBox(secondTestFolderName)
	.selectBulkOperationOption("Move to")
	
'Select new folder'
Page.nav(MoveToPopUp)
	.selectNewFolder(destinationFolderName)
	
'Click on Move button'
Page.nav(MoveToPopUp)
	.clickMoveBtn()
	
'Verify'
'Show toast message.'
Page.nav(ToastMessage).verifyMessage("Successfully moved 2 selected Test Folders.")

'Verify'
'Test folder is moved to destination folder'
Page.nav(TestCasesPage)
	.verifyItemInTreeViewSelected(destinationFolderName)
	.verifyTestFolderVisible(firstTestFolderName)
	.verifyTestFolderVisible(secondTestFolderName)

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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
										   .parseResponseBodyToJsonObject()
										   .content[0].id
	firstTestFolderName = "AC-ST002210" + RandomStringUtils.randomAlphabetic(5)  + new DateTimeUtility().getCurrentDateTime()
	secondTestFolderName = "AC-ST002210" + RandomStringUtils.randomAlphabetic(5)  + new DateTimeUtility().getCurrentDateTime()
	destinationFolderName = "destinationFolder" + " " + new DateTimeUtility().getCurrentDateTime()
	'Create test folder to move'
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
	'Create destination test folder to move'
	body = [
		[
			"testProjectId": testProjectId,
			"testEntities": [
				[
					"action": "CREATE",
					"resource": "TEST_FOLDER",
					"data": [
						"path": "Test Cases/$destinationFolderName"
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
		.inProject("Platform General")
		.getFirst()
		
	'Search test project'
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
	
	'Search test folder id'
	Long firstTestFolderId = Page.nav(SearchService).searchTestFolderByName(firstTestFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	Long secondTestFolderId = Page.nav(SearchService).searchTestFolderByName(secondTestFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search destination folder id'
	Long destinationTestFolderId = Page.nav(SearchService).searchTestFolderByName(destinationFolderName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Delete test folder after test'
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, firstTestFolderId)
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, secondTestFolderId)
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, destinationTestFolderId)
}