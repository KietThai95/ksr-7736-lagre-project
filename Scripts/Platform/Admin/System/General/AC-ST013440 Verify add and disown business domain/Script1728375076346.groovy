import internal.GlobalVariable
import katalon.constants.platform.admin.AdminUrl
import katalon.constants.platform.admin.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.admin.account.ConfirmDisownDomainPopup
import katalon.pages.platform.admin.account.VerifyDomainPopup
import katalon.pages.platform.admin.system.SystemGeneralPage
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

'Navigate to System page'
Page.nav(HomePage).navigateToUrl(GlobalVariable.platformUrl + AdminUrl.SYSTEM_URL)

'Click Business Domain tab'
Page.nav(SystemGeneralPage).clickBusinessDomaingButton()

'Click verify domain button'
Page.nav(SystemGeneralPage).clickVerifyDomainButton()

'Add invalid business domain and validate error'
Page.nav(VerifyDomainPopup).clickNext()
							.clickNext()
							.verifyError(Message.EMPTY_DOMAIN_ERROR)
							.inputDomainName("aaa")
							.clickNext()
							.verifyError(Message.INVALID_DOMAIN_ERROR)
							
'Add valid business domain'
Page.nav(VerifyDomainPopup).inputDomainName(domainName)
							.clickNext()
							
'Verify add business domain successfully'							
Page.nav(SystemGeneralPage).verifyBusinessDomainPresentInList(domainName)

'Click disown button'
Page.nav(SystemGeneralPage).clickDisownButton(domainName)

'Click disown'
Page.nav(ConfirmDisownDomainPopup).verifyTitle()
									.verifyDescription()
									.clickDisown()
									
'Verify business domain is disowned successfully'									
Page.nav(SystemGeneralPage).verifyBusinessDomainNotInDomainList(domainName)