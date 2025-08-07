import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

import katalon.constants.platform.admin.SystemSubTab
import katalon.constants.platform.admin.Tab
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.system.AIServicesPage
import katalon.pages.platform.common.HeaderBar
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage

Credential user = Page.nav(Credential)
.getCredentials()
.inAccount("G3 Admin")
.withRole("Owner")
.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'User navigates to a project'
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(HeaderBar).clickAdminIcon()

'User navigate to Admin > System menu'
Page.nav(NavBar).naviagteToAdminItem(Tab.SYSTEM, SystemSubTab.SYSTEM_CONFIGURATIONS)

'Verify UI AI Service'
Page.nav(AIServicesPage).verifyTextHelper()
						.verifyEnableAIFeaturesToggleVisible()
						.verifyUseAIKeyRadioVisible()

'Turn on Enable AI Feature'
boolean isUseDefaultKatalonAIKeySelected = Page.nav(AIServicesPage).turnOnEnableAIFeature()
																.isUseDefaultKatalonAIKeySelected()
'Verify confirm dialog when turning on/off AI option'
if(isUseDefaultKatalonAIKeySelected) {
	Page.nav(AIServicesPage).clickUseOrgAIKeyText()
							.verifyDialogContent(confirmKeyTitle, useOrgAIKeyContent)
							.clickConfirm()
							.clickUseDefaultKatalonAIKey()
							.verifyDialogContent(confirmKeyTitle, defaultKatalonKeyContent)
							.clickCancel()
							
}else {

	Page.nav(AIServicesPage).clickUseDefaultKatalonAIKey()
							.verifyDialogContent(confirmKeyTitle, defaultKatalonKeyContent)
							.clickConfirm()
							.clickUseOrgAIKeyText()
							.verifyDialogContent(confirmKeyTitle, useOrgAIKeyContent)
							.clickConfirm()
	
}

'Verify AI table'
Page.nav(AIServicesPage).verifyConfigureButtonClickable()
						.verifyAddNewButtonClickable()
						.verifyAITable()
						.turnOffEnableAIFeature()

