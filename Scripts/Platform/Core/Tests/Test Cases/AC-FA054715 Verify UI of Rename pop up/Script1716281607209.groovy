import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.RenamePopUp
import katalon.pages.platform.tests.TestCasesPage
import katalon.pages.platform.tests.TestSuitesPage

'Valid login to Platform'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Test Cases tab'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(NavBar)
	.hoverTestsTab()
	.clickTestCasesTab()
	.hoverExpand()

'Click Subfolder folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'Hover test case -> Click Kebab menu icon -> Rename option'
String testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Rename")
	
'Verify'
'- Title, input label, input field are displayed'
'- Clear input, cancel, X buttons are clickable'
'- Save button is not clickable'
Page.nav(RenamePopUp)
	.verifyPopUpDisplayed()
	.verifyXBtnClickable()
	.verifyCancelBtnClickable()
	.verifySaveBtnNotClickable()
	
'Clear input text'
Page.nav(RenamePopUp).clearNameInput()

'Verify'
'- Instruction message is displayed'
Page.nav(RenamePopUp).verifyInstructionMessage("Please fill out this field")

'Click Cancel'
Page.nav(RenamePopUp).clickCancelButton()

'Hover test folder -> Click Kebab menu icon -> Rename option'
String testFolderName = Page.nav(TestCasesPage).getTestFolderName(1)
Page.nav(TestCasesPage)
	.hoverTestFolder(testFolderName)
	.clickTestFolderKebabMenuIcon(testFolderName)
Page.nav(DropdownList).clickItem("Rename")

'Verify'
'- Title, input label, input field are displayed'
'- Clear input, cancel, X buttons are clickable'
'- Save button is not clickable'
Page.nav(RenamePopUp)
	.verifyPopUpDisplayed()
	.verifyXBtnClickable()
	.verifyCancelBtnClickable()
	.verifySaveBtnNotClickable()
	
'Clear input text'
Page.nav(RenamePopUp).clearNameInput()
	
'Verify'
'- Instruction message is displayed'
Page.nav(RenamePopUp).verifyInstructionMessage("Please fill out this field")
	
'Click Cancel'
Page.nav(RenamePopUp).clickCancelButton()

'Click Test Suites tab'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab().hoverExpand()

'Hover test suite > Click kebab menu icon > Rename'
String testSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1)
Page.nav(TestSuitesPage)
	.hoverTestSuite(testSuiteName)
	.clickTestSuiteKebabMenuIcon(testSuiteName)
	.selectOption("Rename")
	
'Verify'
'- Title, input label, input field are displayed'
'- Clear input, cancel, X buttons are clickable'
'- Save button is not clickable'
Page.nav(RenamePopUp)
	.verifyPopUpDisplayed()
	.verifyXBtnClickable()
	.verifyCancelBtnClickable()
	.verifySaveBtnNotClickable()
	
'Clear input text'
Page.nav(RenamePopUp).clearNameInput()

'Verify'
'- Instruction message is displayed'
Page.nav(RenamePopUp).verifyInstructionMessage("Please fill out this field")