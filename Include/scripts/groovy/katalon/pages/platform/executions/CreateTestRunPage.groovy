package katalon.pages.platform.executions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.utilities.DateTimeUtility
import java.time.LocalDate
import java.time.format.DateTimeFormatter

public class CreateTestRunPage extends BasePage<ExecutionsPage> {

	/* Test object */
	TestObject advBtn = btn("Advanced Settings")
	TestObject scheduleBtn = btn("Schedule")
	

	/* Action part */
	
	public CreateTestRunPage clickAdvanceSettingsButton() {
		WebUI.click(advBtn)
		return this
	}

	public CreateTestRunPage clickScheduleButton() {
		WebUI.click(scheduleBtn)
		return this
	}


	/*Verify part*/

	
}