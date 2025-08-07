<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Create attachments</name>
   <tag></tag>
   <elementGuidId>6f479f9c-d942-4955-8a52-d84a9487904a</elementGuidId>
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
  &quot;text&quot;: &quot;{\n    \&quot;activityId\&quot;: ${activityId},\n    \&quot;metadata\&quot;: {\n        \&quot;name\&quot;: \&quot;Screenshot.png\&quot;,\n        \&quot;sizeInByte\&quot;: 226575\n    }\n}&quot;,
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
      <webElementGuid>278dfb8f-f58c-41d2-9e42-a9fc47538a54</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>f669103e-628e-4b48-97ad-dfc7f9f74abb</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Project-Id</name>
      <type>Main</type>
      <value>${projectId}</value>
      <webElementGuid>2fffd5ce-3d81-43f6-8996-fdb3b645491c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://ac-71.qa.katalon.com/project/105/executions/8463/testpak?configurationId=15421&amp;testCaseId=649206-390828-1</value>
      <webElementGuid>a4be8859-bcd3-46bc-be47-4ef6aa8e181d</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;134&quot;, &quot;Not:A-Brand&quot;;v=&quot;24&quot;, &quot;Google Chrome&quot;;v=&quot;134&quot;</value>
      <webElementGuid>f7567f94-421f-4313-90f4-571a91055fb7</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>a2097e52-bf9d-454d-bd45-be6f5f18a0a8</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>X-Account-Id</name>
      <type>Main</type>
      <value>${accountUUID}</value>
      <webElementGuid>117885a9-0feb-4316-8a93-f8e759158200</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36</value>
      <webElementGuid>6c889026-26c3-4068-bbc7-7cfb45037c0c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>e5c7e82c-79d7-4691-8454-01d3042468b7</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>56587f99-482c-4d5a-af15-2694f3b58044</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Authorization</name>
      <type>Main</type>
      <value>Bearer ${token}</value>
      <webElementGuid>69ff4189-7090-43fa-b84b-91698879720b</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${katalonApiUrl}/v2/manual-test/attachments</restUrl>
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
      <id>12eefa80-a2bf-44e2-bb66-8e80c4c24e6e</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>9d6cbb12-ad2e-4a84-aa57-1b533903054a</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>5af9fc2e-bd61-46ed-9096-59648c63d3e7</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>1e124bfb-c767-44dd-9426-83b7e8156618</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>29058734-6ca1-4e3c-87fd-7477141b32d9</id>
      <masked>false</masked>
      <name>activityId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>33b2afbc-9f97-4edc-94a2-ab4f6ada1dfc</id>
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
