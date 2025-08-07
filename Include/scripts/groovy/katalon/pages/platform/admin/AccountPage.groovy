package katalon.pages.platform.admin

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class AccountPage extends BasePage<AccountPage> {
	private TestObject accountTitle = xpath("//h5[.='Account']")
	private TestObject generalButton = btn("General")
	private TestObject subscriptionButton = btn("Subscription")
	private TestObject licenseUtilizationButton = btn("License Utilization")
	
	/* ACTION FUNCTIONS*/
	
	/* VERIFY FUNCTIONS*/

	public AccountPage verifyAccountTitle() {
		WebUI.verifyElementVisible(accountTitle)
		return this
	}

}
