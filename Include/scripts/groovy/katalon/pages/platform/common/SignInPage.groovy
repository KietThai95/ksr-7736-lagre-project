package katalon.pages.platform.common
import org.openqa.selenium.JavascriptExecutor

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class SignInPage extends BasePage<SignInPage> {
	private TestObject loginWithEmailbtn = css('#btn_signin_with_email_id')
	private TestObject emailInput = css('#username')
	private TestObject signInbtn = css('form.form_email_login div.btn-log-in')
	private def customDomain = {String text -> xpath("//input[@type='radio' and contains(@value,'${text}') and not(contains(@value,'false'))]")}

	public SignInPage signIn(String userName, String password, String customDomain, String accountId) {
		enterCredential(userName, password)
		clickSignIn()
		String env = GlobalVariable.environment

		customDomain = customDomain.size() == 0 ? "ac-$accountId" : customDomain
		String customDomainUrl = env.equals("prod") ? "https://${customDomain}.katalon.io" : "https://${customDomain}.${env}.${GlobalVariable.postfixUrl}"
		selectCustomDomain(accountId)
		clickContinue()
		GlobalVariable.platformUrl = customDomainUrl + "/"
		return this
	}

	public SignInPage enterCredential(String userName, String password) {
		WebUI.navigateToUrl(GlobalVariable.publicDomainUrl)
		if (WebUI.waitForElementVisible(loginWithEmailbtn, 10000)) {
			try {
				WebUI.click(loginWithEmailbtn)
			} catch (Exception e) {
				// work around for Firefox
				JavascriptExecutor executor = (JavascriptExecutor) DriverFactory.getWebDriver()
				executor.executeScript("arguments[0].click();", WebUI.findWebElement(loginWithEmailbtn))
			}
		}
		waitUntilElementVisibleWithWebDriverWait(emailInput, 30)
		WebUI.sendKeys(emailInput, userName)
		WebUI.setEncryptedText(byType('password'), password)
		return this
	}

	public SignInPage enterCredentialWithoutNavigation(String userName, String password) {
		if (WebUI.waitForElementVisible(loginWithEmailbtn, 10000)) {
			WebUI.click(loginWithEmailbtn)
		}
		waitUntilElementVisibleWithWebDriverWait(emailInput, 30)
		WebUI.sendKeys(emailInput, userName)
		WebUI.setEncryptedText(byType('password'), password)
		return this
	}

	public SignInPage clickSignIn() {
		WebUI.click(signInbtn)
		return this
	}

	public SignInPage clickLogIn() {
		WebUI.click(cls("sign_in_btn btn-log-in"))
		return this
	}

	public SignInPage selectCustomDomain(String domain) {
		scrollToAndClick(customDomain(domain))
		return this
	}

	public SignInPage clickContinue() {
		click(css("input[value='Continue']"))
		return this
	}

	public SignInPage clickContinueWithSSO() {
		click(css("div.sso_login_section"))
		return this
	}

	public SignInPage clickLoginWithSAML() {
		click(cls("saml_login_section"))
		return this
	}

	public SignInPage inputCustomDomain(String customDomain ) {
		clearTextAndSendKeysByActions(id("sso_domain"), customDomain)
		return this
	}

	public SignInPage enterAuth0Credential(String email, String pwd) {
		waitUntilElementVisibleWithWebDriverWait(id("prompt-logo-center"), 30)
		WebUI.sendKeys(id("username"), email)
		WebUI.setEncryptedText(id('password'), pwd)
		click(css("[type='submit'][value='default']"))
		return this
	}

	public SignInPage verifySignInSuccessfully() {
		WebUI.waitForElementVisible(id("toolbar"), 30)
		WebUI.verifyElementPresent(id("toolbar"), 5)
		return this
	}
}
