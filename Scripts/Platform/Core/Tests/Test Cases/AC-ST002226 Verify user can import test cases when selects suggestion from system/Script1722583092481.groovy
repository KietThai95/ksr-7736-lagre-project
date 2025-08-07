import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.ImportTestCasesPopup
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
import katalon.services.platform.tests.TestFolderService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole("Owner")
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

'Click Katalon Cloud > Import Test Case via CSV folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(testFolderName)

'Click on the CREATE button > Import Test Cases'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Import Test Cases")

'Upload csv file'
Page.nav(ImportTestCasesPopup).uploadCSV()

'Select Advanced Configuration'
'Delimiter = , and File Encoding = UTF-8'
Page.nav(ImportTestCasesPopup).clickDelimiter().selectOption(',')
							  .clickFileEnconding().selectOption('UTF-8')

'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Click on Duplicate test cases tab > select Keep all and add the suffix.'
Page.nav(ImportTestCasesPopup)
	.clickPreviewSubTab("Duplicated test cases")
	.selectRadioOption("Keep all and add the suffix.")
	
'Click on Special characters tab > select Keep all and add the suffix.'
Page.nav(ImportTestCasesPopup)
	.clickPreviewSubTab("Special characters")
	.selectRadioOption("Replace with underscore (_).")
	
'Click on Import button'
Page.nav(ImportTestCasesPopup).clickImportButton()

'Click on View button'
Page.nav(ImportTestCasesPopup).clickViewButton()

'Validation point'
'Redirect to imported test case path'
'The Duplicate test cases should be added suffix (e.g Test Case -> Test Case (1))'
'The test cases having special characters should be replace with underscore(_) (e.g l@gin -> l_gin)'
Page.nav(TestCasesPage).verifyTestCaseVisible("Verify Home Page")
					   .verifyTestCaseVisible("Verify Home Page (1)")
					   .verifyTestCaseVisible("Verify Resources Page _")
					   .verifyTestCaseVisible("Verify Tests Page")
					   .verifyTestCaseVisible("Verify Planning Page")
					   .verifyTestCaseVisible("Verify Logout successfully")
					   .verifyTestCaseVisible("Verify Login successfully")

@SetUp
def setUp() {
	'Find a user to login'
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
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	testFolderName = "Folder AC-ST002226"
						
	'Create test folder to import test cases'
	def body = [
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
		
	'Create test case for precondition'
	body = [
		"name": "Verify Home Page",
		"path": "Test Cases/$testFolderName",
		"testProject": [
			"id": testProjectId
		],
		"project": [
			"id": user.projectId
		]
	]
				
	Page.nav(TestCaseService).create(body)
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