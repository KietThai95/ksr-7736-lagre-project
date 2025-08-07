import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.PriorityEnum
import katalon.enums.platform.admin.SeverityEnum
import katalon.enums.platform.admin.StatusEnum
import katalon.enums.platform.admin.TestOpsStatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ConfigureJIRAIntegrationPage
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

'Click edit button'
Page.nav(ProjectIntegrationPage).clickEditButton(projectName)

'Update the Jira configuration'
Page.nav(ConfigureJIRAIntegrationPage).mapJiraPriorityToTestOpsPriority("Medium", PriorityEnum.MEDIUM)
									.mapJiraPriorityToTestOpsPriority("Lowest hihi", PriorityEnum.LOWEST)
									.selectReleaseDateDropdown(1, "Start date")
									.selectReleaseDateDropdown(2, "Last Viewed")
									.selectReleaseDateDropdown(3, "Resolved")
Page.nav(ConfigureJIRAIntegrationPage).mapJiraStatusToTestOpsStatusyInStep5("Done", TestOpsStatusEnum.RESOLVED)
									.mapJiraStatusToTestOpsStatusyInStep5("Reopened", TestOpsStatusEnum.TO_DO)
									.mapJiraSeverityToTestOpsSeverity("Medium", SeverityEnum.MEDIUM)
									.mapJiraSeverityToTestOpsSeverity("CRITICAL", SeverityEnum.HIGH)
									.checkJiraResolutionRadio()
									.mapJiraResolutionsToTestOpsStatusyInStep6("Cancelled!", TestOpsStatusEnum.CANCEL)
									.mapJiraResolutionsToTestOpsStatusyInStep6("Declined", TestOpsStatusEnum.RESOLVED)
									.checkJiraStatusRadio()
									
'Click Save button'
Page.nav(ConfigureJIRAIntegrationPage).clickProceedButton().waitForPageLoad()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())

'Click edit button'
Page.nav(ProjectIntegrationPage).clickEditButton(projectName)

'Update the Jira configuration'
Page.nav(ConfigureJIRAIntegrationPage).mapJiraPriorityToTestOpsPriority("Medium", PriorityEnum.HIGHEST)
									.mapJiraPriorityToTestOpsPriority("Lowest hihi", PriorityEnum.HIGHEST)
									.selectReleaseDateDropdown(1, "None")
									.selectReleaseDateDropdown(2, "None")
									.selectReleaseDateDropdown(3, "None")
Page.nav(ConfigureJIRAIntegrationPage).mapJiraStatusToTestOpsStatusyInStep5("Done", TestOpsStatusEnum.IN_PROGRESS)
									.mapJiraStatusToTestOpsStatusyInStep5("Reopened", TestOpsStatusEnum.IN_PROGRESS)
									.mapJiraSeverityToTestOpsSeverity("Medium", SeverityEnum.TRIVIAL)
									.mapJiraSeverityToTestOpsSeverity("CRITICAL", SeverityEnum.TRIVIAL)
									.checkJiraResolutionRadio()
									.mapJiraResolutionsToTestOpsStatusyInStep6("Cancelled!", TestOpsStatusEnum.IN_PROGRESS)
									.mapJiraResolutionsToTestOpsStatusyInStep6("Declined", TestOpsStatusEnum.IN_PROGRESS)
									
'Click Proceed button'
Page.nav(ConfigureJIRAIntegrationPage).clickProceedButton().waitForPageLoad()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())

