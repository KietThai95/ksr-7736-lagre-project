<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Accept AI Test Case is regenerated test steps</name>
   <tag></tag>
   <elementGuidId>0ad8b8a5-1e3a-4adc-92ba-95a26789fb4d</elementGuidId>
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
  &quot;text&quot;: &quot;[\n    {\n        \&quot;testEntities\&quot;: [\n            {\n                \&quot;action\&quot;: \&quot;CREATE\&quot;,\n                \&quot;resource\&quot;: \&quot;TEST_CASE\&quot;,\n                \&quot;data\&quot;: {\n                    \&quot;name\&quot;: \&quot;${thirdTestCaseName}\&quot;,\n                    \&quot;path\&quot;: \&quot;Test Cases\&quot;,\n                    \&quot;description\&quot;: \&quot;${thirdTestCaseDescription}\&quot;,\n                    \&quot;preCondition\&quot;: \&quot;${thirdTestCasePreCondition}\&quot;,\n                    \&quot;linkedRequirementIds\&quot;: [\n                        ${requirementId}\n                    ]\n                }\n            }\n        ]\n    }\n]&quot;,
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
      <webElementGuid>5a236d49-442f-4cf3-8283-36350a648d06</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>7e8701d9-0794-4111-8a6b-138f19912973</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>83ebac2c-19b2-4209-879a-cd2b4f990eba</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://katalonhub.katalon.io/project/1782827/plans/requirements/80591</value>
      <webElementGuid>49486a9e-2612-4642-8ad1-66713c34c86c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;136&quot;, &quot;Google Chrome&quot;;v=&quot;136&quot;, &quot;Not.A/Brand&quot;;v=&quot;99&quot;</value>
      <webElementGuid>e7041116-193e-4b1b-a2a2-5b7a335bf96b</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>896db128-b02b-4016-bccb-2347e6658cc1</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>b1e0ac37-a8ef-45fe-9c59-b3b4185a1f33</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/136.0.0.0 Safari/537.36</value>
      <webElementGuid>27964833-715c-4ebe-ac95-e0629faf6270</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>7a2dc973-bb07-48b1-8f58-8d0e9a7663e7</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>086fd0f0-8fbb-423f-b4f7-8017053bf627</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>e5ba0a4c-9515-45e1-b920-e770bb8a4fda</webElementGuid>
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
      <id>f6ccc248-2a6e-4880-8a0c-5a11060fd102</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>8e082499-26db-4dde-a100-47209c3a5b31</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>cdf781f4-4251-4a7b-b132-ed713f0b65b9</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>eeebedd7-ac27-424d-aa5d-98eb584c5441</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.thirdTestCaseName</defaultValue>
      <description></description>
      <id>138a4981-4d34-4523-93dd-546ec9b8a008</id>
      <masked>false</masked>
      <name>thirdTestCaseName</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.thirdTestCaseDescription</defaultValue>
      <description></description>
      <id>6a8dcd7f-1491-4105-8219-bd8e42cb8c61</id>
      <masked>false</masked>
      <name>thirdTestCaseDescription</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.thirdTestCasePreCondition</defaultValue>
      <description></description>
      <id>e9de7ddc-45fd-444c-8276-d78373a9203a</id>
      <masked>false</masked>
      <name>thirdTestCasePreCondition</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.requirementId</defaultValue>
      <description></description>
      <id>2b9a89ce-3ff9-4e8a-a36b-c576e1bf174e</id>
      <masked>false</masked>
      <name>requirementId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>14477bb3-662f-4185-b8da-a4c591cefc6b</id>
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
