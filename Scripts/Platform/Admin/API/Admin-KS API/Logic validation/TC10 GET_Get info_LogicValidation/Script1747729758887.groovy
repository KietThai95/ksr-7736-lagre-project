import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper


getInfo = APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Get info'))

APIHelper.verifyResponseContainsKeywords(getInfo, 'git','build','profiles','stripePublicApi')