<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Upload Attachment</name>
   <tag></tag>
   <elementGuidId>d862d581-ebf0-42d8-92f5-d1879906a2e1</elementGuidId>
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
  &quot;text&quot;: &quot;\u003c?xml version\u003d\&quot;1.0\&quot; encoding\u003d\&quot;UTF-8\&quot; standalone\u003d\&quot;no\&quot;?\u003e\n\u003clog\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eSTART\u003c/level\u003e\n    \u003cmethod\u003estartSuite\u003c/method\u003e\n    \u003cmessage\u003eStart Test Suite : New Test User\u003c/message\u003e\n    \u003cproperty name\u003d\&quot;id\&quot;\u003eTest Suites/No test suite\u003c/property\u003e\n    \u003cproperty name\u003d\&quot;name\&quot;\u003eNew Test User\u003c/property\u003e\n    \u003cproperty name\u003d\&quot;testProjectId\&quot;\u003e{{projectId}}\u003c/property\u003e\n    \u003cproperty name\u003d\&quot;totalTestCases\&quot;\u003e1\u003c/property\u003e\n  \u003c/record\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eRUN_DATA\u003c/level\u003e\n    \u003cmethod\u003elogMessage\u003c/method\u003e\n    \u003cmessage\u003eos \u003d macOS 14.1.1\u003c/message\u003e\n    \u003cproperty name\u003d\&quot;os\&quot;\u003emacOS 14.1.1\u003c/property\u003e\n  \u003c/record\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eSTART\u003c/level\u003e\n    \u003cmethod\u003estartTest\u003c/method\u003e\n    \u003cmessage\u003eStart Test Case : Test Cases/Son Dao 2024080201 - GenAI\u003c/message\u003e\n    \u003cproperty name\u003d\&quot;id\&quot;\u003eTest Cases/Son Dao 2024080201 - GenAI\u003c/property\u003e\n    \u003cproperty name\u003d\&quot;name\&quot;\u003eSon Dao 2024080201 - GenAI\u003c/property\u003e\n    \u003cproperty name\u003d\&quot;testCaseLinkGuid\&quot;\u003e{{testCaseUuid}}\u003c/property\u003e\n  \u003c/record\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eFAILED\u003c/level\u003e\n    \u003cclass\u003ecom.kms.katalon.core.logging.XmlKeywordLogger\u003c/class\u003e\n    \u003cmethod\u003elogMessage\u003c/method\u003e\n    \u003cmessage\u003eTest Cases/Son Dao 2024080201 - GenAI\u003c/message\u003e\n  \u003c/record\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eEND\u003c/level\u003e\n    \u003cmethod\u003eendTest\u003c/method\u003e\n    \u003cmessage\u003eEnd Test Case : Test Cases/Son Dao 2024080201 - GenAI\u003c/message\u003e\n  \u003c/record\u003e\n  \u003crecord\u003e\n    \u003cdate\u003e2024-08-16T01:31:17Z\u003c/date\u003e\n    \u003cmillis\u003e1723771877000\u003c/millis\u003e\n    \u003clevel\u003eEND\u003c/level\u003e\n    \u003cclass\u003ecom.kms.katalon.core.logging.XmlKeywordLogger\u003c/class\u003e\n    \u003cmethod\u003eendSuite\u003c/method\u003e\n    \u003cmessage\u003eEnd Test Suite : Test Suites/New Test Suite\u003c/message\u003e\n  \u003c/record\u003e\n\u003c/log\u003e&quot;,
  &quot;contentType&quot;: &quot;application/xml&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-platform</name>
      <type>Main</type>
      <value>&quot;macOS&quot;</value>
      <webElementGuid>6611ccfb-de7f-4e3c-9688-15e8e70a2e77</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Referer</name>
      <type>Main</type>
      <value>https://ac-71.qa.katalon.com/project/105/executions/9718/testpak?configurationId=15510&amp;testCaseId=649206-390828-1</value>
      <webElementGuid>4d8c73ea-8a70-4e3f-b601-e4b46ee9226c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua</name>
      <type>Main</type>
      <value>&quot;Chromium&quot;;v=&quot;134&quot;, &quot;Not:A-Brand&quot;;v=&quot;24&quot;, &quot;Google Chrome&quot;;v=&quot;134&quot;</value>
      <webElementGuid>45c534f0-9c56-4cae-855b-53c6c1697f54</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>sec-ch-ua-mobile</name>
      <type>Main</type>
      <value>?0</value>
      <webElementGuid>ec7b05ba-4873-45e2-9983-4a1df35d457c</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36</value>
      <webElementGuid>269c811a-550b-445f-9990-4ac86a434e8e</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json, text/plain, */*</value>
      <webElementGuid>92371c74-598e-4e90-ae3b-5f887dcb7d00</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/xml</value>
      <webElementGuid>b0f08ea1-0f6c-4b99-a2bd-087bb7a625e6</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.1.1</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>PUT</restRequestMethod>
   <restUrl>${UploadUrl}</restUrl>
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
      <id>88115495-33ad-4321-a12e-9fa8920b3b4e</id>
      <masked>false</masked>
      <name>UploadUrl</name>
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
