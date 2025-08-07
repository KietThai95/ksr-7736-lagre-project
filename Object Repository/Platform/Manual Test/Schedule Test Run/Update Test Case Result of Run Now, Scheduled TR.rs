<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Update Test Case Result of Run Now, Scheduled TR</name>
   <tag></tag>
   <elementGuidId>c387d267-c57c-47f5-b4c1-a439bfcea900</elementGuidId>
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
   <connectionTimeout>-1</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;timerStatus\&quot;: \&quot;END\&quot;,\n    \&quot;testCaseResult\&quot;: \&quot;PASSED\&quot;,\n    \&quot;testSuiteId\&quot;: ${testSuiteId},\n    \&quot;testCaseId\&quot;: ${testCaseId},\n    \&quot;testCaseOrder\&quot;: 1,\n    \&quot;testSuiteName\&quot;: \&quot;Test Suite is having 1 test case\&quot;,\n    \&quot;testSuitePath\&quot;: \&quot;Test Suites\&quot;,\n    \&quot;testCaseName\&quot;: \&quot;Verify that the UI of dialog Enter Test Run Result is the same with design\&quot;,\n    \&quot;testCasePath\&quot;: \&quot;Test Cases/TestOps Gen 3/Executions\&quot;,\n    \&quot;testSuiteTestProjectId\&quot;: ${testSuiteTestProjectId}\n}&quot;,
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
      <webElementGuid>7a59b296-a970-4133-8e99-c88fd3647159</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>dbc9a998-ce65-4767-94cc-088f68f907ae</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>5bc12242-b667-46a3-9ca8-91e06d6948bb</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://prodgen3platform.katalon.io/project/929347/executions/11215/testpak?configurationId=24510&amp;testCaseId=26574355-9044971-1</value>
      <webElementGuid>332079a2-64b9-4344-92bc-b4507fe0d790</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;134&quot;, &quot;Not:A-Brand&quot;;v=&quot;24&quot;, &quot;Google Chrome&quot;;v=&quot;134&quot;</value>
      <webElementGuid>89eea074-40c3-4434-b61d-82f5e01f9367</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>ae5dc575-f2b4-4389-8aa6-1ae946385ff4</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>355405a4-2910-4bea-9958-36035ba40073</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36</value>
      <webElementGuid>591c775b-bd0b-4734-8fb5-9d1f45a9afcd</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>0860fe11-5848-4075-b2ee-b73b3bb26e16</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>da6babf1-e5d3-46ec-9f02-605b8c6df167</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>f4763b10-68e0-46de-9256-ca5a05aa910d</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${katalonApiUrl}/v2/manual-test/executions/${executionId}/environments/${environmentId}/results</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>-1</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>ea3bc425-a6ae-4f47-9993-2324e3fd1289</id>
      <masked>false</masked>
      <name>executionId</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>6cf2323d-724a-411a-b99a-0bcbd4be8707</id>
      <masked>false</masked>
      <name>environmentId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>3b8814aa-567f-43d2-a449-b16d14ad8469</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>2b0b8682-9d42-4a2d-a7fd-94aa653f5f59</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testSuiteId</defaultValue>
      <description></description>
      <id>4b94deba-a893-407a-9f61-a92d801bd2fc</id>
      <masked>false</masked>
      <name>testSuiteId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testCaseId</defaultValue>
      <description></description>
      <id>462ce74a-7693-42a6-90e5-3bef5845d145</id>
      <masked>false</masked>
      <name>testCaseId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testSuiteTestProjectId</defaultValue>
      <description></description>
      <id>273b169b-35a4-415c-a913-0af8cd268048</id>
      <masked>false</masked>
      <name>testSuiteTestProjectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.katalonApiUrl</defaultValue>
      <description></description>
      <id>2b44fe87-c289-4c9c-b965-a5240c054a94</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>21196728-e5d7-4e30-bb66-162cfc9b062e</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>b149f458-60ce-497e-992a-480336219baa</id>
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
