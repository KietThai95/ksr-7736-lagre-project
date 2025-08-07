import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.Requirement
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.RequirementPage
import katalon.pages.platform.common.Dialog
import katalon.constants.platform.manualtest.Message
import katalon.pages.platform.manualtest.ManualTestCaseDetail
import katalon.pages.platform.tests.TestCasesPage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.tests.DeletePopUp

'Pre-condition: Find requirement with name'
Requirement requirement = Page.nav(Requirement)
	.getRequirements()
	.withReqName("2. [ReqAnalysis] Prompt to evaluate the completeness of the requirement")
	.getFirst()
	

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("AI Generation")
	.getLast()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Requirement page'
String urlRequirement = "${GlobalVariable.platformUrl}project/${user.projectId}/plans/requirements/${requirement.reqId}"
Page.nav(RequirementPage).navigateToUrl(urlRequirement)

'Click Generate test cases button'
Page.nav(RequirementPage).clickGenerateTestCaseButton()

'Verify user can Select the location before saving the generated test cases then making sure it is visible on Selected Test Case Folder'
'Need to delete generated TC to avoid duplication TC is generated on the next time'
Page.nav(RequirementPage).clickSkipAndGenerateButton()
						.verifyTheDropdownSelectLocationDisplaysOnTheFooter()
						.clickOnDropdownSelectLocation()
						.verifySystemDisplaysAllTestCasesFolderUnder("Katalon Cloud")
						.openDrawer("0")
Page.nav(ManualTestCaseDetail).clickSaveButtonOnDrawer()
						.verifySystemDisplaysInlineMessage(Message.SAVE_WITHOUT_SELECTING_LOCATION_INLINE_MSG)
						.clickOnDropdownSelectLocation()
						.expandFolderOfSelectLocationAtIndex("2")
						.verifySystemDisplaysTestCaseFolder("Manual Test")
						.selectTheTestCaseFolder("Manual Test")
						.clickSaveButtonOnDrawer()
Page.nav(RequirementPage).verifySnackbarPresent(Message.CREATE_TEST_CASE_SUCCESS_MESSAGE)
						.verifySystemDisplaysTestCaseFolder("Manual Test")
						.getTheCreatedTestCaseId()
Page.nav(NavBar).clickNavSubMenuItemOfMenuItem("Test Cases", "Tests", "Toggle list of Tests")
				.hoverNavItemTab("Home")
Page.nav(TestCasesPage).clickSubFolderInTreeView("Manual Test")
						.verifyTestCaseIdVisible(GlobalVariable.tcId)
						.clickTestCaseKebabMenuIcon()
						Page.nav(DropdownList).clickItem("Delete")						
						Page.nav(DeletePopUp).clickDeleteButton()
						