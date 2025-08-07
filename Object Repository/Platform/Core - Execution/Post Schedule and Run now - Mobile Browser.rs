<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Post Schedule and Run now - Mobile Browser</name>
   <tag></tag>
   <elementGuidId>7e6dc6bc-b154-41ae-8559-642467b391af</elementGuidId>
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
  &quot;text&quot;: &quot;{\n    \&quot;name\&quot;: \&quot;Execution Mobile Browser From API\&quot;,\n    \&quot;configType\&quot;: \&quot;MULTIPLE_TEST_SUITE\&quot;,\n    \&quot;katalonCommand\&quot;: \&quot;\&quot;,\n    \&quot;genericCommand\&quot;: \&quot;\&quot;,\n    \&quot;repositoryId\&quot;: null,\n    \&quot;releaseId\&quot;: null,\n    \&quot;sprintId\&quot;: null,\n    \&quot;profileId\&quot;: ${executionProfileId},\n    \&quot;testRunType\&quot;: \&quot;MOBILE_BROWSER\&quot;,\n    \&quot;testSuiteRunConfigurations\&quot;: [\n        {\n            \&quot;testSuiteId\&quot;: ${testSuiteId},\n            \&quot;testProject\&quot;: {\n                \&quot;id\&quot;: ${testProjectId},\n                \&quot;type\&quot;: \&quot;GIT\&quot;,\n                \&quot;dirty\&quot;: false\n            }\n        }\n    ],\n    \&quot;configurations\&quot;: [\n        {\n            \&quot;os\&quot;: \&quot;ios\&quot;,\n            \&quot;osVersion\&quot;: \&quot;13.2\&quot;,\n            \&quot;deviceName\&quot;: \&quot;Apple iPhone X\&quot;,\n            \&quot;deviceFamily\&quot;: \&quot;iPhone\&quot;,\n            \&quot;deviceId\&quot;: \&quot;apple_iphone_x\&quot;,\n            \&quot;browser\&quot;: \&quot;safari\&quot;,\n            \&quot;browserVersion\&quot;: \&quot;latest\&quot;,\n            \&quot;browserType\&quot;: \&quot;ALL\&quot;,\n            \&quot;agentType\&quot;: \&quot;TEST_CLOUD_AGENT\&quot;,\n            \&quot;metadata\&quot;: {\n                \&quot;devicePool\&quot;: \&quot;sub_shared_pool\&quot;\n            }\n        },\n        {\n            \&quot;os\&quot;: \&quot;android\&quot;,\n            \&quot;osVersion\&quot;: \&quot;8\&quot;,\n            \&quot;deviceName\&quot;: \&quot;Any Phone\&quot;,\n            \&quot;deviceFamily\&quot;: \&quot;Phone\&quot;,\n            \&quot;deviceId\&quot;: \&quot;any_android_phone\&quot;,\n            \&quot;browser\&quot;: \&quot;chrome\&quot;,\n            \&quot;browserVersion\&quot;: \&quot;latest\&quot;,\n            \&quot;browserType\&quot;: \&quot;ALL\&quot;,\n            \&quot;agentType\&quot;: \&quot;TEST_CLOUD_AGENT\&quot;,\n            \&quot;metadata\&quot;: {\n                \&quot;devicePool\&quot;: \&quot;main_shared_pool\&quot;\n            }\n        }\n    ],\n    \&quot;visualTestingConfiguration\&quot;: {\n        \&quot;enabled\&quot;: false,\n        \&quot;baselineCollectionGroupOrder\&quot;: null\n    },\n    \&quot;scheduler\&quot;: null,\n    \&quot;ksVersion\&quot;: \&quot;latest\&quot;,\n    \&quot;testType\&quot;: \&quot;MOBILE_BROWSER\&quot;,\n    \&quot;schedule\&quot;: null\n}&quot;,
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
      <webElementGuid>99983a65-8486-4c16-9ff9-554535f313a9</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>95a4114a-4da3-416e-9d78-6b8aca04b685</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;136&quot;, &quot;Google Chrome&quot;;v=&quot;136&quot;, &quot;Not.A/Brand&quot;;v=&quot;99&quot;</value>
      <webElementGuid>0f5f9ac3-7708-413f-afcd-ede58fe17bd4</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>b1454c89-fe81-4a47-adc6-986641f24fbd</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUuid}</value>
      <webElementGuid>622f247c-4ecc-4611-8c67-e0430113d3d3</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/136.0.0.0 Safari/537.36</value>
      <webElementGuid>3bed8cf5-871c-4311-93c5-0392a1fb1523</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>f3f522ab-8b74-4982-bae8-9a0d9d1f299a</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>f21d6a3b-c164-464f-b0d6-8fb5812f981b</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>bdcfdba5-6290-4e9d-b720-320b4e138790</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${publicDomainUrl}/v2/schedules/test-runs</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>0</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>GlobalVariable.publicDomainUrl</defaultValue>
      <description></description>
      <id>e4dd1ac0-bd8c-4d4a-8825-a52cdf181191</id>
      <masked>false</masked>
      <name>publicDomainUrl</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>0c95cd2c-18fd-403b-ab9f-1c253c130b25</id>
      <masked>false</masked>
      <name>testProjectId</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>9734b593-658a-4478-949d-5efda509612e</id>
      <masked>false</masked>
      <name>executionProjectId</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>afbce087-4184-464f-902c-3ffbe4e76d20</id>
      <masked>false</masked>
      <name>testSuiteId</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>393bd2f2-b1ca-422c-854e-0f144252ab31</id>
      <masked>false</masked>
      <name>accountUuid</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>17729f68-9701-4903-8b14-d8eaa3aaba8e</id>
      <masked>false</masked>
      <name>token</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>1c453e6e-d0dc-4f32-8420-789efcfd01fe</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()

WS.verifyResponseStatusCode(response, 200)

assertThat(response.getStatusCode()).isEqualTo(200)</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
