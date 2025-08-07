package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI



public class JiraIntegrationSetupPage extends AzureDevOpsIntegrationSetupPage {
	private txtUserEmail = id("alm.connection.fields.username")
	private userEmailErrorText = id("alm.connection.fields.username-helper-text")
	
	public JiraIntegrationSetupPage inputEmail(String email) {
		clearTextAndSendKeysByActions(txtUserEmail, email)
		return this
	}
	
	public JiraIntegrationSetupPage verifyEmailErrorText(String error) {
		WebUI.verifyElementText(userEmailErrorText, error)
		return this
	}
}
