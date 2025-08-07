import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.organization.AccountViewPage
import katalon.pages.platform.admin.organization.OrgViewPage
import katalon.pages.platform.admin.organization.ProjectDetailsPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.utilities.CommonUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()
					
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Organization page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.ORGANIZATION_URL)

'User edits project name in Account view'
String newProjectName = "Auto project "+ CommonUtility.generateFormattedString().substring(0, 3)
Page.nav(AccountViewPage).clickExpandOrgById(user.orgId)
						//.inputSearchField(user.projectId)
						.hoverToProjectNameById(user.projectId)
						.clickEditProjectNameIcon(user.projectId)
						.inputProjectNameTextBox(user.projectId, newProjectName)
						.clickSave()

'Verify project name on Account view'						
Page.nav(AccountViewPage).verifyProjectName(user.projectId, newProjectName)
						
'User edits project description in Account view'
String description = "Auto description "+ CommonUtility.generateFormattedString().substring(0, 3)
Page.nav(AccountViewPage).hoverToProjectDescriptionById(user.projectId)
						.clickEditDescriptionIcon(user.projectId)
						.inputProjectDescription(user.projectId, description)
						.clickSave()
						
'Verify description on Account view'						
Page.nav(AccountViewPage).verifyProjectDescription(user.projectId, description)
						
'User navigates to Org view'		
Page.nav(AccountViewPage).clickOrgIdText(user.orgId)

'User edit project name in Org view'
Page.nav(OrgViewPage).hoverToProjectNameById(user.projectId)
						.clickEditProjectNameIcon(user.projectId)
						.inputProjectNameTextBox(user.projectId, user.projectName + "v2")
						.clickSave()

'Verify project name on org view'
Page.nav(OrgViewPage).verifyProjectName(user.projectId, user.projectName + "v2")
		
'User edit project description in Org view'
description = "Auto description " + CommonUtility.generateFormattedString().substring(0, 3)
Page.nav(OrgViewPage).hoverToProjectDescriptionById(user.projectId)
						.clickEditDescriptionIcon(user.projectId)
						.inputProjectDescription(user.projectId, description)
						.clickSave()

'Verify description on Org view'						
Page.nav(OrgViewPage).verifyProjectDescription(user.projectId, description)

'Click project name to go to Project Details page'
Page.nav(OrgViewPage).inputSearchField(user.projectId).clickProjectNameText(user.projectId)

'Edit project name in Project detail page and verify'
Page.nav(ProjectDetailsPage).clickProjectName()
							.inputProjectName(user.projectName)
							.clickSaveEditName()
							.verifyProjectName(user.projectName)
