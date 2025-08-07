import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ConfigureGitHubIntegrationPage
import katalon.pages.platform.admin.project.ProjectIntegrationPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage


'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.PROJECT_INTEGRATION_URL(user.projectId))

'Click new configuration button'
Page.nav(ProjectIntegrationPage).clickEditButton(projectName)

'Update description'
String description = "Auto Update Description"
Page.nav(ConfigureGitHubIntegrationPage).inputDescription(description)
										.clickProceed()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())
								.verifyDescription(projectName, description)

'Click new configuration button'
Page.nav(ProjectIntegrationPage).clickEditButton(projectName)

'Update description'
description = "This is Description"
Page.nav(ConfigureGitHubIntegrationPage).inputDescription(description)
										.clickProceed()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())
								.verifyDescription(projectName, description)
										