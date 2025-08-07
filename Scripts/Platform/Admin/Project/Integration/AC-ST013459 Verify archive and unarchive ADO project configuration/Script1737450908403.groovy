import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.enums.platform.admin.IntegrationTypeEnum
import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ArchiveProjectConfigurationPopup
import katalon.pages.platform.admin.project.ProjectIntegrationPage
import katalon.pages.platform.admin.project.UnarchiveProjectConfigurationPopup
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

'Click archive button at an project configuration'
Page.nav(ProjectIntegrationPage).clickArchiveButton(projectName)

'Click confirm Archive'
Page.nav(ArchiveProjectConfigurationPopup).verifyTitle()
										.verifyContent(IntegrationTypeEnum.ADO)
										.clickArchive()
										
'Verify status change to ARCHIVED'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.ARCHIVED.toString())

'Click unarchive button at an project configuration'
Page.nav(ProjectIntegrationPage).clickUnarchiveButton(projectName)

'Click confirm Unarchive'
Page.nav(UnarchiveProjectConfigurationPopup).verifyTitle()
										.verifyContent(IntegrationTypeEnum.ADO)
										.clickUnarchive()
										
'Verify status change to INACTIVE'
Page.nav(ProjectIntegrationPage).verifyStatus(projectName, StatusEnum.INACTIVE.toString())

'Verify status change to ERROR when connection failed'
Page.nav(ProjectIntegrationPage).sleepALittleTime().refreshPage().verifyStatus(projectName, StatusEnum.ERROR.toString())