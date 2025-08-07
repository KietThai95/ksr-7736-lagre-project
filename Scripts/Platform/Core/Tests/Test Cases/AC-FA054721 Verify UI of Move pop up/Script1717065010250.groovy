import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.MoveToPopUp
import katalon.pages.platform.tests.TestCasesPage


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

'Click folder'
Page.nav(TestCasesPage).clickSubFolderInTreeView(folderName)

'Hover test case -> Click Kebab menu icon -> Move to option'
String testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
Page.nav(TestCasesPage)
	.hoverTestCase(testCaseName)
	.clickTestCaseKebabMenuIcon(testCaseName)
Page.nav(DropdownList).clickItem("Move to")
	
'Verify'
'- Move button is not clickable'
'- Cancel, X buttons are clickable'
Page.nav(MoveToPopUp)
	.waitForPopUpLoaded()
	.verifyPopUpDisplayed("Move Test Case to")
	.verifyXBtnClickable()
	.verifyMoveBtnNotClickable()
	.verifyCancelBtnClickable()
	
'Select folder to Move'
Page.nav(MoveToPopUp).selectNewFolder(moveToFolderName)

'Verify'
'- Move button is clickable'
Page.nav(MoveToPopUp).verifyMoveBtnClickable()

'Click cancel button'
Page.nav(MoveToPopUp).clickCancelBtn()

'Hover test case -> Click 2 checkboxes of test case -> Move to option'
Page.nav(TestCasesPage)
	.hoverTestCase(1)
	.clickTestCaseCheckBox(1)
	.clickTestCaseCheckBox(2)
	.selectBulkOperationOption("Move to")
	
'Verify'
'- Move button is not clickable'
'- Cancel, X buttons are clickable'
Page.nav(MoveToPopUp)
	.waitForPopUpLoaded()
	.verifyPopUpDisplayed("Move 2 Test Cases to")
	.verifyXBtnClickable()

'Click cancel button'
Page.nav(MoveToPopUp).clickCancelBtn()

'Hover test case -> Uncheck 2 checkboxes of test case'
Page.nav(TestCasesPage)
	.clickTestCaseCheckBox(1)
	.clickTestCaseCheckBox(2)

'Hover test folder -> Click Kebab menu icon -> Move to option'
String firstTestFolderName = Page.nav(TestCasesPage).getTestFolderName(1)
String secondTestFolderName = Page.nav(TestCasesPage).getTestFolderName(2)
Page.nav(TestCasesPage)
	.hoverTestFolder(firstTestFolderName)
	.clickTestFolderKebabMenuIcon(firstTestFolderName)
Page.nav(DropdownList).clickItem("Move to")
	
'Verify'
'- Move button is not clickable'
'- Cancel, X buttons are clickable'
Page.nav(MoveToPopUp)
	.waitForPopUpLoaded()
	.verifyPopUpDisplayed("Move Test Folder to")
	.verifyXBtnClickable()
	.verifyMoveBtnNotClickable()
	.verifyCancelBtnClickable()
	
'Select folder to Move'
Page.nav(MoveToPopUp).selectNewFolder(moveToFolderName)

'Verify'
'- Move button is clickable'
Page.nav(MoveToPopUp).verifyMoveBtnClickable()

'Click cancel button'
Page.nav(MoveToPopUp).clickCancelBtn()

'Hover test folder -> Click 2 checkboxes of folder -> Move to option'
Page.nav(TestCasesPage)
	.hoverTestFolder(firstTestFolderName)
	.clickTestFolderCheckBox(firstTestFolderName)
	.clickTestFolderCheckBox(secondTestFolderName)
	.selectBulkOperationOption("Move to")
	
'Verify'
'- Move button is not clickable'
'- Cancel, X buttons are clickable'
Page.nav(MoveToPopUp)
	.waitForPopUpLoaded()
	.verifyPopUpDisplayed("Move 2 Test Folders to")
	.verifyXBtnClickable()