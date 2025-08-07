import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper

getToken = APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Get token'))
APIHelper.verifyResponseContainsKeywords(getToken, 'access_token', 'refresh_token', 'token_type', 'expires_in', 'scope')