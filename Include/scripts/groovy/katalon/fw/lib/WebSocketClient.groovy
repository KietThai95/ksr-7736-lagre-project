package katalon.fw.lib

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords

import ro.skyah.comparator.CompareMode
import ro.skyah.comparator.JSONCompare

public class WebSocketClient {
	private String wsMessage

	public WebSocketClient connectToWSToGetMessages(String wsEngine, long timeOut) {
		WebsocketClientEndpoint clientEndPoint
		Exception lastEx

		// There is an issue that cannot connect to WS right away, so have to retry many times here
		for (int retry = 0; retry <= 10; retry++) {
			try {
				clientEndPoint = new WebsocketClientEndpoint(new URI(wsEngine))
				lastEx = null
				break
			} catch (Exception ex) {
				// Delay 2 seconds before retry
				WSBuiltInKeywords.delay(2)
				lastEx = ex
			}
		}

		if (lastEx != null) {
			throw lastEx
		}

		clientEndPoint.waitUntilClosed(timeOut, 1)
		this.wsMessage = clientEndPoint.getWSMessage()
		return this
	}

	public WebSocketClient verifyWSLog(String expectedLogs) {
		JSONCompare.assertEquals(expectedLogs, "[${this.wsMessage}]")
		return this
	}
}
