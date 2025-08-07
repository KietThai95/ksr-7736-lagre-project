<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Get TCs list</name>
   <tag></tag>
   <elementGuidId>c4658e9d-d682-4c1f-a457-83575cce6e62</elementGuidId>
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
   <httpBodyContent></httpBodyContent>
   <httpBodyType></httpBodyType>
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
      <name>X-Organization-Id</name>
      <type>Main</type>
      <value>${organizationId}</value>
      <webElementGuid>5adc7b04-0c3d-4bde-afe8-771d2864acab</webElementGuid>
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
      <name>Referer</name>
      <type>Main</type>
      <value>https://katalonhub.katalon.io/project/1782827/plans/requirements/80591</value>
      <webElementGuid>c40a29a9-219f-4cc2-9345-6fce5c9b5f56</webElementGuid>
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
      <value>${accountUUID}</value>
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
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>GET</restRequestMethod>
   <restUrl>${katalonApiUrl}/v2/authoring/ai-assist-sessions/${sessionId}</restUrl>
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
      <id>c5559ba5-6edd-4e57-a5e4-04cd64f70d1a</id>
      <masked>false</masked>
      <name>katalonApiUrl</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>c2bd3d76-8e6f-44ba-98da-5c5afbe3898b</id>
      <masked>false</masked>
      <name>sessionId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.organizationId</defaultValue>
      <description></description>
      <id>e4940930-cd64-4b2d-baf3-0226a365596a</id>
      <masked>false</masked>
      <name>organizationId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>94415b1d-c4d6-402d-bdb8-132146bdb893</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.accountUUID</defaultValue>
      <description></description>
      <id>9c50af6b-ad77-41fe-bbb9-f6e19b507f74</id>
      <masked>false</masked>
      <name>accountUUID</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.encodedToken</defaultValue>
      <description></description>
      <id>9bb8e68f-476c-4153-b8ad-3794fee2c51e</id>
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
