<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Create Run Now TR</name>
   <tag></tag>
   <elementGuidId>79d8e748-d1c2-4383-87a4-e1b3552af668</elementGuidId>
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
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;name\&quot;: \&quot;${testRunName}\&quot;,\n    \&quot;testSuiteRunConfigurations\&quot;: [\n        {\n            \&quot;testSuiteId\&quot;: ${testSuiteId}\n        }\n    ],\n    \&quot;configType\&quot;: \&quot;MANUAL\&quot;,\n    \&quot;repositoryId\&quot;: ${repositoryId},\n    \&quot;configurations\&quot;: [\n        {\n            \&quot;os\&quot;: \&quot;others\&quot;,\n            \&quot;osVersion\&quot;: \&quot;\&quot;,\n            \&quot;browser\&quot;: \&quot;others\&quot;,\n            \&quot;browserVersion\&quot;: \&quot;\&quot;\n        }\n    ],\n    \&quot;visualTestingConfiguration\&quot;: {\n        \&quot;enabled\&quot;: false\n    },\n    \&quot;executor\&quot;: \&quot;${executor}\&quot;\n}&quot;,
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
      <webElementGuid>4a70ac5d-204f-484f-8a91-19148fdf53c3</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>3d0cd544-cac9-4182-be8c-bfbeec7f0444</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>e9140576-54f1-4577-b0b9-867837ff5690</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://prodgen3platform.katalon.io/project/929347/executions/types/manual/schedules/create</value>
      <webElementGuid>14efa387-5d30-4d3e-9846-50d472fd3cb0</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;134&quot;, &quot;Not:A-Brand&quot;;v=&quot;24&quot;, &quot;Google Chrome&quot;;v=&quot;134&quot;</value>
      <webElementGuid>e0ac6bb9-2e9b-4295-bcf7-d196ef15c62c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>6fed0f77-f96c-4610-9ea4-42185e70f3d0</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>b3faae06-f9ef-4ac1-a543-39f9b5f4c9ac</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36</value>
      <webElementGuid>b4c2a8ef-9227-4ef1-a112-f4c8f7e19d22</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>39632548-dadd-4944-8870-4d1eb3885d24</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>51d9c51f-fc14-4fe8-8fed-40f19d93d702</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>0f1962e4-a6cb-4b26-a6df-f66d9e215355</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${katalonApiUrl}/v2/schedules/test-runs</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>0</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>48f4256b-41e1-4510-b44f-16c756c0cac5</id>
      <masked>false</masked>
      <name>token</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.katalonApiUrl</defaultValue>
      <description></description>
      <id>6ac5aa1c-29bc-455e-966e-b0fe1dcfe1ed</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testSuiteId</defaultValue>
      <description></description>
      <id>10d91cad-62a0-4d50-b63c-d3b7421d5d7b</id>
      <masked>false</masked>
      <name>testSuiteId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.repositoryId</defaultValue>
      <description></description>
      <id>db26f5eb-158a-4aae-b766-9171bc3356dc</id>
      <masked>false</masked>
      <name>repositoryId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.executor</defaultValue>
      <description></description>
      <id>3cd1abd6-6398-4ad0-a74f-1b32d8b24ddd</id>
      <masked>false</masked>
      <name>executor</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>a15062d7-d5c7-49f1-80f3-6d3989082493</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>9c7d299f-7719-409f-8008-3fab4664aa8b</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>5be2c8a5-0218-477d-81f4-4123e8e0b4d6</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testRunName</defaultValue>
      <description></description>
      <id>f8647334-670f-4c0e-bcd9-8e72c6375f70</id>
      <masked>false</masked>
      <name>testRunName</name>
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
