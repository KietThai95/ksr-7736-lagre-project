<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>Get Form data</name>
   <tag></tag>
   <elementGuidId>10fb6c9e-7997-45b3-82a6-19dc904c0048</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>true</autoUpdateContent>
   <connectionTimeout>-1</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;datasource\&quot;: {\n        \&quot;id\&quot;: ${chartDashboardId},\n        \&quot;type\&quot;: \&quot;table\&quot;\n    },\n    \&quot;queries\&quot;: [\n        {\n            \&quot;time_range\&quot;: \&quot;DATEADD(DATETIME(\\\&quot;now\\\&quot;), -28, day) : now\&quot;,\n            \&quot;extras\&quot;: {\n                \&quot;time_grain_sqla\&quot;: \&quot;P1W\&quot;,\n                \&quot;having\&quot;: \&quot;\&quot;,\n                \&quot;where\&quot;: \&quot;\&quot;\n            },\n            \&quot;columns\&quot;: ${allColumns}\n        }\n    ],\n    \&quot;form_data\&quot;: {\n        \&quot;slice_id\&quot;: ${sliceId},\n        \&quot;cache_timeout\&quot;: 86400,\n        \&quot;row_limit\&quot;: 1000,\n        \&quot;extra_form_data\&quot;: {\n            \&quot;time_range\&quot;: \&quot;DATEADD(DATETIME(\\\&quot;now\\\&quot;), -28, day) : now\&quot;,\n            \&quot;time_grain_sqla\&quot;: \&quot;P1W\&quot;\n        },\n        \&quot;dashboardId\&quot;: ${reportDashboardId},\n        \&quot;result_format\&quot;: \&quot;json\&quot;,\n        \&quot;result_type\&quot;: \&quot;full\&quot;\n    },\n    \&quot;result_format\&quot;: \&quot;json\&quot;,\n    \&quot;result_type\&quot;: \&quot;full\&quot;\n}&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>x-guesttoken</name>
      <type>Main</type>
      <value>${guestToken}</value>
      <webElementGuid>bf6f1c5d-c434-43b0-8517-352b04e608dc</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>87a9580d-2bd2-4d09-8224-fdeccf2e0c4e</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.2.0</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${supersetUrl}/api/v1/chart/data?form_data=%7B%22slice_id%22%3A${sliceId}%7D&amp;dashboard_id=${reportDashboardId}</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>-1</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>GlobalVariable.supersetUrl</defaultValue>
      <description></description>
      <id>2a766af9-5825-4f61-9778-2866adf35c19</id>
      <masked>false</masked>
      <name>supersetUrl</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>f67020c1-d8b7-4702-b26a-e9ffe0943a33</id>
      <masked>false</masked>
      <name>sliceId</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>03d6a326-3e52-41ae-a532-013754f6c408</id>
      <masked>false</masked>
      <name>reportDashboardId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.guestToken</defaultValue>
      <description></description>
      <id>4c4ca112-ee9c-4cba-a4d0-abdf8062988d</id>
      <masked>false</masked>
      <name>guestToken</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>48280ac9-d586-4a12-8061-1f3a0bf326a4</id>
      <masked>false</masked>
      <name>chartDashboardId</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.projectId</defaultValue>
      <description></description>
      <id>02597343-d7ef-4430-837d-73eb530dc347</id>
      <masked>false</masked>
      <name>projectId</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>5adf58f2-d409-4237-a180-b736e579e5c6</id>
      <masked>false</masked>
      <name>allColumns</name>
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
