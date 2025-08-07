import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.testcloud.MainService
import ro.skyah.comparator.CompareMode as CompareMode

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.getFirst()
	
'Login to get the token'
Page.nav(LoginService)
	.loginWithEncryptedPwd(user.email, user.pwd)
	.getToken()

// Currently, when sending this request with an invalid token, the API returns 500 Internal Server Error --> temporary comment until the issue is fixed
/*'Call get testcloud environment API without authorization and verify the status code and response body content'
Page.nav(MainService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/te/test-cloud-environments")
	.setHeader('TC-Channel', 'G5')
	.sendGetRequest()
	.verifyStatusCode(401)
	.verifyResponseBodyContentEqual('KatOne\'s authentication failed!')*/

'Set up the expected environment for G5'
String expected = 
"""
[
	{
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "chrome",
        "browserDisplayName": "Chrome",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "msedge",
        "browserDisplayName": "Edge Chromium",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "firefox",
        "browserDisplayName": "Firefox",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "linux",
        "osDisplayName": "Linux",
        "browser": "chrome",
        "browserDisplayName": "Chrome",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "linux",
        "osDisplayName": "Linux",
        "browser": "firefox",
        "browserDisplayName": "Firefox",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    }
]
"""

'Call testcloud environment API verify the response contains the expected environment'
Page.nav(MainService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/te/test-cloud-environments")
	.setHeader('TC-Channel', 'G5')
	.setBearerAuthorizationHeader()
	.sendGetRequest()
	.verifyStatusCode(200)
	.verifyJSONResponseBodyEqual(expected, CompareMode.JSON_OBJECT_NON_EXTENSIBLE)

'Set up the expected environment for G4'
expected = 
"""
[
	{
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "chrome",
        "browserDisplayName": "Chrome",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "msedge",
        "browserDisplayName": "Edge Chromium",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "firefox",
        "browserDisplayName": "Firefox",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "windows",
        "osDisplayName": "Windows",
        "browser": "internet explorer",
        "browserDisplayName": "Internet Explorer",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "linux",
        "osDisplayName": "Linux",
        "browser": "chrome",
        "browserDisplayName": "Chrome",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "linux",
        "osDisplayName": "Linux",
        "browser": "firefox",
        "browserDisplayName": "Firefox",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
	{
        "id": ".*",
        "os": "macos",
        "osDisplayName": "MacOS",
        "browser": "chrome",
        "browserDisplayName": "Chrome",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "macos",
        "osDisplayName": "MacOS",
        "browser": "msedge",
        "browserDisplayName": "Edge Chromium",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "macos",
        "osDisplayName": "MacOS",
        "browser": "firefox",
        "browserDisplayName": "Firefox",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    },
    {
        "id": ".*",
        "os": "macos",
        "osDisplayName": "MacOS",
        "browser": "safari",
        "browserDisplayName": "Safari",
        "browserVersion": "[0-9]+",
		"browserVersionType": "stable"
    }
]
"""

'Call testcloud environment API verify the response contains the expected environment'
Page.nav(MainService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/te/test-cloud-environments")
	.setBearerAuthorizationHeader()
	.sendGetRequest()
	.verifyStatusCode(200)
	.verifyJSONResponseBodyEqual(expected, CompareMode.JSON_OBJECT_NON_EXTENSIBLE)
