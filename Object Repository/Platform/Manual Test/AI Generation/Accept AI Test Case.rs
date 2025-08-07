<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Accept AI Test Case</name>
   <tag></tag>
   <elementGuidId>c57df196-ce41-42d9-9801-245b9f5f5437</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <authorizationRequest>
      <authorizationInfo>
         <entry>
            <key>bearerToken</key>
            <value>${token}</value>
         </entry>
      </authorizationInfo>
      <authorizationType>Bearer</authorizationType>
   </authorizationRequest>
   <autoUpdateContent>true</autoUpdateContent>
   <connectionTimeout>-1</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;[\n    {\n        \&quot;testEntities\&quot;: [\n            {\n                \&quot;action\&quot;: \&quot;CREATE\&quot;,\n                \&quot;resource\&quot;: \&quot;TEST_CASE\&quot;,\n                \&quot;data\&quot;: {\n                    \&quot;name\&quot;: \&quot;${firstTestCaseName}\&quot;,\n                    \&quot;path\&quot;: \&quot;Test Cases\&quot;,\n                    \&quot;description\&quot;: \&quot;${firstTestCaseDescription}\&quot;,\n                    \&quot;preCondition\&quot;: \&quot;${firstTestCasePreCondition}\&quot;,\n                    \&quot;linkedRequirementIds\&quot;: [\n                        ${requirementId}\n                    ]\n                }\n            }\n        ]\n    }\n]&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-platform</name>
      <type>Main</type>
      <value>&quot;macOS&quot;</value>
      <webElementGuid>85d98b5d-19e5-46e0-aa2c-71d25fd7f5f7</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>45083e64-1abd-4725-a2d6-58c389f59931</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>950241e8-6274-46ca-b33f-26085970b15a</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://katalonhub.katalon.io/project/1782827/plans/requirements/80591</value>
      <webElementGuid>f6394569-9fe2-4bb7-98e2-c2f458e262dc</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;136&quot;, &quot;Google Chrome&quot;;v=&quot;136&quot;, &quot;Not.A/Brand&quot;;v=&quot;99&quot;</value>
      <webElementGuid>d0129223-74b1-4be0-bb75-f87202d9acac</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>f57b41fb-5fba-4c7a-a01b-cbd36c80e5e2</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>06540da9-f71d-46a9-bc52-a9264fb1df53</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/136.0.0.0 Safari/537.36</value>
      <webElementGuid>860e3e10-c967-4fff-8eaf-ee1968d9ce75</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>85ea4dd1-b555-42ec-9202-807e87db4813</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>a4517b7a-b2dd-4c81-8c3f-df48832d75a3</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>6948b946-db2b-4357-8bd4-53dea6e739ab</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${katalonApiUrl}/v2/tm/repositories/test-entities</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>-1</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>GlobalVariable.katalonApiUrl</defaultValue>
      <description></description>
      <id>7a362127-5397-4521-ac1f-6e9928260664</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>0da6fdac-6aa8-4f70-9abd-dacbeaa9a44b</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>e18b8aac-72f0-4db0-bc54-68564ed7155f</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>1e92c96f-ad15-4f80-a056-32b5c6fbd89f</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.firstTestCaseName</defaultValue>
      <description></description>
      <id>ccd8f6d6-b0e1-4b02-88ed-c6e047deeef7</id>
      <masked>false</masked>
      <name>firstTestCaseName</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.firstTestCaseDescription</defaultValue>
      <description></description>
      <id>9583f15e-74d0-412d-8b1f-a7460d3ca18b</id>
      <masked>false</masked>
      <name>firstTestCaseDescription</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.firstTestCasePreCondition</defaultValue>
      <description></description>
      <id>ff102d5f-af37-4bec-a7d0-da9ed321d086</id>
      <masked>false</masked>
      <name>firstTestCasePreCondition</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.requirementId</defaultValue>
      <description></description>
      <id>959f1be8-ff07-4d8f-9b86-81b1b74b3e06</id>
      <masked>false</masked>
      <name>requirementId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>daa34f16-8054-4b18-ba7d-93e96039e33f</id>
      <masked>false</masked>
      <name>token</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
