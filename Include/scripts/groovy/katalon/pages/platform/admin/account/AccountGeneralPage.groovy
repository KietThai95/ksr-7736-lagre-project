package katalon.pages.platform.admin.account

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage



public class AccountGeneralPage extends BasePage<AccountGeneralPage> {
	
	private def editAccountBtn = id("accountGeneral.overview.header.button.edit")
	private def accountIdText = xpath("//p[text()='Company name']/following-sibling::div/p[1]")
	private def accountNameText = xpath("//p[text()='Company name']/following-sibling::div/p[2]")
	private def billingNameText = xpath("//p[text()='Billing name']/following-sibling::div/p")
	private def billingEmailText = xpath("//p[text()='Billing email']/following-sibling::div/p")
	
	public AccountGeneralPage clickEditAccountBtn(){
		click(editAccountBtn)
		return this
	}
	
	public AccountGeneralPage verifyEditAccountBtnClickable(){
		WebUI.verifyElementClickable(editAccountBtn)
		return this
	}
	
	public AccountGeneralPage verifyLogoPresent() {
		WebUI.verifyElementVisible(css("#katalon-one div.MuiAvatar-root"))
		return this
	}
	
	public AccountGeneralPage verifyAccountIdPresent(String accountId){
		WebUI.verifyElementText(accountIdText, "AC-$accountId")
		return this
	}
	
	public AccountGeneralPage verifyCompanyNamePresent(String accountName){
		WebUI.verifyElementText(accountNameText, accountName)
		return this
	}
	
	public AccountGeneralPage verifyBillingNamePresent(String billingName = "-"){
		WebUI.verifyElementText(billingNameText, billingName)
		return this
	}
	
	public AccountGeneralPage verifyBillingEmailPresent(String billingEmail = "-"){
		WebUI.verifyElementText(billingEmailText, billingEmail)
		return this
	}
}
