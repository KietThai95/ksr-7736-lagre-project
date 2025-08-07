import static com.kms.katalon.core.model.FailureHandling.CONTINUE_ON_FAILURE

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

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click Katalon Cloud > Folder to Import Test Cases'
Page.nav(TestCasesPage).clickSubFolderInTreeView("Import Test Case via CSV")

'Click on the CREATE button > Import Test Cases'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Import Test Cases")

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Upload csv file'
Page.nav(ImportTestCasesPopup).uploadCSV()

'Field Mapping'
'Click on next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Value Mapping'
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput()
	.selectOption("Status")
	.clickNextButton()
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

"""Click "Dont't map this field" option for DRAFT"""
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput(TestCaseStatus.DRAFT.toString())
	.clickDontMapThisField()
	.pressEsc()
	.clickNextButton()
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Select option Draft for Draft input'
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput(TestCaseStatus.DRAFT.toString())
	.clickDontMapThisField()
	.selectOption(TestCaseStatus.DRAFT.toString())
	.pressEsc()
	.clickNextButton()

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)
		
'Click on Duplicated test cases tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Duplicated test cases')
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)
	
'Click on Special characters tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Special characters')
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)
	
'Click on Invalid status tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Invalid status')
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)
	
'Back to Field Mapping step'
"""Click "Don't map this field" on Status input """
Page.nav(ImportTestCasesPopup)
	.clickPreviousButton()
	.clickPreviousButton()
	.clickStatusInput()
	.clickDontMapThisField()
	.clickNextButton()
	
'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Click Next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Click on Duplicated test cases tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Duplicated test cases')

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Click on Special characters tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Special characters')

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

'Click on First test case preview tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('First test case preview')

'Check accessibility testing'
Page.nav(ImportTestCasesPopup).checkAccessibility(CONTINUE_ON_FAILURE)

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
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create test case for precondition'
	def body = [
					"name": "Verify Home Page",
					"path": path,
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
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
		
	Long testProjectId = Page.nav(SearchService).searchTestProjectByName(testProjectName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Search and delete test cases'
	def testCaseId = Page.nav(SearchService).searchTestCaseByName("Verify Home Page", testProjectId, Long.parseLong(user.projectId))
						 .parseResponseBodyToJsonObject()
						 .content[0].id
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
}