
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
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

'The Search Test Case field should be displayed'
'The New button should be displayed and can clickable'
'The Test Case data table should be displayed'
'The filter should be displayed'
'The inline test case creation should be displayed'
Page.nav(TestCasesPage).verifySearchTestCaseFieldVisible()
					   .verifyCreateButtonClickable()
					   .verifyTestCaseDataTableVisible()
					   .verifyFilterVisible()
					   .verifyClearFilterClickable()
					   .verifyInlineTestCaseCreationVisible()
					   
'Click checkbox'
'Bulk operation should be displayed'
Page.nav(TestCasesPage)
	.clickTestCaseCheckBox(1)
	.verifyBulkOperationVisible()
	.clickTestCaseCheckBox(1)

'Select All items'
Page.nav(TestCasesPage)
	.selectAllItems()