<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Start the Run Now, Scheduled TR</name>
   <tag></tag>
   <elementGuidId>b431c671-638f-41a1-b089-a3d07d796854</elementGuidId>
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
  &quot;text&quot;: &quot;{\n    \&quot;timerStatus\&quot;: \&quot;RUNNING\&quot;,\n    \&quot;testCaseResult\&quot;: \&quot;TODO\&quot;,\n    \&quot;testSuiteId\&quot;: ${testSuiteId},\n    \&quot;testCaseId\&quot;: ${testCaseId},\n    \&quot;testCaseOrder\&quot;: 1,\n    \&quot;testSuiteName\&quot;: \&quot;Test Suite is having 1 test case\&quot;,\n    \&quot;testSuitePath\&quot;: \&quot;Test Suites\&quot;,\n    \&quot;testCaseName\&quot;: \&quot;Verify that the UI of dialog Enter Test Run Result is the same with design\&quot;,\n    \&quot;testCasePath\&quot;: \&quot;Test Cases/TestOps Gen 3/Executions\&quot;,\n    \&quot;testSuiteTestProjectId\&quot;: ${testSuiteTestProjectId}\n}&quot;,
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
      <webElementGuid>4b7f9947-fdd1-4d62-a6e0-b1b3c132521a</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>35e0b31d-c7e6-4421-bfe1-054401fc73e2</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>1a125d4d-4997-4c6b-8355-5673772cc0bc</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://prodgen3platform.katalon.io/project/929347/executions/11214/testpak?configurationId=24509&amp;testCaseId=26574355-9044971-1</value>
      <webElementGuid>3fb3fe19-0a8e-470e-8eb5-705d021b549d</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;134&quot;, &quot;Not:A-Brand&quot;;v=&quot;24&quot;, &quot;Google Chrome&quot;;v=&quot;134&quot;</value>
      <webElementGuid>18e70308-e00f-408d-b404-6cdbedac311d</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>dfa8ddba-c234-4054-ba4c-171cbe0a3a8e</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>3c6f7147-e0ca-42c0-98c1-271da89390a0</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36</value>
      <webElementGuid>e98b3fff-139a-4008-993e-e0ae190ce184</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>f45b1f49-4111-49a5-b01e-63c2d22f6692</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>df19c4b5-b485-4ac4-b0a3-da581639d6e8</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>4cc2133b-4092-456e-8c12-4a5a9115277a</webElementGuid>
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
      <id>73f781c4-4121-4f46-8d9f-fa7e3fb818ea</id>
      <masked>false</masked>
      <name>executionId</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>88266337-020a-488f-8647-938f3167e4fc</id>
      <masked>false</masked>
      <name>environmentId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>58bc318a-1a82-4780-9fa3-8bbe59166b3e</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>15c11267-8913-41d8-8e27-439114e7b6a5</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testSuiteId</defaultValue>
      <description></description>
      <id>d8f0c7c6-d159-475f-b9d1-0cce0cbaca5c</id>
      <masked>false</masked>
      <name>testSuiteId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testCaseId</defaultValue>
      <description></description>
      <id>0b94c430-477c-4204-b8d6-1d0e07b32e27</id>
      <masked>false</masked>
      <name>testCaseId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.testSuiteTestProjectId</defaultValue>
      <description></description>
      <id>9a75aa90-81d2-4cf8-9545-827c9dca3fac</id>
      <masked>false</masked>
      <name>testSuiteTestProjectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.katalonApiUrl</defaultValue>
      <description></description>
      <id>58e52390-9547-400a-87c4-a998734ace9c</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>462dca40-3864-45f9-a32c-4ce9a1aa4105</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>b214be68-cee7-49bb-9a17-4155256e0e2c</id>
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
