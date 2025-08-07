import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper
import katalon.utilities.CommonUtility

sessionId = CommonUtility.generateFormattedString()

activateLicense = APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Activate license',[('sessionId') : sessionId]))

APIHelper.verifyResponseContainsKeywords(activateLicense, 'id','value','machineId', 'organization','expirationDate','createdAt','user','type','status','feature','number','mode')
APIHelper.verifyResponseContainsKeywordsByJsonPath(activateLicense, "organization", "orgFeatureFlag","id", "name","accountId")
APIHelper.verifyResponseContainsKeywordsByJsonPath(activateLicense, "user", "email", "id","trialExpirationDate","systemRole","samlSSO")

APIHelper.verifyResponseContainsValue(activateLicense, "type", "ENTERPRISE")
APIHelper.verifyResponseContainsValue(activateLicense, "status", "ACTIVE")
APIHelper.verifyResponseContainsValue(activateLicense, "feature", "PER_USER_KSE")

APIHelper.verifyResponseContainsValueByJsonPath(activateLicense, "user.email", "qeautomationkatalon@gmail.com")