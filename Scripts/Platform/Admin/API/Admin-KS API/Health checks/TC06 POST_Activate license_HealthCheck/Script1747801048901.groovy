import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import katalon.api.APIHelper
import katalon.utilities.CommonUtility

sessionId = CommonUtility.generateFormattedString()
APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Activate license',[('sessionId') : sessionId]))
