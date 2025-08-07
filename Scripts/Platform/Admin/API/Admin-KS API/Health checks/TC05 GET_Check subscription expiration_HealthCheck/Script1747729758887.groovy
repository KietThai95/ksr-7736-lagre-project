import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper

APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Check subscription expiration'))