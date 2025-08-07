import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import external.services.AdoService
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.plans.PlansPage as GlobalVariable

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().withRole(role).inProject(project).getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Navigate to Project'
Page.nav(HomePage).navigateTo(user.projectId)

'Get sprint from ADO project'

def dataSprintList = Page.nav(AdoService).getSprintList().parseResponseBodyToJsonObject()

List<String> listSprint = []

for (int i = 0; i < dataSprintList.count; i++) {
	listSprint.add(dataSprintList.value[i].name)
}

'Click Plans tab and select Project'
WebUI.delay(GlobalVariable.sleepSomeTime)

Page.nav(NavBar).clickPlansTab()

Page.nav(PlansPage).switchProject(adoProject)

'Verify list sprint is displayed'
for (int i = 0; i < listSprint.size(); i++) {
	 expectedSprint = Page.nav(PlansPage).verifySprintPresent(listSprint[i])
}

