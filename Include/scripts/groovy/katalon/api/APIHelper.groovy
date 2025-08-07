package katalon.api
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
import com.kms.katalon.core.annotation.Keyword

class APIHelper {
	
	static ResponseObject callAPI(TestObject request) {
		// Send request
		def response = WS.sendRequest(request)
		return response
	}

	
	static ResponseObject callAndVerifyAPI(TestObject request) {
		// Send request and verify
		def response = WS.sendRequestAndVerify(request)
		return response
	}

	
	static boolean verifyStatusCode(ResponseObject response, int expectedStatusCode) {
		int actualStatusCode = response.getStatusCode()
		if (actualStatusCode != expectedStatusCode) {
			KeywordUtil.markFailed("Expected status code ${expectedStatusCode} but got ${actualStatusCode}")
			return false
		} else {
			KeywordUtil.markPassed("Status code verification passed: ${actualStatusCode}")
			return true
		}
	}

	
	static boolean verifyResponseContainsKeyword(ResponseObject response, String keyword) {
		String responseBody = response.getResponseText()
		if (responseBody.contains(keyword)) {
			KeywordUtil.markPassed("Response body contains the keyword: '${keyword}'")
			return true
		} else {
			KeywordUtil.markFailed("Keyword '${keyword}' not found in response body.")
			return false
		}
	}

	static boolean verifyResponseContainsKeywords(ResponseObject response, String... keywords) {
		return verifyResponseContainsKeywords(response.getResponseText(), keywords)
	}

	static boolean verifyResponseContainsKeywordByJsonPath(ResponseObject response, String jsonPath, String keyword) {
		return verifyResponseContainsKeywordByJsonPath(response.getResponseText(), jsonPath, keyword)
	}

	static boolean verifyResponseContainsKeywordsByJsonPath(ResponseObject response, String jsonPath, String... keywords) {
		return verifyResponseContainsKeywordsByJsonPath(response.getResponseText(), jsonPath, keywords)
	}

	
	static boolean verifyResponseContainsValue(ResponseObject response, String key, def expectedValue) {
		return verifyResponseContainsValue(response.getResponseText(), key, expectedValue)
	}
	
	
	static boolean verifyResponseContainsValueByJsonPath(ResponseObject response, String jsonPath, def expectedValue) {
		return verifyResponseContainsValueByJsonPath(response.getResponseText(), jsonPath, expectedValue)
	}
	
	
	static boolean verifyResponseContainsKeywords(String response, String... keywords) {
		for(keyword in keywords) {
			if (!response.contains(keyword)) {
				KeywordUtil.markFailed("Keyword '${keyword}' not found in response body.")
				return false
			}
		}

		KeywordUtil.markPassed("Response body contains the keyword: '${keywords}'")
		return true
	}
	
	
	static boolean verifyResponseContainsKeywordsByJsonPath(Object response, String jsonPath, String... keywords) {
		def pathParts = jsonPath.split(/\.(?![^\[]*\])/)
		try {

			def current = response instanceof String ? traversePath(pathParts, new JsonSlurper().parseText(response)) : traversePath(pathParts, response)

			for(keyword in keywords) {
				if (!current?.toString()?.contains(keyword)) {
					KeywordUtil.markFailed("The value at '${jsonPath}' does not contain keyword: '${keyword}'. Actual value: '${current}'")
					return false
				}
			}

			KeywordUtil.markPassed("The value at '${jsonPath}' contains keyword: '${keywords}'")
			return true
		} catch (Exception e) {
			KeywordUtil.markFailed("Could not evaluate JSON path '${jsonPath}': ${e.message}")
		}
	}
	
	
	static boolean verifyResponseContainsKeywordByJsonPath(Object response, String jsonPath, String keyword) {
		def pathParts = jsonPath.split(/\.(?![^\[]*\])/)
	
		try {
			def current = response instanceof String ? traversePath(pathParts, new JsonSlurper().parseText(response)) : traversePath(pathParts, response)

	
			if (current?.toString()?.contains(keyword)) {
				KeywordUtil.markPassed("The value at '${jsonPath}' contains keyword: '${keyword}'")
				return true
			} else {
				KeywordUtil.markFailed("The value at '${jsonPath}' does not contain keyword: '${keyword}'. Actual value: '${current}'")
				return false
			}
	
		} catch (Exception e) {
			KeywordUtil.markFailed("Could not evaluate JSON path '${jsonPath}': ${e.message}")
		}
	}
	
	static boolean verifyResponseContainsValue(Object response, String key, def expectedValue) {
		def json = response instanceof String ? new JsonSlurper().parseText(response) : response
		def actualValue = json[key]
		if (actualValue == expectedValue) {
			KeywordUtil.markPassed("Key '${key}' has expected value: ${expectedValue}")
			return true
		} else {
			KeywordUtil.markFailed("Expected '${key}' = '${expectedValue}', but got '${actualValue}'")
			return false
		}
	}

	

	static boolean verifyResponseContainsValueByJsonPath(Object response, String jsonPath, def expectedValue) {
		def pathParts = jsonPath.split(/\.(?![^\[]*\])/)
		def current = response instanceof String ? new JsonSlurper().parseText(response) : response

		// If root is a list, assume first item
		if (current instanceof List) {
			current = current[0]
		}

		try {
			for (String part : pathParts) {
				if (part.contains('[')) {
					def key = part.replaceAll(/\[.*$/, '')
					def index = part.replaceAll(/^.*\[/, '').replaceAll(/\]/, '').toInteger()
					current = current[key][index]
				} else {
					current = current[part]
				}
			}

			// Unwrap if it's a single-item list
			if (current instanceof List && current.size() == 1) {
				current = current[0]
			}

			if (current == expectedValue) {
				KeywordUtil.markPassed("Value at path '${jsonPath}' matches expected: ${expectedValue}")
				return true
			} else {
				KeywordUtil.markFailed("Value at path '${jsonPath}' was '${current}', expected '${expectedValue}'")
				return false
			}
		} catch (Exception e) {
			KeywordUtil.markFailed("Path '${jsonPath}' not found or inaccessible: ${e.message}")
			return false
		}
	}

	
	static def getValueFromResponseByKey(ResponseObject response, String key) {
		def responseBody = response.getResponseText()
		def json = new JsonSlurper().parseText(responseBody)
		if (json.containsKey(key)) {
			KeywordUtil.markPassed("Found key '${key}' with value: ${json[key]}")
			return json[key]
		} else {
			KeywordUtil.markFailed("Key '${key}' not found in response.")
			return null
		}
	}

	
	static def getValueByJsonPath(ResponseObject response, String jsonPath) {
		def json = new JsonSlurper().parseText(response.getResponseText())
		def pathParts = jsonPath.split(/\.(?![^\[]*\])/)
		def current = json
		try {
			for (String part : pathParts) {
				if (part.contains('[')) {
					// Handle array access like items[0]
					def key = part.replaceAll(/\[.*$/, '')
					def index = part.replaceAll(/^.*\[/, '').replaceAll(/\]/, '').toInteger()
					current = current[key][index]
				} else {
					current = current[part]
				}
			}

			KeywordUtil.markPassed("Found value at path '${jsonPath}': ${current}")
			return current
		} catch (Exception e) {
			KeywordUtil.markFailed("Failed to get value at path '${jsonPath}': ${e.message}")
			return null
		}
	}

	static private Object traversePath(String[] pathParts, Object current) {
		for (String part : pathParts) {
			if (part.contains('[')) {
				def key = part.replaceAll(/\[.*$/, '')
				def index = part.replaceAll(/^.*\[/, '').replaceAll(/\]/, '').toInteger()
				current = current[key][index]
			} else {
				current = current[part]
			}
		}
		return current
	}
}
