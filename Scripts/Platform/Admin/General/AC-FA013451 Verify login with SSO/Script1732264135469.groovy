import internal.GlobalVariable
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage

'User click login G3 with SSO'
Page.nav(SignInPage).navigateToUrl(GlobalVariable.publicDomainUrl)
					.clickContinueWithSSO()
					
'User input custom domain and click Continue'
Page.nav(SignInPage).inputCustomDomain(GlobalVariable.customDomain)
					.clickContinue()
					.clickLoginWithSAML()

'User input credential of 3rd party login'										
Page.nav(SignInPage).enterAuth0Credential(email, pwd)
					.verifySignInSuccessfully()