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
import katalon.pages.platform.tests.DuplicateTestCasePopUp
import katalon.pages.platform.tests.GitHubPage
import katalon.pages.platform.tests.TestCasesPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.tests.TestCaseService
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
	
'Select the Repository'
Page.nav(TestCasesPage).clickRepository(repositoryName)

'Click folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'First duplication'
'Hover test case -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestCasesPage)
	.searchTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Duplicate")

'Input commit message'
Page.nav(TestCasesPage).inputCommitMessage("Duplicate Test Case $unique")

'Click on duplicate button'
Page.nav(DuplicateTestCasePopUp).clickDuplicateBtn()
	
'Verify'
'- Toast message is displayed'
Page.nav(ToastMessage).verifyMessage("Successfully duplicated Test Case '$testCaseName'.")

'Second duplication'
'Hover test case -> Click Kebab menu icon -> Duplicate option'
Page.nav(TestCasesPage)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Duplicate")

'Input commit message'
Page.nav(TestCasesPage).inputCommitMessage("Duplicate Test Case $unique")
String gitMsg = Page.nav(TestCasesPage).getCommitMsg()

'Click on duplicate button'
Page.nav(DuplicateTestCasePopUp).clickDuplicateBtn()
	
'Verify'
'- Test cases are duplicated'
'- Duplicated Test case number increases'
Page.nav(TestCasesPage)
	.verifyTestCaseVisible(testCaseName + " (1)")
	.verifyTestCaseVisible(testCaseName + " (2)")
	
Page.nav(GitHubPage).navigateToGit(gitUrl)
	.verifyCRUDTestCaseCommit(gitMsg)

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
	unique = new DateTimeUtility().getCurrentDateTime() 
		
	testProjectId = Page.nav(SearchService).searchTestProjectByName(repositoryName, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Create Test case to duplicate'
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
		
	testCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName, testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
}

@TearDown
def tearDown() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	Page.nav(TestCaseService).deleteTestCase(testProjectId, testCaseId)
		
	'Search test cases'
	firstTestCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName + " (1)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	secondTestCaseId = Page.nav(SearchService).searchTestCaseByName(testCaseName + " (2)", testProjectId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].id
		
	'Delete test cases'
	Page.nav(TestCaseService)
		.deleteTestCase(testProjectId, secondTestCaseId)
		.deleteTestCase(testProjectId, firstTestCaseId)
}