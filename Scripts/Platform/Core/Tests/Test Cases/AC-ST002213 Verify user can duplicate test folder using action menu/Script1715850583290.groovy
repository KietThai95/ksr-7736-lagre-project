import org.apache.commons.lang.RandomStringUtils

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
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
'Hover test folder -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestCasesPage)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
Page.nav(DropdownList).clickItem("Duplicate")
		
'Verify'
'Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully duplicated Test Folder '$testFolderName'.")

'Second duplication'
'Hover test folder -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestCasesPage)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
Page.nav(DropdownList).clickItem("Duplicate")

'Verify'
'Test folders are duplicated'
'Duplicated Test folder number increases'
Page.nav(TestCasesPage)
	.verifyTestFolderVisible(testFolderName + " (1)")
	.verifyTestFolderVisible(testFolderName + " (2)")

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
	
	testFolderName = "Test Folder AC-ST002213" + RandomStringUtils.randomNumeric(5) + " " + new DateTimeUtility().getCurrentDateTime()
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		                .parseResponseBodyToJsonObject()
						.content[0].id
						
	'Create test folder to duplicate'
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
		
	testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName, testProjectId, Long.parseLong(user.projectId))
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
		
	'Delete folder'
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
		
	'Search and delete first folder'
	testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName + " (1)", testProjectId, Long.parseLong(user.projectId))
											   .parseResponseBodyToJsonObject()
											   .content[0].id
											   
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
		
	'Search and delete second folder'
	testFolderId = Page.nav(SearchService).searchTestFolderByName(testFolderName + " (2)", testProjectId, Long.parseLong(user.projectId))
												.parseResponseBodyToJsonObject()
												.content[0].id
												
	Page.nav(TestFolderService).deleteTestFolder(testProjectId, testFolderId)
}