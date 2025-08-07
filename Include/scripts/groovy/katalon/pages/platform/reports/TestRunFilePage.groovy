package katalon.pages.platform.reports

import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage
import katalon.utilities.CommonUtility
import ro.skyah.comparator.JSONCompare

public class TestRunFilePage extends BasePage<TestRunFilePage> {
	private List<String> getListFile() {
		def columnDataEle = WebUI.findWebElements(xpath("//div[@role='grid']//div[@role='rowgroup']/div[@role='row']//div[@role='gridcell']//span[1]"), 30)
		List<String> columnData = columnDataEle.collect { it.getText() }
		return columnData
	}

	def TestRunFilePage verifyFilesDisplay() {
		WebUI.verifyEqual(getListFile().size() > 0, true)
		return this
	}

	def TestRunFilePage verifyFilesAreRenamedCorrectly(List expectedFiles, boolean useRegex = true) {
		List actualFiles = getListFile()
		if (useRegex) {
			JSONCompare.assertEquals(CommonUtility.convertClassObjectToString(expectedFiles), CommonUtility.convertClassObjectToString(actualFiles))
		} else {
			KeywordUtil.logInfo("Actual: ${actualFiles}")
			KeywordUtil.logInfo("Expected: ${expectedFiles}")
			WebUI.verifyEqual(actualFiles.containsAll(expectedFiles), true)
		}
		return this
	}
	
	def TestRunFilePage waitUntilNoDataNotDisplay() {
		WebUI.waitForElementNotPresent(xpath("//div[text()='There is no data to display']"), 10)
		return this
	}
}
