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

'Click Katalon Cloud > Folder to Import Test Cases'
Page.nav(TestCasesPage).clickSubFolderInTreeView("Import Test Case via CSV")

'Click on the CREATE button > Import Test Cases'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Import Test Cases")

'Upload CSV'
'Validation point'
'- The Import Test Cases dialog should be displayed(header,steps,upload zone, advanced configuration)'
'- Browser should be displayed and can be clickable'
'- Download sample CSV file should be displayed and can be clickable'
'- X button should be displayed and can be clickable'
'- Next button should be displayed and can be clickable'
Page.nav(ImportTestCasesPopup).verifyImportTestCasesPopUpDisplayed()
							  .verifyBrowserClickable()
							  .verifyXBtnClickable()
							  .verifyNextBtnClickable()
'Upload csv file'
Page.nav(ImportTestCasesPopup).uploadCSV()

'Validation point:'
'CSV file should be displayed if user upload a file that is csv'
Page.nav(ImportTestCasesPopup).verifyCSVFileIsDisplayed()
'Comma (,) is default selection of Delimiter'
'UTF-8 is default selection of File Encoding'
Page.nav(ImportTestCasesPopup).verifyCommaOptionIsDefaultSelected()
							  .verifyUTF8OptionIsDefaultSelected()

'Click on Delimiter'
Page.nav(ImportTestCasesPopup).clickDelimiter()

'Validation point:'
'The dropdown should be displayed with 4 options: Comma (,) , Semicolon (;), Colon (:), Pipe (|)'
def expectedListDelimiter = Arrays.asList(',', ';', ':', '|')
Page.nav(ImportTestCasesPopup).verifyListOfDelimiterIsCorrect(expectedListDelimiter)

'Click on File Encoding'
Page.nav(ImportTestCasesPopup).pressEsc()
							  .clickFileEnconding()

'Validation point:'
'The dropdown should be displayed with 4 options: UTF-8, Windows-1252, ISO-8859-1,ISO-8859-15'
def expectedListFileEncoding = Arrays.asList('UTF-8', 'Windows-1252', 'ISO-8859-1', 'ISO-8859-15')
Page.nav(ImportTestCasesPopup).verifyListOfFileEncodingIsCorrect(expectedListFileEncoding)

'Field Mapping'
'Click on next button'
Page.nav(ImportTestCasesPopup).pressEsc().clickNextButton()

'Validation point:'
'Upload CSV step icon should be check'
'All inputs are visible'
'Previous and Next button should be clickable'
'All clear buttons should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyFieldMappingDisplayed()
	.verifyPreviousBtnClickable()
	.verifyNextBtnClickable()

'Hover Status input > Click Clear button > Click on next button'
Page.nav(ImportTestCasesPopup)
	.hoverStatusInput()
	.clearStatusInput()
	.clickNextButton()

'Validation point:'
'Error message should be displayed'
Page.nav(ImportTestCasesPopup).verifyErrorMessage("Please choose an action for the TestOps field(s) before proceeding.")

'Validation point:'
"First option of select input is: Don't map this field"
Page.nav(ImportTestCasesPopup)
	.clickStatusInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickPreconditionInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickDescriptionInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickStepDescriptionInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickExpectedResultInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickTestDataInput()
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	
'Value Mapping'
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput()
	.selectOption("Status")
	.clickNextButton()
	
'Validation point:'
'All inputs are visible'
'Previous and Next button should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyValueMappingWithStatusDisplayed()
	.verifyPreviousBtnClickable()
	.verifyNextBtnClickable()
	
'Validation point:'
"First option of select input is: Don't map this field"
Page.nav(ImportTestCasesPopup)
	.clickStatusInput(TestCaseStatus.DRAFT.toString())
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickStatusInput(TestCaseStatus.READY_TO_REVIEW.toString())
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickStatusInput(TestCaseStatus.IN_REVIEW.toString())
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickStatusInput(TestCaseStatus.PUBLISHED.toString())
	.verifyListFirstOption("Don't map this field")
	.pressEsc()
	.clickStatusInput(TestCaseStatus.INACTIVE.toString())
	.verifyListFirstOption("Don't map this field")
	.pressEsc()

"""Click "Dont't map this field" option for DRAFT"""
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput(TestCaseStatus.DRAFT.toString())
	.clickDontMapThisField()
	.pressEsc()
	.clickNextButton()
	
'Validation point:'
'Error message should be displayed'
Page.nav(ImportTestCasesPopup).verifyErrorMessage("Please ensure that all the value(s) in your CSV file are mapped to the value(s) of Testops.")

'Select option Draft for Draft input'
'Click Next button'
Page.nav(ImportTestCasesPopup)
	.clickStatusInput(TestCaseStatus.DRAFT.toString())
	.clickDontMapThisField()
	.selectOption(TestCaseStatus.DRAFT.toString())
	.pressEsc()
	.clickNextButton()

'Validation point:'
'Preview section should be displayed(include 4 tabs: Duplicated test cases, Special characters, Invalid status, First test case preview)'
'Previous and Import button should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyPreviewWithStatusDisplayed()
	.verifyPreviousBtnClickable()
	.verifyImportBtnClickable()
		
'Click on Duplicated test cases tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Duplicated test cases')
	
'Validation point:'
'In Duplicated test cases tab, the warning message displayed'
'We have 2 radio buttons: Keep all and add the suffix(selected by default), Do not import'
'Duplicated test case in csv with existing test case in system should be displayed'
Page.nav(ImportTestCasesPopup)
	.verifyWaringMessage("(.+) test cases with duplicated names in the system.")
	.verifyDuplicatedTestCaseDisplayed()
	
'Click on Special characters tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Special characters')
	
'Validation point:'
'In Special characters tab, the warning message displayed'
'We have 2 radio buttons: Replace with underscore (_).(selected by default), Do not import'
'Test cases name having special characters shoud be displayed'
Page.nav(ImportTestCasesPopup)
	.verifyWaringMessage("(.+) test cases with special characters in the name.")
	.verifySpecialCharactersDisplayed()
	
'Click on Invalid status tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Invalid status')
	
'Validation point:'
'In Invalid status tab, the warning message displayed'
'We have 2 radio buttons: Select a default status.(selected by default), Do not import'
'Test cases name having special characters shoud be displayed'
Page.nav(ImportTestCasesPopup)
	.verifyWaringMessage("(.+) test cases without status.")
	.verifyInvalidStatusDisplayed()

"Click 'Do not import.'"
Page.nav(ImportTestCasesPopup).clickRadioButton("Do not import.")

'Validation point:'
'Default status should not be displayed'
Page.nav(ImportTestCasesPopup).verifyDefaultStatusNotPresent()
		
'Click on First test case preview tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('First test case preview')
	
'Validation point:'
'In First test case preview tab'
'The test case name of first test case in csv file should be displayed'
'Previous and Import button should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyFirstTestCasePreviewDisplayed()
	.verifyPreviousBtnClickable()
	.verifyImportBtnClickable()
	
'Back to Field Mapping step'
"""Click "Don't map this field" on Status input """
Page.nav(ImportTestCasesPopup)
	.clickPreviousButton()
	.clickPreviousButton()
	.clickStatusInput()
	.clickDontMapThisField()
	.clickNextButton()
	
'Validation point:'
'Instruction message is displayed: Please set the default status for your imported test cases.'
'Default status select is displayed'
'Previous and Next button should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyInstructionMessage("Please set the default status for your imported test cases.")
	.verifyValueMappingWithoutStatusDisplayed()
	.verifyPreviousBtnClickable()
	.verifyNextBtnClickable()

'Click Next button'
Page.nav(ImportTestCasesPopup).clickNextButton()

'Validation point:'
'Preview section should be displayed(include 3 tabs: Duplicated test cases, Special characters, First test case preview)'
Page.nav(ImportTestCasesPopup)
	.verifyPreviewWithoutStatusDisplayed()
	.verifyPreviousBtnClickable()
	.verifyImportBtnClickable()

'Click on Duplicated test cases tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Duplicated test cases')

'Validation point:'
'In Duplicated test cases tab, the warning message displayed'
'We have 2 radio buttons: Keep all and add the suffix(selected by default), Do not import'
'Duplicated test case in csv with existing test case in system should be displayed'
Page.nav(ImportTestCasesPopup)
	.verifyWaringMessage("(.+) test cases with duplicated names in the system.")
	.verifyDuplicatedTestCaseDisplayed()

'Click on Special characters tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('Special characters')

'Validation point:'
'In Special characters tab, the warning message displayed'
'We have 2 radio buttons: Replace with underscore (_).(selected by default), Do not import'
'Test cases name having special characters shoud be displayed'
Page.nav(ImportTestCasesPopup)
	.verifyWaringMessage("(.+) test cases with special characters in the name.")
	.verifySpecialCharactersDisplayed()

'Click on First test case preview tab'
Page.nav(ImportTestCasesPopup).clickPreviewSubTab('First test case preview')

'Validation point:'
'In First test case preview tab'
'The test case name of first test case in csv file should be displayed'
'Previous and Import button should be clickable'
Page.nav(ImportTestCasesPopup)
	.verifyFirstTestCasePreviewDisplayed()
	.verifyPreviousBtnClickable()
	.verifyImportBtnClickable()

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