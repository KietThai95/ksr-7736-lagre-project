import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import org.apache.commons.lang.RandomStringUtils

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole("Owner")
		.inProject("Quality Engineers")
		.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to New Create Manual Test Run page'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual/schedules/create"
Page.nav(NewCreateManualTestRun).navigateToUrl(url)

'Verify UI and functional of Select Release Version'
String randomeReleaseVersion = "Random Release Version" + RandomStringUtils.randomNumeric(2)

Page.nav(NewCreateManualTestRun).verifyTestRunReleaseSelectorIsDisplayed()
								.clickSelectReleaseVersion()
								.selectOneReleaseVersion()
								.verifySelectedReleaseVersionIsDisplayed()
								.deselectTheSelectedReleaseVersion()
								.verifyNoReleaseVersionIsDisplayed()
								.searchReleaseVersionWithData(randomeReleaseVersion)
								.verifyReleaseVersionShowMessage("No available releases")
							