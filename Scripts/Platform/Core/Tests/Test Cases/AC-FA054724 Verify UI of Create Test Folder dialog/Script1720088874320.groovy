import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.CreateFolderPopUp
import katalon.pages.platform.tests.TestCasesPage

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

'Click Create > Folder'
Page.nav(TestCasesPage).clickCreateButton()
Page.nav(DropdownList).clickItem("Folder")

'Verify'
'- Create Folder pop up visible: Title, name input'
'- Clear input, cancel, create, X buttons are clickable'
Page.nav(CreateFolderPopUp)
	.verifyCreateFolderPopUpVisible()
	.verifyCancelBtnClickable()
	.verifyCreateBtnClickable()
	.verifyXBtnClickable()
	
'Clear name input text'
Page.nav(CreateFolderPopUp).clearNameInput()

'Verify'
'- Create button is not clickable'
'- Instruction message is displayed'
Page.nav(CreateFolderPopUp)
	.verifyCreateBtnNotClickable()
	.verifyInstructionMessage("Please fill out this field")