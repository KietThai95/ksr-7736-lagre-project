import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateTestCasePopUp
import katalon.pages.platform.tests.TestCasesPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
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

'Click on the CREATE button > Test Case'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Test Case")

'Validation point'
'- Create Test Case dialog should be displayed'
'- Create button should be displayed and can be clickable'
'- Cancel button should be displayed and can be clickable'
'- Save & Create Another button should be displayed and can be clickable'
'- Clear input button should be displayed and can be clickable'
'- X button should be displayed and can be clickable'
'- Location should be displayed'
Page.nav(CreateTestCasePopUp).inputTestCaseName("Verify UI of Create Test Case")
Page.nav(CreateTestCasePopUp)
	.verifyCreateTestCasePopUpVisible()
	.verifyCreateBtnClickable()
	.verifyCancelBtnClickable()
	.verifySaveAndCreateAnotherBtnClickable()
	.verifyXBtnClickable()
	.verifyLocationVisible()
	
'Clear name input text'
Page.nav(CreateTestCasePopUp).inputTestCaseName("")

'Validation point'
'- Create button can not be clickable'
'- Save & Create Another button can not be clickable'
'- Instruction message is displayed'
Page.nav(CreateTestCasePopUp)
	.verifySaveAndCreateAnotherBtnNotClickable()
	.verifyCreateBtnNotClickable()
