package katalon.fw.lib

import java.lang.reflect.Method
import org.openqa.selenium.By
import org.openqa.selenium.OutputType
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.events.WebDriverListener


public class KEventHandler implements WebDriverListener {

	public void beforeClick(WebElement element) {
		println "Clicking on ============ " + element.toString();
	}

	public void afterClick(WebElement element) {
		println "Completed click on ============ " + element.toString();
	}

	public void beforeSendKeys(WebElement element, CharSequence[] keysToSend) {
		println "Sending keys to ============ " + element.toString();
	}

	public void afterSendKeys(WebElement element, CharSequence[] keysToSend) {
		println "Completed send keys to ============ " + element.toString();
	}
}