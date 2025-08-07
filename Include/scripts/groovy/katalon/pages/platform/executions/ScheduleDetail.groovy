package katalon.pages.platform.executions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import groovy.json.JsonSlurper
import katalon.fw.lib.BasePage
import katalon.utilities.DateTimeUtility
import java.time.LocalDate
import java.time.format.DateTimeFormatter

public class ScheduleDetail extends BasePage<ExecutionsPage> {

	/* Test object */
	def statusTestRunlbl = {status -> xpath("//*[@aria-label='$status']")}
	private def repeatGeneralInfo = {String repeatUntilValue -> xpath("//div[@data-testid='katalon-execution']//p[text()='Every  day until $repeatUntilValue']")}
	private TestObject noRepeatGeneralInfo = xpath("//div[@data-testid='katalon-execution']//p[text()='-']")
	private TestObject generalInfo = xpath("//*[contains(text(),'General Information')]")
	def deviceList = {name -> xpath("//*[@aria-label='$name']")}

	/* Action part */
	public ScheduleDetail clickEditScheduleButton() {
		WebUI.click(btn("Edit"))
		return this
	}

	public ScheduleDetail clickRunWithTestPakButton() {
		WebUI.click(btn("Run with TestPak"))
		return this
	}

	/*Verify part*/

	public ScheduleDetail verifyAllGeneralInformation() {
		String text = WebUI.getText(generalInfo)
		return this
	}

	public ScheduleDetail verifyGeneralInformationIsDisplayedRepeatingUntil(String dateValue) {
		// Call the function and print the result
		String formattedDate = ""
		switch (dateValue) {
			case "Tomorrow":
				formattedDate = DateTimeUtility.plusDays(1, "dd MMM yyyy")
				break
			case "The day after tomorrow":
				formattedDate = DateTimeUtility.plusDays(2, "dd MMM yyyy")
				break
			default:
				throw new IllegalArgumentException("Invalid option: " + dateValue)
		}
		WebUI.verifyElementVisible(repeatGeneralInfo(formattedDate))
		return this
	}

	public ScheduleDetail verifyGeneralInformationIsDisplayedNoRepeating() {
		WebUI.verifyElementVisible(noRepeatGeneralInfo)
		return this
	}
	
	public ScheduleDetail verifyTheStatusTR(String status) {
		WebUI.delay(120) // A temporary wait status is used and will be refactored if the page supports real-time updates.
		WebUI.refresh()
		WebUI.verifyElementVisible(statusTestRunlbl(status))
		return this
	}
	
	public ScheduleDetail verifyMobileDeviceList(String config) {
		def jsonSlurper = new JsonSlurper()
		def devices = jsonSlurper.parseText(config)
		
		for (def device : devices) {
			String expectedText = "${device.type} ${device.version} ${device.deviceName}"
			WebUI.verifyTextPresent(expectedText, false)
		}
		return this
	}
	
	
}