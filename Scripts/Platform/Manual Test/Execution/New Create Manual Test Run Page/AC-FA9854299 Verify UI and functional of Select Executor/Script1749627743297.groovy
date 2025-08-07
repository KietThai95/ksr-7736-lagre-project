import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.constants.platform.manualtest.Message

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

'Verify UI and functional of Select Executor'
Page.nav(NewCreateManualTestRun).hoverOnLabelExecutor()
								.clickSelectExecutor()
								.verifyAbleToAssignAnotherExecutor()
								.clickRunNowButton()
								.verifyErrorMessageAssignYourSelfOrScheduleIsDisplayed(Message.ASSIGN_YOURSELF_OR_SCHEDULE_ERROR_MSG)
								.clickScheduleButton()
								.verifyErrorMessageAssignYourSelfOrScheduleIsNOTDisplayed(Message.ASSIGN_YOURSELF_OR_SCHEDULE_ERROR_MSG)
								