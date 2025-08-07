import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.tests.TestCaseDetailPage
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
	//.hoverExpand()
	
'Click first test case and get its status'
testCaseName = Page.nav(TestCasesPage).getTestCaseName(1)
testCaseStatus = Page.nav(TestCasesPage).getTestCaseStatus(testCaseName)
Page.nav(TestCasesPage).clickTestCaseName(testCaseName)

'Verify'
'- Content is displayed: Name, status, type, author avatar, author name, description input'
'- Duplicate, delete, move to buttons are clickable'
'- Pre-condition input is not visible initially'
'- Steps, Scripts, Linkages, Run history, Change History tabs are clickable'
Page.nav(TestCaseDetailPage)
	.verifyTestCaseDetailVisible(testCaseName, testCaseStatus)
	.verifyMoveToBtnClickable()
	.verifyDuplicateBtnClickable()
	.verifyDeleteBtnClickable()
	.verifyPreConditionInputNotVisible()
	.verifyTabClickable()
	
'Click Pre-condition icon'
Page.nav(TestCaseDetailPage).clickPreConditionIcon()

'Verify'
'- Pre-condition input is visible'
Page.nav(TestCaseDetailPage).verifyPreConditionInputVisible()

'Click Run history tab'
Page.nav(TestCaseDetailPage).clickRunHistoryTab()

'''
Verify:
- Run history message is displayed:
"Coming soon
This section offers a comprehensive overview of the timeline for your past test runs."
'''
Page.nav(TestCaseDetailPage).verifyRunHistoryContentVisible()

'Click Change History tab'
Page.nav(TestCaseDetailPage).clickChangeHistoryTab()

'''
Verify:
- Change History message is displayed:
"Coming soon
This section let you see the changes made to your test case for visibility over time."
'''
Page.nav(TestCaseDetailPage).verifyChangeHistoryContentVisible()

'Click Linkages tab'
Page.nav(TestCaseDetailPage).clickLinkagesTab()

'Verify'
'- Linkages content is displayed: Current test case name, linked test case (if existent)'
Page.nav(TestCaseDetailPage).verifyLinkagesContentVisible(testCaseName)