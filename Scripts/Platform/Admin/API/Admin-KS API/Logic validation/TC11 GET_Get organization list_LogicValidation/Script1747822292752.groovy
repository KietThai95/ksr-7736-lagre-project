import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.util.stream.Collectors

import groovy.json.JsonSlurper
import internal.GlobalVariable
import katalon.api.APIHelper

getOrgList = APIHelper.callAndVerifyAPI(findTestObject('Platform/Admin-KS/Get organization list'))
List<Object> responseText = new JsonSlurper().parseText(getOrgList.getResponseText())
assert responseText.size() > 0

APIHelper.verifyResponseContainsKeywords(responseText[0].toString(), "id", "name", "orgFeatureFlag", "hasOfflineLicense", "subscribed", "kreLicense","accountId","accountUUID")


APIHelper.verifyResponseContainsKeywordsByJsonPath(responseText[0], "orgFeatureFlag", "organizationId", "subDomain", "strictDomain","sso","testOpsIntegration","whitelistIp")
