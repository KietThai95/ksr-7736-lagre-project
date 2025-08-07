package katalon.fw.lib

import java.text.SimpleDateFormat
import java.time.Duration
import java.util.function.Function

import org.apache.commons.lang3.SystemUtils
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.interactions.WheelInput
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.FluentWait
import org.openqa.selenium.support.ui.Wait
import org.openqa.selenium.support.ui.WebDriverWait

import com.deque.html.axecore.results.Results
import com.deque.html.axecore.results.Rule
import com.deque.html.axecore.selenium.AxeBuilder
import com.deque.html.axecore.selenium.AxeReporter
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.exception.StepFailedException
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.utilities.FileUtility
import katalon.utilities.GSheetUtility

public class BasePage <T> extends BaseElement {
	WebDriver driver = DriverFactory.getWebDriver()

	protected T checkAccessibility(FailureHandling failureHandlingMode) {
		resetDriver()
		try {
			'Define any rules you want to disable'
			List<String> disabledRules = []

			'Run accessibility analysis'
			Results results = new AxeBuilder()
					.withTags(['wcag2a'])
					.disableRules(disabledRules)
					.analyze(driver)

			'Get violations'
			List<Rule> violations = results.getViolations()

			'Prepare report path'
			String axeReportPath = FileUtility.getReportPath()
			String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date())
			String axeViolationReportPath = axeReportPath + "AccessibilityViolations_" + timeStamp + ".json"

			'Write results to JSON file'
			AxeReporter.writeResultsToJsonFile(axeViolationReportPath, results)
			KeywordUtil.logInfo("Violation Report Path: " + axeViolationReportPath)

			'Summary of results'
			if (violations.size() == 0) {
				KeywordUtil.logInfo("No Violation Found")
			} else {
				KeywordUtil.logInfo("Total Violations Found: " + violations.size())
				violations.each { violation ->
					KeywordUtil.logInfo("Description: " + violation.getDescription())
					KeywordUtil.logInfo("Impact: " + violation.getImpact())
					KeywordUtil.logInfo("Help: " + violation.getHelp())
					violation.getNodes().each { node ->
						KeywordUtil.logInfo("HTML Element: " + node.getHtml())
					}
				}
				throw new Exception("Accessibility Violations Found")
			}
		} catch (Exception e) {

			switch (failureHandlingMode) {
				case FailureHandling.CONTINUE_ON_FAILURE:
					KeywordUtil.markFailed(e.getMessage())
					break
				case FailureHandling.OPTIONAL:
					KeywordUtil.markWarning(e.getMessage())
					break
				case FailureHandling.STOP_ON_FAILURE:
				default:
					KeywordUtil.markFailed()
					KeywordUtil.markFailedAndStop(e.getMessage())
					break
			}
			return this
		}
	}

	protected WebDriver getDriver() {
		return driver;
	}

	protected T resetDriver() {
		driver = DriverFactory.getWebDriver()
	}

	protected T sleep(int seconds) {
		WebUI.delay(seconds)
		return this
	}

	protected T logInfo(String message) {
		KeywordUtil.logInfo(message)
		return this
	}

	/**
	 * Try to stop a little time
	 * Return page object class
	 */
	protected T sleepALittleTime() {
		WebUI.delay(GlobalVariable.smallSleepTime)
		return this
	}

	/**
	 * Try to stop a some time, it is longer than sleepALittleTIme
	 * Return page object class
	 */
	protected T sleepSomeTime() {
		WebUI.delay(GlobalVariable.sleepSomeTime)
		return this
	}

	/**
	 * Try to stop a some time, it is longer than sleepSomeTime 10s
	 * Return page object class
	 */
	protected T sleepTime() {
		WebUI.delay(GlobalVariable.sleepSomeTime+10)
	}

	private By getSeleniumByFrom(TestObject to) {
		TestObjectProperty property = to.activeProperties.first()

		switch (property.name) {
			case 'id':
				return By.id(property.value)

			case 'css':
				return By.cssSelector(property.value)

			default:
				return By.xpath(property.value)
		}
	}

	public T navigateToUrl(String url) {
		WebUI.navigateToUrl(url)
		return this
	}

	public T saveTestExecUrl() {
		GlobalVariable.testExecUrl = WebUI.getUrl()
		return this
	}

	public T saveTestRunConfigName(String name) {
		GlobalVariable.testRunConfigName = name
		return this
	}

	protected T refreshPage() {
		WebUI.refresh()
		return this
	}

	protected T back() {
		WebUI.back()
		return this
	}

	protected clearTextAndSendKeys(TestObject to, String value) {
		WebUI.clearText(to)
		WebUI.sendKeys(to, value)
	}

	protected clearTextWithBackSpaceAndSendKeys(TestObject to, String value) {
		def executedBrowser = DriverFactory.getExecutedBrowser()
		if (executedBrowser == null) {
			KeywordUtil.markFailedAndStop("Browser is not initialized. Make sure the browser session is started before calling clearTextWithBackSpaceAndSendKeys.")
		}

		String browser = DriverFactory.getExecutedBrowser().getName()

		if (browser.equals('FIREFOX_DRIVER')) {
			WebUI.sendKeys(to, Keys.chord(Keys.COMMAND, 'a', Keys.DELETE))
		} else {
			WebUI.sendKeys(to, Keys.chord(Keys.COMMAND, 'a', Keys.BACK_SPACE))
		}

		WebUI.sendKeys(to, value)
		return this
	}

	protected clearTextByActions(TestObject to) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		new Actions(driver)
				.click(el)
				.sendKeys(Keys.END)
				.keyDown(Keys.SHIFT)
				.sendKeys(Keys.HOME)
				.keyUp(Keys.SHIFT)
				.sendKeys(Keys.BACK_SPACE)
				.perform()
	}

	protected T pressEsc() {
		resetDriver()
		new Actions(driver).sendKeys(Keys.ESCAPE).perform()
		return this
	}

	protected T pressTab() {
		resetDriver()
		new Actions(driver).sendKeys(Keys.TAB).perform()
		return this
	}

	protected String getCopyShortcut() {
		return getOsSpecificShortcut('c')
	}

	protected String getCutShortcut() {
		return getOsSpecificShortcut('x')
	}

	protected String getPasteShortcut() {
		return getOsSpecificShortcut('v')
	}

	protected String getUndoShortcut() {
		return getOsSpecificShortcut('z')
	}

	protected String getRedoShortcut() {
		String osName = System.getProperty("os.name").toLowerCase()
		return osName.contains("mac") ? Keys.chord(Keys.COMMAND, Keys.SHIFT, "z") : Keys.chord(Keys.CONTROL, Keys.SHIFT, "z")
	}

	protected String getOsSpecificShortcut(String key) {
		String osName = System.getProperty("os.name").toLowerCase()
		return osName.contains("mac") ? Keys.chord(Keys.COMMAND, key) : Keys.chord(Keys.CONTROL, key)
	}

	protected T pressShiftTab() {
		resetDriver()
		new Actions(driver).keyDown(Keys.SHIFT).sendKeys(Keys.TAB).perform()
		return this
	}

	protected clearTextAndSendKeysByActions(TestObject to, String value) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		new Actions(driver)
				.click(el)
				.sendKeys(Keys.END)
				.keyDown(Keys.SHIFT)
				.sendKeys(Keys.HOME)
				.keyUp(Keys.SHIFT)
				.sendKeys(Keys.BACK_SPACE)
				.sendKeys(value)
				.perform()
	}

	protected sendKeysByActions(TestObject to, String value) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		new Actions(driver)
				.click(el)
				.sendKeys(Keys.END)
				.keyDown(Keys.SHIFT)
				.sendKeys(Keys.HOME)
				.keyUp(Keys.SHIFT)
				.sendKeys(value)
				.perform()
	}

	protected scrollToAndSendKeys(TestObject to, String value) {
		WebUI.scrollToElement(to, 0)
		WebUI.clearText(to)
		WebUI.sendKeys(to, value)
	}

	protected scrollToAndClick(TestObject to) {
		WebUI.waitForElementVisible(to, 10, FailureHandling.OPTIONAL)
		WebUI.scrollToElement(to, 10)
		WebUI.click(to)
	}

	protected boolean verifyElementNotVisible(TestObject to) {
		try {
			WebUI.verifyElementNotVisible(to)
		} catch (StepFailedException e) {
			return true
		}
		return false
	}

	protected verifyElementVisibleAndClick(TestObject to) {
		WebUI.waitForElementVisible(to, 10, FailureHandling.OPTIONAL)
		WebUI.verifyElementVisible(to)
		WebUI.click(to)
	}

	protected verifyElementVisible(TestObject to, long timeout) {
		waitUntilElementVisibleWithWebDriverWait(to, timeout)
		WebUI.verifyElementVisible(to)
	}

	protected boolean verifyTextPresent(String text, boolean isRegex = false) {
		return WebUI.verifyTextPresent(text, isRegex)
	}

	protected T waitForTextPresent(String expected, int timeOut) {
		WebUI.waitForElementPresent(text(expected), timeOut)
		return this
	}

	protected T refreshUntilTextPresent(String expected, long timeOut, long every) {
		boolean isPresent = WebUI.verifyElementPresent(text(expected), 1, FailureHandling.OPTIONAL)

		if (!isPresent) {
			Wait wait = new FluentWait('')
					.withTimeout(Duration.ofSeconds(timeOut))
					.pollingEvery(Duration.ofSeconds(every))

			wait.until(new Function<String, Boolean>() {
						public Boolean apply(String str) {
							WebUI.refresh()
							return WebUI.verifyElementPresent(text(expected), 1, FailureHandling.OPTIONAL)
						}
					});
		}

		return this
	}

	protected List<TestObject> findTestObjects(String locator){
		List<WebElement> els = driver.findElements(By.xpath(locator))
		List<TestObject> listTO = new ArrayList<>();
		for (WebElement element: els) {
			TestObject convertedTO = WebUI.convertWebElementToTestObject(element);
			listTO.add(convertedTO);
		}
		return listTO;
	}

	protected List<String> getTextElements(TestObject testObj, int waitingTime = 30) {
		List<String> results = new ArrayList<>()
		List<WebElement> elements = WebUI.findWebElements(testObj, waitingTime)
		for (WebElement element in elements) {
			results.add(element.getText())
		}
		return results
	}

	protected click(TestObject to) {
		waitUntilElementClickableWithWebDriverWait(to, 10, FailureHandling.OPTIONAL)
		WebUI.click(to,FailureHandling.CONTINUE_ON_FAILURE)
	}

	protected T openLinkInNewTab(TestObject to) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		waitUntilElementVisibleWithWebDriverWait(to, 60, FailureHandling.OPTIONAL)


		if (SystemUtils.IS_OS_WINDOWS || SystemUtils.IS_OS_LINUX) {
			new Actions(driver)
					.keyDown(Keys.LEFT_CONTROL)
					.click(el)
					.keyUp(Keys.LEFT_CONTROL)
					.build()
					.perform()
		} else {
			new Actions(driver)
					.moveToElement(el)
					.keyDown(Keys.COMMAND)
					.click()
					.keyUp(Keys.COMMAND)
					.build()
					.perform()
		}

		return this
	}

	protected T clickElement(TestObject to, int retry = 0) {
		for (int i = 0; i <= retry; i++) {
			try {
				WebUI.click(to)
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}

		return this
	}

	protected T setTextWithRetry(TestObject to, String value, int retry = 0) {
		for (int i = 0; i <= retry; i++) {
			try {
				WebUI.setText(to, value)
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}

		return this
	}

	protected waitForElementDisplay(TestObject to) {
		WebUI.waitForElementPresent(to, 100, FailureHandling.STOP_ON_FAILURE)
	}

	public T switchTab(int tabIndex = 0) {
		WebUI.switchToWindowIndex(tabIndex)
		return this
	}

	public T closeTab(int tabIndex = 0) {
		WebUI.closeWindowIndex(tabIndex)
		return this
	}

	public T verifyCurrentURL(String expectedUrl) {
		def actualResult = WebUI.getUrl()
		WebUI.verifyEqual(actualResult, expectedUrl)
		return this
	}

	public T verifyCurrentURLContains(String expectedText) {
		String actualResult = WebUI.getUrl()
		WebUI.verifyEqual(actualResult.contains(expectedText), true)
		return this
	}

	public T waitUntilElementVisibleWithWebDriverWait(TestObject to, long timeOutInSecs, FailureHandling failureHandling = FailureHandling.STOP_ON_FAILURE) {
		resetDriver()
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSecs))

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(getSeleniumByFrom(to)))
		} catch (Exception ex) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)

			if (failureHandling == FailureHandling.STOP_ON_FAILURE) {
				throw ex
			}

			KeywordUtil.markWarning(ex.getMessage())
		}

		return this
	}

	public T waitUntilElementInvisibleWithWebDriverWait(TestObject to, long timeOutInSecs, FailureHandling failureHandling = FailureHandling.STOP_ON_FAILURE) {
		resetDriver()
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSecs))
		WebUI.delay(1) // To make sure the element is already visible before waiting until it is invisible

		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(getSeleniumByFrom(to)))
		} catch (Exception ex) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)

			if (failureHandling == FailureHandling.STOP_ON_FAILURE) {
				throw ex
			}

			KeywordUtil.markWarning(ex.getMessage())
		}

		return this
	}

	public T waitUntilElementClickableWithWebDriverWait(TestObject to, long timeOutInSecs, FailureHandling failureHandling = FailureHandling.STOP_ON_FAILURE) {
		resetDriver()
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(timeOutInSecs))

		try {
			wait.until(ExpectedConditions.elementToBeClickable(getSeleniumByFrom(to)))
		} catch (Exception ex) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)

			if (failureHandling == FailureHandling.STOP_ON_FAILURE) {
				throw ex
			}

			KeywordUtil.markWarning(ex.getMessage())
		}
		return this
	}

	protected T waitUntilElementContainText(TestObject to, String expected, long timeOutInSecs = 60, long everyInSecs = 1, FailureHandling failureHandling = FailureHandling.STOP_ON_FAILURE) {
		try {
			Wait wait = new FluentWait(expected)
					.withTimeout(Duration.ofSeconds(timeOutInSecs))
					.pollingEvery(Duration.ofSeconds(everyInSecs))

			wait.until(new Function<String, Boolean>(){
						public Boolean apply(String str) {
							return WebUI.getText(to).contains(expected)
						}
					});
		} catch (Exception ex) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)

			if (failureHandling == FailureHandling.STOP_ON_FAILURE) {
				throw ex
			}

			KeywordUtil.markWarning(ex.getMessage())
		}

		return this
	}

	protected T waitUntilElementContainAnyOfText(TestObject to, List<String> expected, long timeOutInSecs = 60, long everyInSecs = 1, FailureHandling failureHandling = FailureHandling.STOP_ON_FAILURE) {
		try {
			Wait wait = new FluentWait(expected)
					.withTimeout(Duration.ofSeconds(timeOutInSecs))
					.pollingEvery(Duration.ofSeconds(everyInSecs))
			String actual = ''
			String contain = false


			wait.until(new Function<String, Boolean>(){
						public Boolean apply(String str) {
							actual = WebUI.getText(to)
							for (String e: expected) {
								contain = contain || actual.contains(e)
							}
							return contain
						}
					});
		} catch (Exception ex) {
			WebUI.takeScreenshot(FailureHandling.OPTIONAL)

			if (failureHandling == FailureHandling.STOP_ON_FAILURE) {
				throw ex
			}

			KeywordUtil.markWarning(ex.getMessage())
		}

		return this
	}

	protected T waitUntilUrlEqual(String expected, long timeOutInSecs = 60, long everyInSecs = 1) {
		Wait wait = new FluentWait(expected)
				.withTimeout(Duration.ofSeconds(timeOutInSecs))
				.pollingEvery(Duration.ofSeconds(everyInSecs))

		wait.until(new Function<String, Boolean>(){
					public Boolean apply(String str) {
						return WebUI.getUrl().equals(str)
					}
				});

		return this
	}

	protected T verifyCurrentUrl(String expectedUrl) {
		String currentUrl = WebUI.getUrl()
		WebUI.verifyEqual(currentUrl, expectedUrl)
		return this
	}

	protected T verifyEqualObject(def actualObj, def expectedObj) {
		WebUI.verifyEqual(actualObj, expectedObj)
		return this
	}

	protected T switchToWindowTitle(String title) {
		WebUI.delay(1) // Avoid flaky test
		WebUI.switchToWindowTitle(title)
		return this
	}

	protected T switchToWindowIndex(Object windowIndex) {
		WebUI.switchToWindowIndex(windowIndex)
		return this
	}

	protected int getCurrentWindowIndex() {
		return WebUI.getWindowIndex()
	}

	protected String getWindowTitle() {
		return WebUI.getWindowTitle()
	}

	protected T closeCurrentWindow() {
		Object currentWindowIndex = WebUI.getWindowIndex()
		WebUI.closeWindowIndex(currentWindowIndex)
		WebUI.delay(1) //Avoid flaky test
		return this
	}

	protected boolean checkElement(TestObject o) {
		if(WebUI.verifyElementNotChecked(o, 5, FailureHandling.OPTIONAL)) {
			click(o)
			return true
		}
		return false
	}

	protected boolean uncheckElement(TestObject o) {
		if(WebUI.verifyElementChecked(o, 5, FailureHandling.OPTIONAL)) {
			click(o)
			return true
		}
		return false
	}

	public T clickByJS(TestObject to) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", el)
		return this
	}

	public boolean isElementFocusedByJS(TestObject to) {
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))

		JavascriptExecutor js = (JavascriptExecutor) driver;
		boolean result = js.executeScript("return document.activeElement === arguments[0];", el)
		println result
		return result
	}

	public T hoverByJS(TestObject to) {
		String mouseOverScript = "if(document.createEvent){var evObj = document.createEvent('MouseEvents');evObj.initEvent('mouseover',true, false); arguments[0].dispatchEvent(evObj);} else if(document.createEventObject) { arguments[0].fireEvent('onmouseover');}";
		resetDriver()
		WebElement el = driver.findElement(getSeleniumByFrom(to))
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(mouseOverScript, el)
		return this
	}

	public T verifyElementText(TestObject obj, String expected, int retry = 0) {
		for (int i = 0; i <= retry; i++) {
			try {
				WebUI.verifyElementText(obj, expected)
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}
		return this
	}

	public T verifyElementTextMatch(TestObject obj, String expected, boolean isRegex, int retry = 0) {
		String actual
		for (int i = 0; i <= retry; i++) {
			try {
				actual = WebUI.getText(obj)
				WebUI.verifyMatch(actual, expected, isRegex)
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}
		return this
	}

	public T verifyElementAttributeValue(TestObject obj, String attribute, String expected, int timeOut, int retry = 0) {
		for (int i = 0; i <= retry; i++) {
			try {
				WebUI.verifyElementAttributeValue(obj, attribute, expected, timeOut)
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}
		return this
	}

	List<String> getAttributeOfAllElements(TestObject obj, String attribute, int timeOut, int retry = 0) {
		List<WebElement> elements
		List<String> actual

		for (int i = 0; i <= retry; i++) {
			try {
				elements = WebUI.findWebElements(obj, timeOut)
				actual = elements.collect { it.getAttribute(attribute) }
				return actual
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}

		return actual
	}

	List<String> getTextOfAllElements(TestObject obj, int timeOut, int retry = 0) {
		List<WebElement> elements
		List<String> actual

		for (int i = 0; i <= retry; i++) {
			try {
				elements = WebUI.findWebElements(obj, timeOut)
				actual = elements.collect { it.getText() }
				return actual
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}

		return actual
	}

	String getTextOfElement(TestObject obj, int retry = 0) {
		String actual

		for (int i = 0; i <= retry; i++) {
			try {
				actual = WebUI.getText(obj)
				return actual
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}

		return actual
	}

	public T sendEscKey() {
		resetDriver()
		Actions action = new Actions(getDriver())
		action.sendKeys(Keys.ESCAPE).perform()
		return this
	}

	public T verifyTrue(Object o) {
		WebUI.verifyEqual(o, true)
		return this
	}

	public T verifyFalse(Object o) {
		WebUI.verifyEqual(o, false)
		return this
	}

	protected T verifyAllElementsChecked(TestObject obj, int timeOut, int retry = 0) {
		List<WebElement> elements

		for (int i = 0; i <= retry; i++) {
			try {
				elements = WebUI.findWebElements(obj, timeOut)
				elements.collect { WebUI.verifyElementChecked(WebUI.convertWebElementToTestObject(it), timeOut) }
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}
		return this
	}

	protected T verifyAllElementsNotChecked(TestObject obj, int timeOut, int retry = 0) {
		List<WebElement> elements

		for (int i = 0; i <= retry; i++) {
			try {
				elements = WebUI.findWebElements(obj, timeOut)
				elements.collect { WebUI.verifyElementNotChecked(WebUI.convertWebElementToTestObject(it), timeOut) }
				return this
			} catch (Exception ex) {
				if (i == retry) {
					WebUI.takeScreenshot(FailureHandling.OPTIONAL)
					throw ex
				}

				WebUI.delay(1)
			}
		}
		return this
	}

	protected void verifyPresentOnCondition(String isAvailable, TestObject ele) {
		if(isAvailable.equals('1')) {
			WebUI.verifyElementPresent(ele, 5)
		}else {
			WebUI.verifyElementNotPresent(ele, 5)
		}
	}

	protected T verifyWindownTitleMatch(String expectedstring) {
		WebUI.verifyMatch(WebUI.getWindowTitle(), expectedstring, false)
		return this
	}


	protected T switchIFrame(TestObject obj) {
		WebUI.switchToFrame(obj, 30)
		return this
	}

	protected T switchEmbeddedSupersetIFrame(int index = 1) {
		WebUI.switchToFrame(xpath("(//iframe[@title='Embedded Dashboard'])[$index]"), 30)
		return this
	}

	protected T switchToDefaultContent() {
		WebUI.switchToDefaultContent()
		return this
	}

	public T waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(60)
		WebUI.waitForElementNotPresent(xpath("//div[@class='katalon-logo-square']"), 10)
		WebUI.waitForElementNotPresent(xpath("//span[@role='progressbar']"), 10)
		return this
	}

	public T scrollFromElement(TestObject origin, TestObject target, int timeOut = GlobalVariable.smallSleepTime) {
		WebElement originEl = WebUI.findWebElement(origin)
		WebElement destinationEl = WebUI.findWebElement(target)

		//Get coordinate of destination
		int deltaX = destinationEl.getRect().x;
		int deltaY = destinationEl.getRect().y;
		WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromElement(originEl);

		//Scroll from original element to
		resetDriver()
		Actions action = new Actions(driver)
		action.scrollFromOrigin(scrollOrigin, deltaX, deltaY)
				.perform();
	}

	public T waitForProgressBarLoadingCompletely(int timeOut = GlobalVariable.sleepSomeTime) {
		WebUI.waitForElementPresent(xpath("//*[@role='progressbar']"), timeOut)
		WebUI.waitForElementNotPresent(xpath("//*[@role='progressbar']"), timeOut)
		return this
	}
}