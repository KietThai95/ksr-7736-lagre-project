package katalon.pages.platform.reports

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class TestResultDetailPage extends BasePage<TestResultDetailPage> {

	private def columnHeaders = {String titleHeader -> return xpath("//*[@role='columnheader' and @data-field = '${titleHeader}']") }
	private def testResultNumber = {String label -> return xpath("//div[@class='card-body']//div[@class = 'counter__label' and contains(text(),'${label}')]/preceding-sibling::div")}
	private def tabBtn = {String tabLabel -> return xpath("//button[@role='tab' and text()='${tabLabel}']")}

	String objectInfo = "//div[@class='object-info']"
	private def objectInfo_status = xpath("${objectInfo}//span[contains(@class,'status-badge')]")
	private def objectInfo_date = xpath("${objectInfo}//span[*[@data-icon='calendar']]/following-sibling::time")
	private def objectInfo_duration = xpath("${objectInfo}//div[span[*[@data-icon='timer']]]")
	private def objectInfo_platform = xpath("${objectInfo}//div[span[@class='platform-icon']]")
	private def objectInfo_profile = xpath("${objectInfo}//span[*[@fill='none']]/following-sibling::span")
	private def ellipsisBtn = xpath('//button[*[@data-icon="ellipsis-vertical"]]')

	private def sectionTitle = { String title -> return xpath("//div[contains(@class,'section-title') and text() = '${title}']")}
	private def errorMessage = xpath("//div[contains(@class,'section-title') and text() = 'Error message']/following-sibling::div[1]//samp[contains(@class,'text-failed-color')]")
	private def attachment = { String attachmentTitle -> return xpath("//div[contains(@class,'thumbnail__header')]/div[contains(text(),'$attachmentTitle')]")}
	private def failedAssertion = { String text -> return xpath("//ul[@role='tree']/li//div[contains(@class,'label') and contains(text(),'$text')]")}
	private def errorLog = xpath("//div[descendant::div[contains(@class,'section-title') and descendant-or-self::text() = 'Errors']]/following-sibling::div[contains(@class,'text-failed-color')]")
	private def fullLog = xpath("//div[descendant::div[contains(@class,'section-title') and descendant-or-self::text() = 'Logs']]/following-sibling::div[//div[contains(@class,'log-item')]]")

	private String getNumberOfTestResultByStatus(String status) {
		return WebUI.getText(testResultNumber(status));
	}

	TestResultDetailPage verifyTabVisible(String... label) {
		label.each { tabLabel ->
			WebUI.verifyElementVisible(tabBtn(tabLabel))
		}
		return this
	}

	TestResultDetailPage verifySectionsVisible(String... title) {
		title.each { secTitle ->
			WebUI.verifyElementVisible(sectionTitle(secTitle))
		}
		return this
	}

	TestResultDetailPage verifyAttachmentVisible(String... title) {
		title.each { attachmentTitle ->
			WebUI.verifyElementVisible(attachment(attachmentTitle))
		}
		return this
	}

	TestResultDetailPage verifyFailedAssertionVisible(String... label) {
		label.each { text ->
			WebUI.verifyElementVisible(failedAssertion(text))
		}
		return this
	}

	TestResultDetailPage verifyTabSelected(String label) {
		String selected = WebUI.getAttribute(tabBtn(label), 'aria-selected')
		WebUI.verifyMatch(selected, "true", false)
		return this
	}

	TestResultDetailPage verifyTestResultStatus(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfo_status), value, true)
		return this
	}

	TestResultDetailPage verifyTestResultDate(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfo_date), value, true)
		return this
	}

	TestResultDetailPage verifyTestResultDuration(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfo_duration).trim(), value, true)
		return this
	}

	TestResultDetailPage verifyTestResultProfile(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfo_profile), value, true)
		return this
	}

	TestResultDetailPage verifyTestResultPlatform(String value) {
		WebUI.verifyMatch(WebUI.getText(objectInfo_platform), value, true)
		return this
	}

	TestResultDetailPage verifyErrorMessage(String value) {
		WebUI.verifyMatch(WebUI.getText(errorMessage), value, true)
		return this
	}

	TestResultDetailPage verifyErrorLogVisible() {
		WebUI.verifyElementVisible(errorLog)
		return this
	}

	TestResultDetailPage verifyFullLogVisible() {
		WebUI.verifyElementVisible(fullLog)
		return this
	}
}