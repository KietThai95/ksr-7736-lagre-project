import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper

getUserInfo = APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Get user info'))

APIHelper.verifyResponseContainsKeywords(getUserInfo,'id', 'email','firstName','lastName','configs','projects','teams','organizations','trialExpirationDate','uuid','systemRole','verified','lastLogin')
APIHelper.verifyResponseContainsKeywordsByJsonPath(getUserInfo, "configs","agentDownloadUrls", "proxyTunnelDownloadUrls", "testManagementConfiguration")

APIHelper.verifyResponseContainsValue(getUserInfo, "email", "qeautomationkatalon@gmail.com")
APIHelper.verifyResponseContainsValueByJsonPath(getUserInfo, "configs.serverUrl", GlobalVariable.adminUrl)
APIHelper.verifyResponseContainsValueByJsonPath(getUserInfo, "configs.testOpsBaseUrl", GlobalVariable.toUrl)
