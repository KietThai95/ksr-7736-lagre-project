import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.PriorityEnum
import katalon.enums.platform.admin.SeverityEnum
import katalon.enums.platform.admin.StatusEnum
import katalon.enums.platform.admin.TestOpsStatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ConfigureADOIntegrationPage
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

'Update the ADO configuration'														
Page.nav(ConfigureADOIntegrationPage).waitForPageLoad()
									.selectTierForRelease(3)
									.selectTierForSprint(2)
									.mapADOPriorityToTestOpsPriority('1', PriorityEnum.LOWEST)
									.mapADOPriorityToTestOpsPriority('4', PriorityEnum.HIGH)
									.selectReleaseDateDropdown(1, "Target Date")
									.selectReleaseDateDropdown(2, "Activated Date")
									.selectReleaseDateDropdown(3, "Due Date")
									.mapADOStateToTestOpsStatusyInStep5('New', TestOpsStatusEnum.TO_DO)
									.mapADOStateToTestOpsStatusyInStep5('Closed', TestOpsStatusEnum.RESOLVED)
									.mapADOSeverityToTestOpsSeverity('1 - Critical', SeverityEnum.TRIVIAL)
									.mapADOSeverityToTestOpsSeverity('2 - High', SeverityEnum.MEDIUM)
									.mapADOStateToTestOpsStatusyInStep6('Resolved', TestOpsStatusEnum.RESOLVED)
									
'Click Save button'
Page.nav(ConfigureADOIntegrationPage).clickProceedButton()waitForPageLoad()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())

'Click edit button'
Page.nav(ProjectIntegrationPage).clickEditButton(projectName)

'Update the ADO configuration'
Page.nav(ConfigureADOIntegrationPage).waitForPageLoad()
									.selectTierForRelease(1)
									.selectTierForSprint(1)
									.mapADOPriorityToTestOpsPriority('1', PriorityEnum.HIGHEST)
									.mapADOPriorityToTestOpsPriority('4', PriorityEnum.LOWEST)
									.selectReleaseDateDropdown(1, "None")
									.selectReleaseDateDropdown(2, "None")
									.selectReleaseDateDropdown(3, "None")
									.mapADOStateToTestOpsStatusyInStep5('New', TestOpsStatusEnum.IN_PROGRESS)
									.mapADOStateToTestOpsStatusyInStep5('Closed', TestOpsStatusEnum.IN_PROGRESS)
									.mapADOSeverityToTestOpsSeverity('1 - Critical', SeverityEnum.CRITICAL)
									.mapADOSeverityToTestOpsSeverity('2 - High', SeverityEnum.HIGH)
									.mapADOStateToTestOpsStatusyInStep6('Resolved', TestOpsStatusEnum.IN_PROGRESS)
									
'Click Proceed button'
Page.nav(ConfigureADOIntegrationPage).clickProceedButton().waitForPageLoad()

'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())
