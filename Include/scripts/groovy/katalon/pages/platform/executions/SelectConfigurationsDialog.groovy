package katalon.pages.platform.executions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import groovy.json.JsonSlurper
import katalon.fw.lib.BasePage

public class SelectConfigurationsDialog extends BasePage<SelectConfigurationsDialog>{
	List<String> hostLst = ["Cloud-hosted", "Self-hosted"]

	def selectCloudValue = {String value -> return xpath("//*[text() = '${value}']")}
	def configHostRadio = { String name -> xpath("//*[@role='dialog']//*[@role='radiogroup']//*[text()='$name']") }
	def selectAgent = {String name -> return xpath("//*[text() = '$name']")}
	def mobileNativeDrp = {String name -> return xpath("//*[text() ='$name']")}

	// Button
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject saveBtn = xpath("//*[@role='dialog']//button[text()='Save']")
	TestObject xBtn = xpath("//*[@role='dialog']//button[.//*[@data-icon='xmark']]")
	TestObject envDeleteBtn = xpath("//*[./*[text()='Configuration']]//button")
	TestObject clickAgentDropdown = xpath("//*[text()='Agent']/following-sibling::div/*[@role='combobox']")
	TestObject mobileNativeTxt = xpath("//*[text() ='Mobile Native App']/parent::div/div")
	
	// Text
	TestObject selectedEnv = xpath("//*[./*[text()='Configuration']]//p[@aria-label]")

	/* Action */
	
	public  SelectConfigurationsDialog selectMobileNativeApp(String appName) {
		WebUI.click(mobileNativeTxt)
		WebUI.click(mobileNativeDrp(appName))
		return this
	}
	
	public SelectConfigurationsDialog clickSaveButton() {
		WebUI.click(saveBtn)
		return this
	}
	
	// Select
	public SelectConfigurationsDialog selectCloudHost(String configurations) {
		List<String> configuration = configurations.split(",")
		for (String configs : configuration) {
			configs = configs.trim();
			List<String> config = configs.split(" ")
			WebUI.click(selectCloudValue(config[0]))
			WebUI.click(selectCloudValue(config[1]))
			WebUI.click(selectCloudValue(config[2]))
		}
		return this
	}
	
	public SelectConfigurationsDialog selectCloudMobile(String configurations) {
		def jsonSlurper = new JsonSlurper()
		def devices = jsonSlurper.parseText(configurations)

		for (def device : devices) {
		WebUI.click(selectCloudValue(device.type))
		WebUI.click(selectCloudValue(device.version))
		WebUI.click(selectCloudValue(device.deviceType))
		WebUI.click(selectCloudValue(device.deviceName))
		}
	
		return this
	}
	
	public SelectConfigurationsDialog selectAgentDropdown(String agentName) {
		WebUI.click(clickAgentDropdown)
		WebUI.click(selectAgent(agentName))
		return this
	}

	/* Verification */
	public SelectConfigurationsDialog verifySelectConfigurationsDialogDisplayed() {
		WebUI.verifyElementVisible(text("Select Configurations"))
		WebUI.verifyElementVisible(selectedEnv)
		return this
	}

	public SelectConfigurationsDialog verifyEnvDeleteButtonClickable() {
		WebUI.verifyElementClickable(envDeleteBtn)
		return this
	}

	public SelectConfigurationsDialog verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}
}
