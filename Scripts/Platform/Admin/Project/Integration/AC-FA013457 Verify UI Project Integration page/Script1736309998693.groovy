import katalon.constants.platform.admin.ProjectSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.project.ConfigureADOIntegrationPage
import katalon.pages.platform.admin.project.ProjectIntegrationPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)

'User navigate to Admin > Project menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.SETTINGS, ProjectSubTab.PROJECT_INTEGRATIONS)

'Verify table present'
Page.nav(ProjectIntegrationPage).verifyADOConfgurationTable()
								.verifyNewConfigurationALMButtonClickable(integrationUrl)
								.verifyEditButtonClickable(configurationName)
								.verifyArchiveButtonClickable(configurationName)
								.clickNewConfigurationALMButton(integrationUrl)

'Verify step 1'									
Page.nav(ConfigureADOIntegrationPage).verifyTitle(integrationName)
									.verifyProjectDropdownVisible()
									.verifyDescriptionTextboxVisible()
									.verifyTeamDropdownDisabled()
									.selectProject(projectName)
									.verifyTeamDropdownEnable()
									
'Verify configure ADO Integration page text'
Page.nav(ConfigureADOIntegrationPage)
									.verifyStep1Text(integrationName)
									.verifyStep2Text()
									.verifyStep3Text()
									.verifyStep4Text()
									.verifyStep5Text()
									.verifyStep6Text()

'Select option in step 2 to enable all the features'									
Page.nav(ConfigureADOIntegrationPage).selectPullRequirementOption()
									.selectBugMappingOption()
									
'Verify enable ADO Team board Radio in step 3 by selecting team in step 1'
Page.nav(ConfigureADOIntegrationPage).verifyADOTeamBoardRadioDisabled()
									.clickTeamDropdown()
									.selectTeam(teamName)
									.pressEsc()
									.verifyADOTeamBoardRadioEnabled()
