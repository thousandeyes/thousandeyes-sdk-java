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
| [**listSplunkHecConnectorOperations**](SplunkHecConnectorsApi.md#listSplunkHecConnectorOperations) | **GET** /connectors/splunk-hec/{id}/operations | Retrieve the assigned operation |
| [**listSplunkHecConnectorOperationsWithHttpInfo**](SplunkHecConnectorsApi.md#listSplunkHecConnectorOperationsWithHttpInfo) | **GET** /connectors/splunk-hec/{id}/operations | Retrieve the assigned operation |
| [**setSplunkHecConnectorOperations**](SplunkHecConnectorsApi.md#setSplunkHecConnectorOperations) | **PUT** /connectors/splunk-hec/{id}/operations | Replace assigned Operation |
| [**setSplunkHecConnectorOperationsWithHttpInfo**](SplunkHecConnectorsApi.md#setSplunkHecConnectorOperationsWithHttpInfo) | **PUT** /connectors/splunk-hec/{id}/operations | Replace assigned Operation |
| [**updateSplunkHecConnector**](SplunkHecConnectorsApi.md#updateSplunkHecConnector) | **PUT** /connectors/splunk-hec/{id} | Update Splunk HEC Connector |
| [**updateSplunkHecConnectorWithHttpInfo**](SplunkHecConnectorsApi.md#updateSplunkHecConnectorWithHttpInfo) | **PUT** /connectors/splunk-hec/{id} | Update Splunk HEC Connector |



## createSplunkHecConnector

> SplunkHecConnector createSplunkHecConnector(CreateSplunkHecConnectorRequest)

Create Splunk HEC Connector

Creates a Splunk HEC connector.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **201** | The created Splunk HEC connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |

## createSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> createSplunkHecConnector createSplunkHecConnectorWithHttpInfo(CreateSplunkHecConnectorRequest)

Create Splunk HEC Connector

Creates a Splunk HEC connector.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **201** | The created Splunk HEC connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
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

Deletes the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated operation is retained.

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

Deletes the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated operation is retained.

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

Returns the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | The requested Splunk HEC connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> getSplunkHecConnector getSplunkHecConnectorWithHttpInfo(GetSplunkHecConnectorRequest)

Retrieve Splunk HEC Connector

Returns the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | The requested Splunk HEC connector. |  -  |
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

Returns a list of Splunk HEC connectors.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | A list of Splunk HEC connectors. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getSplunkHecConnectorsWithHttpInfo

> ApiResponse<SplunkHecConnectors> getSplunkHecConnectors getSplunkHecConnectorsWithHttpInfo(GetSplunkHecConnectorsRequest)

List Splunk HEC Connectors

Returns a list of Splunk HEC connectors.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | A list of Splunk HEC connectors. |  -  |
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

> OperationAssignments listSplunkHecConnectorOperations(ListSplunkHecConnectorOperationsRequest)

Retrieve the assigned operation

Returns the operation assigned to the connector, if any.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  Use &#x60;operations&#x60; for typed operation references. The deprecated &#x60;items&#x60; field contains IDs for compatibility with existing clients.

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
            OperationAssignments result = apiInstance.listSplunkHecConnectorOperations(request);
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

[**OperationAssignments**](OperationAssignments.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The operation assignment for the connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## listSplunkHecConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> listSplunkHecConnectorOperations listSplunkHecConnectorOperationsWithHttpInfo(ListSplunkHecConnectorOperationsRequest)

Retrieve the assigned operation

Returns the operation assigned to the connector, if any.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  Use &#x60;operations&#x60; for typed operation references. The deprecated &#x60;items&#x60; field contains IDs for compatibility with existing clients.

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
            ApiResponse<OperationAssignments> response = apiInstance.listSplunkHecConnectorOperationsWithHttpInfo(request);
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

ApiResponse<[**OperationAssignments**](OperationAssignments.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The operation assignment for the connector. |  -  |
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

> OperationAssignments setSplunkHecConnectorOperations(SetSplunkHecConnectorOperationsRequest)

Replace assigned Operation

Assigns an operation to the connector, replacing any existing assignment.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  An empty list removes the assignment. Assignment changes leave enabled unchanged. Unassigned operations do not export data.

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
            OperationAssignments result = apiInstance.setSplunkHecConnectorOperations(request);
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

[**OperationAssignments**](OperationAssignments.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated operation assignment. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## setSplunkHecConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> setSplunkHecConnectorOperations setSplunkHecConnectorOperationsWithHttpInfo(SetSplunkHecConnectorOperationsRequest)

Replace assigned Operation

Assigns an operation to the connector, replacing any existing assignment.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  An empty list removes the assignment. Assignment changes leave enabled unchanged. Unassigned operations do not export data.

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
            ApiResponse<OperationAssignments> response = apiInstance.setSplunkHecConnectorOperationsWithHttpInfo(request);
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

ApiResponse<[**OperationAssignments**](OperationAssignments.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated operation assignment. |  -  |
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

Updates the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | The updated Splunk HEC connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |

## updateSplunkHecConnectorWithHttpInfo

> ApiResponse<SplunkHecConnector> updateSplunkHecConnector updateSplunkHecConnectorWithHttpInfo(UpdateSplunkHecConnectorRequest)

Update Splunk HEC Connector

Updates the Splunk HEC connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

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
| **200** | The updated Splunk HEC connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateSplunkHecConnectorRequest"></a>
## UpdateSplunkHecConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **splunkHecConnector** | [**SplunkHecConnector**](SplunkHecConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |
