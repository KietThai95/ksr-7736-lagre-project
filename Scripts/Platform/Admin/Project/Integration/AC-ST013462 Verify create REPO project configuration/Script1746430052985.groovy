import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ConfigureGitHubIntegrationPage
import katalon.pages.platform.admin.project.ProjectIntegrationPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.utilities.DateTimeUtility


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
Page.nav(ProjectIntegrationPage).clickNewConfigurationRepoButton(orgUrl)

'Validate required fields'
Page.nav(ConfigureGitHubIntegrationPage).clickSave()
										.verifyErrorMessageName(Message.THIS_FIELD_REQUIRED)
										.verifyErrorMessageUrl(Message.THIS_FIELD_REQUIRED)

'Validate the url field'
Page.nav(ConfigureGitHubIntegrationPage).inputUrl(integrationUrl+"1")
										.verifyErrorMessageUrl(Message.NOT_FOUND_REPO_ERROR, integrationType)
										.inputUrl("https://github.com/katalon")
										.verifyErrorMessageUrl(Message.INVALID_REPO_URL_FORMAT_ERROR, integrationType)
										
'Input valid field'
String name = 'Auto Git '+ DateTimeUtility.currentDateTime
Page.nav(ConfigureGitHubIntegrationPage).inputName(name)
										.inputUrl(integrationUrl)
										.waitForReviewSectionVisible()
										.inputDescription('This is description')
										.checkLinkTestExecution()
										
'Verify valid repo name, branch and directory'
Page.nav(ConfigureGitHubIntegrationPage).verifyReviewSection(repoName, branch, "/")

										