# SplunkHecConnectorsApi

All URIs are relative to *https://api.thousandeyes.com/v7*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createSplunkHecConnector**](SplunkHecConnectorsApi.md#createSplunkHecConnector) | **POST** /connectors/splunk-hec | Create Splunk HEC Connector |
| [**createSplunkHecConnectorWithHttpInfo**](SplunkHecConnectorsApi.md#createSplunkHecConnectorWithHttpInfo) | **POST** /connectors/splunk-hec | Create Splunk HEC Connector |
| [**deleteSplunkHecConnector**](SplunkHecConnectorsApi.md#deleteSplunkHecConnector) | **DELETE** /connectors/splunk-hec/{id} | Delete Splunk HEC Connector |
| [**deleteSplunkHecConnectorWithHttpInfo**](SplunkHecConnectorsApi.md#deleteSplunkHecConnectorWithHttpInfo) | **DELETE** /connectors/splunk-hec/{id} | Delete Splunk HEC Connector |
| [**getSplunkHecConnector**](SplunkHecConnectorsApi.md#getSplunkHecConnector) | **GET** /connectors/splunk-hec/{id} | Retrieve Splunk HEC Connector |
| [**getSplunkHecConnectorWithHttpInfo**](SplunkHecConnectorsApi.md#getSplunkHecConnectorWithHttpInfo) | **GET** /connectors/splunk-hec/{id} | Retrieve Splunk HEC Connector |
| [**getSplunkHecConnectors**](SplunkHecConnectorsApi.md#getSplunkHecConnectors) | **GET** /connectors/splunk-hec | List Splunk HEC Connectors |
| [**getSplunkHecConnectorsWithHttpInfo**](SplunkHecConnectorsApi.md#getSplunkHecConnectorsWithHttpInfo) | **GET** /connectors/splunk-hec | List Splunk HEC Connectors |
| [**listSplunkHecConnectorOperations**](SplunkHecConnectorsApi.md#listSplunkHecConnectorOperations) | **GET** /connectors/splunk-hec/{id}/operations | List assigned Operation IDs |
| [**listSplunkHecConnectorOperationsWithHttpInfo**](SplunkHecConnectorsApi.md#listSplunkHecConnectorOperationsWithHttpInfo) | **GET** /connectors/splunk-hec/{id}/operations | List assigned Operation IDs |
| [**setSplunkHecConnectorOperations**](SplunkHecConnectorsApi.md#setSplunkHecConnectorOperations) | **PUT** /connectors/splunk-hec/{id}/operations | Replace assigned Operation |
| [**setSplunkHecConnectorOperationsWithHttpInfo**](SplunkHecConnectorsApi.md#setSplunkHecConnectorOperationsWithHttpInfo) | **PUT** /connectors/splunk-hec/{id}/operations | Replace assigned Operation |
| [**updateSplunkHecConnector**](SplunkHecConnectorsApi.md#updateSplunkHecConnector) | **PUT** /connectors/splunk-hec/{id} | Update Splunk HEC Connector |
| [**updateSplunkHecConnectorWithHttpInfo**](SplunkHecConnectorsApi.md#updateSplunkHecConnectorWithHttpInfo) | **PUT** /connectors/splunk-hec/{id} | Update Splunk HEC Connector |



## createSplunkHecConnector

> SplunkHecConnector createSplunkHecConnector(CreateSplunkHecConnectorRequest)

Create Splunk HEC Connector

Creates an independent destination; assign it separately to an Operation. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        SplunkHecConnector splunkHecConnector = new SplunkHecConnector(); // SplunkHecConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.CreateSplunkHecConnectorRequest request = SplunkHecConnectorsApi.CreateSplunkHecConnectorRequest.builder()
                .splunkHecConnector(splunkHecConnector)
                .aid(aid)
                .build();
            SplunkHecConnector result = apiInstance.createSplunkHecConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#createSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**CreateSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#CreateSplunkHecConnectorRequest)|-|-|

### Return type

[**SplunkHecConnector**](SplunkHecConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Create Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## createSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> createSplunkHecConnector createSplunkHecConnectorWithHttpInfo(CreateSplunkHecConnectorRequest)

Create Splunk HEC Connector

Creates an independent destination; assign it separately to an Operation. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        SplunkHecConnector splunkHecConnector = new SplunkHecConnector(); // SplunkHecConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.CreateSplunkHecConnectorRequest request = SplunkHecConnectorsApi.CreateSplunkHecConnectorRequest.builder()
                .splunkHecConnector(splunkHecConnector)
                .aid(aid)
                .build();
            ApiResponse<SplunkHecConnector> response = apiInstance.createSplunkHecConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#createSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**CreateSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#CreateSplunkHecConnectorRequest)|-|-|

### Return type

ApiResponse<[**SplunkHecConnector**](SplunkHecConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Create Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="CreateSplunkHecConnectorRequest"></a>
## CreateSplunkHecConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **splunkHecConnector** | [**SplunkHecConnector**](SplunkHecConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## deleteSplunkHecConnector

> void deleteSplunkHecConnector(DeleteSplunkHecConnectorRequest)

Delete Splunk HEC Connector

Deletes this Connector and its association, leaving the Operation and its enabled intent intact. A surviving unassociated Operation does not deliver data. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.DeleteSplunkHecConnectorRequest request = SplunkHecConnectorsApi.DeleteSplunkHecConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            apiInstance.deleteSplunkHecConnector(request);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#deleteSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**DeleteSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#DeleteSplunkHecConnectorRequest)|-|-|

### Return type


null (empty response body)

### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | No Content. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## deleteSplunkHecConnectorWithHttpInfo

> ApiResponse<Void> deleteSplunkHecConnector deleteSplunkHecConnectorWithHttpInfo(DeleteSplunkHecConnectorRequest)

Delete Splunk HEC Connector

Deletes this Connector and its association, leaving the Operation and its enabled intent intact. A surviving unassociated Operation does not deliver data. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.DeleteSplunkHecConnectorRequest request = SplunkHecConnectorsApi.DeleteSplunkHecConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<Void> response = apiInstance.deleteSplunkHecConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#deleteSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**DeleteSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#DeleteSplunkHecConnectorRequest)|-|-|

### Return type


ApiResponse<Void>

### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | No Content. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="DeleteSplunkHecConnectorRequest"></a>
## DeleteSplunkHecConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getSplunkHecConnector

> SplunkHecConnector getSplunkHecConnector(GetSplunkHecConnectorRequest)

Retrieve Splunk HEC Connector

Returns the Connector with configured secrets/header values masked as *****. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.GetSplunkHecConnectorRequest request = SplunkHecConnectorsApi.GetSplunkHecConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            SplunkHecConnector result = apiInstance.getSplunkHecConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#getSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**GetSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#GetSplunkHecConnectorRequest)|-|-|

### Return type

[**SplunkHecConnector**](SplunkHecConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Retrieve Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> getSplunkHecConnector getSplunkHecConnectorWithHttpInfo(GetSplunkHecConnectorRequest)

Retrieve Splunk HEC Connector

Returns the Connector with configured secrets/header values masked as *****. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.GetSplunkHecConnectorRequest request = SplunkHecConnectorsApi.GetSplunkHecConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<SplunkHecConnector> response = apiInstance.getSplunkHecConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#getSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**GetSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#GetSplunkHecConnectorRequest)|-|-|

### Return type

ApiResponse<[**SplunkHecConnector**](SplunkHecConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Retrieve Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetSplunkHecConnectorRequest"></a>
## GetSplunkHecConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getSplunkHecConnectors

> SplunkHecConnectors getSplunkHecConnectors(GetSplunkHecConnectorsRequest)

List Splunk HEC Connectors

Lists Connectors in the selected account group, including unassociated resources. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.GetSplunkHecConnectorsRequest request = SplunkHecConnectorsApi.GetSplunkHecConnectorsRequest.builder()
                .aid(aid)
                .build();
            SplunkHecConnectors result = apiInstance.getSplunkHecConnectors(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#getSplunkHecConnectors");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**GetSplunkHecConnectorsRequest**](SplunkHecConnectorsApi.md#GetSplunkHecConnectorsRequest)|-|-|

### Return type

[**SplunkHecConnectors**](SplunkHecConnectors.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List Splunk HEC Connectors successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getSplunkHecConnectorsWithHttpInfo

> ApiResponse<SplunkHecConnectors> getSplunkHecConnectors getSplunkHecConnectorsWithHttpInfo(GetSplunkHecConnectorsRequest)

List Splunk HEC Connectors

Lists Connectors in the selected account group, including unassociated resources. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.GetSplunkHecConnectorsRequest request = SplunkHecConnectorsApi.GetSplunkHecConnectorsRequest.builder()
                .aid(aid)
                .build();
            ApiResponse<SplunkHecConnectors> response = apiInstance.getSplunkHecConnectorsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#getSplunkHecConnectors");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**GetSplunkHecConnectorsRequest**](SplunkHecConnectorsApi.md#GetSplunkHecConnectorsRequest)|-|-|

### Return type

ApiResponse<[**SplunkHecConnectors**](SplunkHecConnectors.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List Splunk HEC Connectors successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetSplunkHecConnectorsRequest"></a>
## GetSplunkHecConnectorsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## listSplunkHecConnectorOperations

> Assignments listSplunkHecConnectorOperations(ListSplunkHecConnectorOperationsRequest)

List assigned Operation IDs

Returns zero or one assigned Operation ID. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.ListSplunkHecConnectorOperationsRequest request = SplunkHecConnectorsApi.ListSplunkHecConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            Assignments result = apiInstance.listSplunkHecConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#listSplunkHecConnectorOperations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**ListSplunkHecConnectorOperationsRequest**](SplunkHecConnectorsApi.md#ListSplunkHecConnectorOperationsRequest)|-|-|

### Return type

[**Assignments**](Assignments.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List assigned Operation IDs successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## listSplunkHecConnectorOperationsWithHttpInfo

> ApiResponse<Assignments> listSplunkHecConnectorOperations listSplunkHecConnectorOperationsWithHttpInfo(ListSplunkHecConnectorOperationsRequest)

List assigned Operation IDs

Returns zero or one assigned Operation ID. Requires IntegrationsRead; account-group and source access checks also apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.ListSplunkHecConnectorOperationsRequest request = SplunkHecConnectorsApi.ListSplunkHecConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<Assignments> response = apiInstance.listSplunkHecConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#listSplunkHecConnectorOperations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**ListSplunkHecConnectorOperationsRequest**](SplunkHecConnectorsApi.md#ListSplunkHecConnectorOperationsRequest)|-|-|

### Return type

ApiResponse<[**Assignments**](Assignments.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List assigned Operation IDs successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="ListSplunkHecConnectorOperationsRequest"></a>
## ListSplunkHecConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## setSplunkHecConnectorOperations

> Assignments setSplunkHecConnectorOperations(SetSplunkHecConnectorOperationsRequest)

Replace assigned Operation

Replaces the zero-or-one assignment; [] unassigns. Operations and Connectors may exist independently. Reject an Operation already assigned elsewhere instead of moving it. Assignment changes preserve enabled intent. Customers cannot change associations on partner-managed Operations (403). Compatibility, account and busy-resource validation failures return 400. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        List<String> requestBody = ["cb1b8033-ea2d-4e9b-a920-fe87850693cf"]; // List<String> |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.SetSplunkHecConnectorOperationsRequest request = SplunkHecConnectorsApi.SetSplunkHecConnectorOperationsRequest.builder()
                .id(id)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            Assignments result = apiInstance.setSplunkHecConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#setSplunkHecConnectorOperations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**SetSplunkHecConnectorOperationsRequest**](SplunkHecConnectorsApi.md#SetSplunkHecConnectorOperationsRequest)|-|-|

### Return type

[**Assignments**](Assignments.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Replace assigned Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## setSplunkHecConnectorOperationsWithHttpInfo

> ApiResponse<Assignments> setSplunkHecConnectorOperations setSplunkHecConnectorOperationsWithHttpInfo(SetSplunkHecConnectorOperationsRequest)

Replace assigned Operation

Replaces the zero-or-one assignment; [] unassigns. Operations and Connectors may exist independently. Reject an Operation already assigned elsewhere instead of moving it. Assignment changes preserve enabled intent. Customers cannot change associations on partner-managed Operations (403). Compatibility, account and busy-resource validation failures return 400. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        List<String> requestBody = ["cb1b8033-ea2d-4e9b-a920-fe87850693cf"]; // List<String> |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.SetSplunkHecConnectorOperationsRequest request = SplunkHecConnectorsApi.SetSplunkHecConnectorOperationsRequest.builder()
                .id(id)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            ApiResponse<Assignments> response = apiInstance.setSplunkHecConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#setSplunkHecConnectorOperations");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**SetSplunkHecConnectorOperationsRequest**](SplunkHecConnectorsApi.md#SetSplunkHecConnectorOperationsRequest)|-|-|

### Return type

ApiResponse<[**Assignments**](Assignments.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Replace assigned Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="SetSplunkHecConnectorOperationsRequest"></a>
## SetSplunkHecConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **requestBody** | [**List&lt;String&gt;**](String.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## updateSplunkHecConnector

> SplunkHecConnector updateSplunkHecConnector(UpdateSplunkHecConnectorRequest)

Update Splunk HEC Connector

Updates the existing Connector using the public Connector replacement and masked-secret rules. With unchanged authentication type, exact ***** restores stored secret values; literals replace them. Missing original secrets cannot be restored. Do not rely on omitted credentials to retain stored values. Header mask restoration matches exact names and occurrences; ambiguous partial masking of repeated names is rejected. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        SplunkHecConnector splunkHecConnector = new SplunkHecConnector(); // SplunkHecConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.UpdateSplunkHecConnectorRequest request = SplunkHecConnectorsApi.UpdateSplunkHecConnectorRequest.builder()
                .id(id)
                .splunkHecConnector(splunkHecConnector)
                .aid(aid)
                .build();
            SplunkHecConnector result = apiInstance.updateSplunkHecConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#updateSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**UpdateSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#UpdateSplunkHecConnectorRequest)|-|-|

### Return type

[**SplunkHecConnector**](SplunkHecConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Update Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## updateSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> updateSplunkHecConnector updateSplunkHecConnectorWithHttpInfo(UpdateSplunkHecConnectorRequest)

Update Splunk HEC Connector

Updates the existing Connector using the public Connector replacement and masked-secret rules. With unchanged authentication type, exact ***** restores stored secret values; literals replace them. Missing original secrets cannot be restored. Do not rely on omitted credentials to retain stored values. Header mask restoration matches exact names and occurrences; ambiguous partial masking of repeated names is rejected. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.SplunkHecConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        SplunkHecConnectorsApi apiInstance = new SplunkHecConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        SplunkHecConnector splunkHecConnector = new SplunkHecConnector(); // SplunkHecConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            SplunkHecConnectorsApi.UpdateSplunkHecConnectorRequest request = SplunkHecConnectorsApi.UpdateSplunkHecConnectorRequest.builder()
                .id(id)
                .splunkHecConnector(splunkHecConnector)
                .aid(aid)
                .build();
            ApiResponse<SplunkHecConnector> response = apiInstance.updateSplunkHecConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling SplunkHecConnectorsApi#updateSplunkHecConnector");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

|    Name      |    Type       | Description   |     Notes    |
|------------- | ------------- | ------------- | -------------|
| request | [**UpdateSplunkHecConnectorRequest**](SplunkHecConnectorsApi.md#UpdateSplunkHecConnectorRequest)|-|-|

### Return type

ApiResponse<[**SplunkHecConnector**](SplunkHecConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Update Splunk HEC Connector successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateSplunkHecConnectorRequest"></a>
## UpdateSplunkHecConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **splunkHecConnector** | [**SplunkHecConnector**](SplunkHecConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |
