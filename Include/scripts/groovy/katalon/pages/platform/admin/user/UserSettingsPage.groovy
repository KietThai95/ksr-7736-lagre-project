package katalon.pages.platform.admin.user

import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class UserSettingsPage extends BasePage<UserSettingsPage> {
	private def personalIntergration = id("personalIntegration")
	private def personalIntegrationTab = id("personalIntegration")
	private def createApiKeyButton = id("userSetting.dialog.button.create")
	private def tab = {String name -> xpath("//button[@role='tab'][text()='$name']")}
	private def columnheader = {String name -> css("div[role='columnheader'][data-field='$name'] p")}
	private def editKeyButton = {String name -> xpath("//div[@data-field='name']/p[text()='$name']/../following-sibling::div//button[@aria-label='Edit']")}
	private def deleteKeyButton = {String name -> xpath("//div[@data-field='name']/p[text()='$name']/../following-sibling::div//button[@aria-label='Delete']")}
	private def newConfigurationButton = {String url -> xpath("//p[text()='$url']/ancestor::div[@data-field='url']/following-sibling::div//button[@aria-label='New configuration']")}
	
	public UserSettingsPage clickPersonalIntegrationTab() {
		WebUI.click(personalIntergration)
		return this
	}
	
	public UserSettingsPage hoverAPIKeyName(String apiName) {
		WebUI.mouseOver(xpath("//div[@data-field='name']/p[text()='$apiName']"))
		return this
	}
	
	public UserSettingsPage clickCreateAPIKeyButton() {
		WebUI.click(createApiKeyButton)
		return this
	}
	
	public UserSettingsPage clickAPIKeyTab() {
		WebUI.click(katalonApiKeyTab)
		return this
	}
	
	
	public UserSettingsPage clickEditButton(String apiName) {
		WebUI.click(editKeyButton(apiName))
		return this
	}
	
	public UserSettingsPage clickDeleteButton(String apiName) {
		WebUI.click(deleteKeyButton(apiName))
		return this
	}
	
	public UserSettingsPage verifyTab(String tabName) {
		WebUI.verifyElementVisible(tab(tabName))
		return this
	}
	
	public UserSettingsPage verifyAPIKeySection() {
		WebUI.verifyElementVisible(text("API Key List"))
		WebUI.verifyElementVisible(text("API Keys: Your Access Essentials."))
		WebUI.verifyElementVisible(text("Secure Like Passwords"))
		WebUI.verifyElementVisible(text(": Treat API keys as you would passwords. Keep them confidential to protect your data and access rights."))
		WebUI.verifyElementVisible(text("Purpose"))
		WebUI.verifyElementVisible(text(": Use these keys to securely connect your scripts, tools, and applications with our platform, automating tasks and enhancing your workflow."))
		WebUI.verifyElementVisible(text("Best Practice"))
		WebUI.verifyElementVisible(text(": For safety, assign API keys as environment variables in your development environment, rather than embedding them directly in code."))
		return this
	}
	
	public UserSettingsPage verifyCreateAPIKeyButtonClickable() {
		WebUI.verifyElementClickable(createApiKeyButton)
		return this
	}
	
	public UserSettingsPage verifyAPIKeyTable() {
		WebUI.verifyElementText(columnheader("name"), "NAME")
		WebUI.verifyElementText(columnheader("key"), "KEY")
		WebUI.verifyElementText(columnheader("createdAt"), "CREATED AT")
		WebUI.verifyElementText(columnheader("lastUsed"), "LAST USED")
		WebUI.verifyElementText(columnheader("expiredDate"), "EXPIRATION")
		WebUI.verifyElementText(columnheader("status"), "STATUS")
		WebUI.verifyElementText(columnheader("description"), "DESCRIPTION")
		return this
	}
	
	public UserSettingsPage verifyAPIKeyPresentInTable(String name, String createDate, String status, String expiration = "-", String description = "-") {
		WebUI.verifyElementVisible(xpath("//div[@data-field='name']/p[text()='$name']/../following-sibling::div[@data-field='createdAt']/p[text()='$createDate']/../following-sibling::div[@data-field='expiredDate']/p[text()='$expiration']/../following-sibling::div[@data-field='status']//*[text()='ACTIVE']/../../following-sibling::div[@data-field='description']/p[text()='$description']"))
		return this
	}
	
	public UserSettingsPage verifyAPIKeyNotPresentInTable(String name, String createDate, String status, String expiration = "-", String description = "-") {
		List<WebElement> found = WebUI.findWebElements(xpath("//div[@data-field='name']/p[text()='$name']/../following-sibling::div[@data-field='createdAt']/p[text()='$createDate']/../following-sibling::div[@data-field='expiredDate']/p[text()='$expiration']/../following-sibling::div[@data-field='status']//*[text()='ACTIVE']/../../following-sibling::div[@data-field='description']/p[text()='$description']"), 10)
		WebUI.verifyEqual(found.size(), 0)
		return this
	}
	
	
}
