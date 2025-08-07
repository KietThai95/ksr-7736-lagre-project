import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.DeletePopUp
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

'Click Folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'Get 2 test case names'	
String firstTestCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
String secondTestCaseName = Page.nav(TestCasesPage).getTestCaseName(2)

'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.clickTestCaseKebabMenuIcon(firstTestCaseName)
Page.nav(DropdownList).clickItem("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete Test Case", "Deleting this test case will remove it from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()
	
'Click Cancel button in pop up'
Page.nav(DeletePopUp).clickCancelButton()
	
'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.clickTestCaseCheckBox(firstTestCaseName)
	.clickTestCaseCheckBox(secondTestCaseName)
	.selectBulkOperationOption("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete 2 Test Cases", "Deleting 2 test cases will remove them from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()

'Click Cancel button in pop up'
Page.nav(DeletePopUp).clickCancelButton()

'Hover test case -> Click Kebab menu icon -> Click checkboxes'
Page.nav(TestCasesPage)
	.clickTestCaseCheckBox(firstTestCaseName)
	.clickTestCaseCheckBox(secondTestCaseName)

'Get 2 test folder names'
String firstTestFolderName = Page.nav(TestCasesPage).getTestFolderName(1)
String secondTestFolderName = Page.nav(TestCasesPage).getTestFolderName(2)

'Hover test folder -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.clickTestFolderKebabMenuIcon(firstTestFolderName)
Page.nav(DropdownList).clickItem("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete Test Folder?", "Deleting this test folder will remove it from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()
	
'Click Cancel button in pop up'
Page.nav(DeletePopUp).clickCancelButton()
	
'Hover test folder -> Click Kebab menu icon -> Delete option'
Page.nav(TestCasesPage)
	.clickTestFolderCheckBox(firstTestFolderName)
	.clickTestFolderCheckBox(secondTestFolderName)
	.selectBulkOperationOption("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete 2 Test Folders", "Deleting 2 test folders will remove them from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()

'Click Cancel button in pop up'
Page.nav(DeletePopUp).clickCancelButton()
	
'Click Test Suites tab'
Page.nav(NavBar).hoverTestsTab().clickTestSuitesTab()

'Get 2 test suite names'
String firstTestSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(1).replaceFirst("^Navigate to\\s*", "")
String secondTestSuiteName = Page.nav(TestSuitesPage).getTestSuiteName(2).replaceFirst("^Navigate to\\s*", "")

'Hover test suite > Click kebab menu icon > Rename'
Page.nav(TestSuitesPage)
	.clickTestSuiteKebabMenuIcon(firstTestSuiteName)
Page.nav(DropdownList).clickItem("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete Test Suite", "Deleting this test suite will remove it from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()
	
'Click Cancel button in pop up'
Page.nav(DeletePopUp).clickCancelButton()
	
'Hover test case -> Click Kebab menu icon -> Delete option'
Page.nav(TestSuitesPage)
	.clickTestSuiteCheckBox(firstTestSuiteName)
	.clickTestSuiteCheckBox(secondTestSuiteName)
	.selectBulkOperationOption("Delete")
	
'Verify'
'- Title, description is displayed'
'- Delete, cancel, X button are clickable'
Page.nav(DeletePopUp)
	.verifyPopUpDisplayed("Delete 2 Test Suites", "Deleting 2 test suites will remove them from Katalon Cloud and may affect scheduled test runs. All existing test results will be preserved. Are you sure you want to delete?")
	.verifyXBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyCancelBtnClickable()