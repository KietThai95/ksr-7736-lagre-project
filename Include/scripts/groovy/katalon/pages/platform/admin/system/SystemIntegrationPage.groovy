package katalon.pages.platform.admin.system

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.StatusEnum
import katalon.fw.lib.BasePage



public class SystemIntegrationPage extends BasePage<SystemIntegrationPage>{
	private def createIntegrationButton = id("git_integration.create.button.id")
	private def columnHeader = {dataField -> css("div[role='columnheader'][data-field='$dataField']")}
	private def adoNameCommonPath = {String name -> "//div[contains(@data-id,'ALM and Test Management.')]//div[@data-field='name']/p[text()='$name']"}
	private def adoNameText = { String name -> xpath(adoNameCommonPath(name))}
	private def statusText = {String name -> xpath(adoNameCommonPath(name) + "/../../div[@data-field='status']//span")}
	private def descriptionText = {String name -> xpath(adoNameCommonPath(name) + "/../../div[@data-field='description']/p")}
	private def editButton = {String name -> xpath(adoNameCommonPath(name) + "/../../div[@data-field='action']//button[@aria-label='Edit']")} 
	private def disconnectButton = {String name -> xpath(adoNameCommonPath(name) + "/../../div[@data-field='action']//button[@aria-label='Disconnect']")}
	private def reconnectButton = {String name -> xpath(adoNameCommonPath(name) + "/../../div[@data-field='action']//button[@aria-label='Reconnect']")}
	private def connectionId = {String name -> xpath("//div[contains(@data-id,'ALM and Test Management.')][.//div[@data-field='name']/p[text()='$name']]")}
	
	public SystemIntegrationPage clickCreateIntegration() {
		click(createIntegrationButton)
		return this
	}
	
	public SystemIntegrationPage hoverADOName(String connectionName) {
		WebUI.mouseOver(adoNameText(connectionName))
		return this
	}
	
	public SystemIntegrationPage clickEditConnection(String connectionName) {
		WebUI.click(editButton(connectionName))
		return this
	}
	
	public SystemIntegrationPage clickDisconnectConnection(String connectionName) {
		WebUI.click(disconnectButton(connectionName))
		return this
	}
	
	public SystemIntegrationPage clickReconnectConnection(String connectionName) {
		WebUI.click(reconnectButton(connectionName))
		return this
	}
	
	public String getConnectionId(String connectionName) {
		String id = WebUI.getAttribute(connectionId(connectionName), "data-id")
		return id.split("\\.").last()
	}
	
	public SystemIntegrationPage verifyTitle() {
		WebUI.verifyElementVisible(text("Integration list"))
		return this
	}
	
	public SystemIntegrationPage verifyCreateIntegrationClickable() {
		WebUI.verifyElementClickable(createIntegrationButton)
		return this
	}
	
	public SystemIntegrationPage verifyTable() {
		WebUI.verifyElementVisible(columnHeader("status"))
		WebUI.verifyElementVisible(columnHeader("description"))
		WebUI.verifyElementVisible(columnHeader("url"))
		WebUI.verifyElementVisible(columnHeader("name"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='__tree_data_group__']"))
		return this	
	}
	
	public SystemIntegrationPage verifyConnectionStatus(String connectionName, StatusEnum status) {
		WebUI.verifyElementText(statusText(connectionName), status.toString())
		return this
	}
	
	public SystemIntegrationPage verifyConnectionDescription(String connectionName, String description) {
		WebUI.verifyElementText(descriptionText(connectionName), description)
		return this
	}
}
