import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import katalon.api.APIHelper

APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Release license'))