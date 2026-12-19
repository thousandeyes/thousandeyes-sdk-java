# OpenTelemetryConnectorsApi

All URIs are relative to *https://api.thousandeyes.com/v7*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createOpenTelemetryConnector**](OpenTelemetryConnectorsApi.md#createOpenTelemetryConnector) | **POST** /connectors/opentelemetry | Create OpenTelemetry Connector |
| [**createOpenTelemetryConnectorWithHttpInfo**](OpenTelemetryConnectorsApi.md#createOpenTelemetryConnectorWithHttpInfo) | **POST** /connectors/opentelemetry | Create OpenTelemetry Connector |
| [**deleteOpenTelemetryConnector**](OpenTelemetryConnectorsApi.md#deleteOpenTelemetryConnector) | **DELETE** /connectors/opentelemetry/{id} | Delete OpenTelemetry Connector |
| [**deleteOpenTelemetryConnectorWithHttpInfo**](OpenTelemetryConnectorsApi.md#deleteOpenTelemetryConnectorWithHttpInfo) | **DELETE** /connectors/opentelemetry/{id} | Delete OpenTelemetry Connector |
| [**getOpenTelemetryConnector**](OpenTelemetryConnectorsApi.md#getOpenTelemetryConnector) | **GET** /connectors/opentelemetry/{id} | Retrieve OpenTelemetry Connector |
| [**getOpenTelemetryConnectorWithHttpInfo**](OpenTelemetryConnectorsApi.md#getOpenTelemetryConnectorWithHttpInfo) | **GET** /connectors/opentelemetry/{id} | Retrieve OpenTelemetry Connector |
| [**getOpenTelemetryConnectors**](OpenTelemetryConnectorsApi.md#getOpenTelemetryConnectors) | **GET** /connectors/opentelemetry | List OpenTelemetry Connectors |
| [**getOpenTelemetryConnectorsWithHttpInfo**](OpenTelemetryConnectorsApi.md#getOpenTelemetryConnectorsWithHttpInfo) | **GET** /connectors/opentelemetry | List OpenTelemetry Connectors |
| [**listOpenTelemetryConnectorOperations**](OpenTelemetryConnectorsApi.md#listOpenTelemetryConnectorOperations) | **GET** /connectors/opentelemetry/{id}/operations | Retrieve the assigned operation |
| [**listOpenTelemetryConnectorOperationsWithHttpInfo**](OpenTelemetryConnectorsApi.md#listOpenTelemetryConnectorOperationsWithHttpInfo) | **GET** /connectors/opentelemetry/{id}/operations | Retrieve the assigned operation |
| [**setOpenTelemetryConnectorOperations**](OpenTelemetryConnectorsApi.md#setOpenTelemetryConnectorOperations) | **PUT** /connectors/opentelemetry/{id}/operations | Replace assigned Operation |
| [**setOpenTelemetryConnectorOperationsWithHttpInfo**](OpenTelemetryConnectorsApi.md#setOpenTelemetryConnectorOperationsWithHttpInfo) | **PUT** /connectors/opentelemetry/{id}/operations | Replace assigned Operation |
| [**updateOpenTelemetryConnector**](OpenTelemetryConnectorsApi.md#updateOpenTelemetryConnector) | **PUT** /connectors/opentelemetry/{id} | Update OpenTelemetry Connector |
| [**updateOpenTelemetryConnectorWithHttpInfo**](OpenTelemetryConnectorsApi.md#updateOpenTelemetryConnectorWithHttpInfo) | **PUT** /connectors/opentelemetry/{id} | Update OpenTelemetry Connector |



## createOpenTelemetryConnector

> OpenTelemetryConnector createOpenTelemetryConnector(CreateOpenTelemetryConnectorRequest)

Create OpenTelemetry Connector

Creates an OpenTelemetry connector.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        OpenTelemetryConnector openTelemetryConnector = new OpenTelemetryConnector(); // OpenTelemetryConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.CreateOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.CreateOpenTelemetryConnectorRequest.builder()
                .openTelemetryConnector(openTelemetryConnector)
                .aid(aid)
                .build();
            OpenTelemetryConnector result = apiInstance.createOpenTelemetryConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#createOpenTelemetryConnector");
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
| request | [**CreateOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#CreateOpenTelemetryConnectorRequest)|-|-|

### Return type

[**OpenTelemetryConnector**](OpenTelemetryConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |

## createOpenTelemetryConnectorWithHttpInfo

> ApiResponse<OpenTelemetryConnector> createOpenTelemetryConnector createOpenTelemetryConnectorWithHttpInfo(CreateOpenTelemetryConnectorRequest)

Create OpenTelemetry Connector

Creates an OpenTelemetry connector.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        OpenTelemetryConnector openTelemetryConnector = new OpenTelemetryConnector(); // OpenTelemetryConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.CreateOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.CreateOpenTelemetryConnectorRequest.builder()
                .openTelemetryConnector(openTelemetryConnector)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryConnector> response = apiInstance.createOpenTelemetryConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#createOpenTelemetryConnector");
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
| request | [**CreateOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#CreateOpenTelemetryConnectorRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryConnector**](OpenTelemetryConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |


<a id="CreateOpenTelemetryConnectorRequest"></a>
## CreateOpenTelemetryConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **openTelemetryConnector** | [**OpenTelemetryConnector**](OpenTelemetryConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## deleteOpenTelemetryConnector

> void deleteOpenTelemetryConnector(DeleteOpenTelemetryConnectorRequest)

Delete OpenTelemetry Connector

Deletes the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated operation is retained.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.DeleteOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.DeleteOpenTelemetryConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            apiInstance.deleteOpenTelemetryConnector(request);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#deleteOpenTelemetryConnector");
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
| request | [**DeleteOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#DeleteOpenTelemetryConnectorRequest)|-|-|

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

## deleteOpenTelemetryConnectorWithHttpInfo

> ApiResponse<Void> deleteOpenTelemetryConnector deleteOpenTelemetryConnectorWithHttpInfo(DeleteOpenTelemetryConnectorRequest)

Delete OpenTelemetry Connector

Deletes the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated operation is retained.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.DeleteOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.DeleteOpenTelemetryConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<Void> response = apiInstance.deleteOpenTelemetryConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#deleteOpenTelemetryConnector");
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
| request | [**DeleteOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#DeleteOpenTelemetryConnectorRequest)|-|-|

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


<a id="DeleteOpenTelemetryConnectorRequest"></a>
## DeleteOpenTelemetryConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getOpenTelemetryConnector

> OpenTelemetryConnector getOpenTelemetryConnector(GetOpenTelemetryConnectorRequest)

Retrieve OpenTelemetry Connector

Returns the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            OpenTelemetryConnector result = apiInstance.getOpenTelemetryConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#getOpenTelemetryConnector");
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
| request | [**GetOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#GetOpenTelemetryConnectorRequest)|-|-|

### Return type

[**OpenTelemetryConnector**](OpenTelemetryConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The requested OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryConnectorWithHttpInfo

> ApiResponse<OpenTelemetryConnector> getOpenTelemetryConnector getOpenTelemetryConnectorWithHttpInfo(GetOpenTelemetryConnectorRequest)

Retrieve OpenTelemetry Connector

Returns the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryConnector> response = apiInstance.getOpenTelemetryConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#getOpenTelemetryConnector");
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
| request | [**GetOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#GetOpenTelemetryConnectorRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryConnector**](OpenTelemetryConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The requested OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetOpenTelemetryConnectorRequest"></a>
## GetOpenTelemetryConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getOpenTelemetryConnectors

> OpenTelemetryConnectors getOpenTelemetryConnectors(GetOpenTelemetryConnectorsRequest)

List OpenTelemetry Connectors

Returns a list of OpenTelemetry connectors.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorsRequest request = OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorsRequest.builder()
                .aid(aid)
                .build();
            OpenTelemetryConnectors result = apiInstance.getOpenTelemetryConnectors(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#getOpenTelemetryConnectors");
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
| request | [**GetOpenTelemetryConnectorsRequest**](OpenTelemetryConnectorsApi.md#GetOpenTelemetryConnectorsRequest)|-|-|

### Return type

[**OpenTelemetryConnectors**](OpenTelemetryConnectors.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of OpenTelemetry connectors. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryConnectorsWithHttpInfo

> ApiResponse<OpenTelemetryConnectors> getOpenTelemetryConnectors getOpenTelemetryConnectorsWithHttpInfo(GetOpenTelemetryConnectorsRequest)

List OpenTelemetry Connectors

Returns a list of OpenTelemetry connectors.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorsRequest request = OpenTelemetryConnectorsApi.GetOpenTelemetryConnectorsRequest.builder()
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryConnectors> response = apiInstance.getOpenTelemetryConnectorsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#getOpenTelemetryConnectors");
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
| request | [**GetOpenTelemetryConnectorsRequest**](OpenTelemetryConnectorsApi.md#GetOpenTelemetryConnectorsRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryConnectors**](OpenTelemetryConnectors.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of OpenTelemetry connectors. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetOpenTelemetryConnectorsRequest"></a>
## GetOpenTelemetryConnectorsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## listOpenTelemetryConnectorOperations

> OperationAssignments listOpenTelemetryConnectorOperations(ListOpenTelemetryConnectorOperationsRequest)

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
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.ListOpenTelemetryConnectorOperationsRequest request = OpenTelemetryConnectorsApi.ListOpenTelemetryConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            OperationAssignments result = apiInstance.listOpenTelemetryConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#listOpenTelemetryConnectorOperations");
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
| request | [**ListOpenTelemetryConnectorOperationsRequest**](OpenTelemetryConnectorsApi.md#ListOpenTelemetryConnectorOperationsRequest)|-|-|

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

## listOpenTelemetryConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> listOpenTelemetryConnectorOperations listOpenTelemetryConnectorOperationsWithHttpInfo(ListOpenTelemetryConnectorOperationsRequest)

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
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.ListOpenTelemetryConnectorOperationsRequest request = OpenTelemetryConnectorsApi.ListOpenTelemetryConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<OperationAssignments> response = apiInstance.listOpenTelemetryConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#listOpenTelemetryConnectorOperations");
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
| request | [**ListOpenTelemetryConnectorOperationsRequest**](OpenTelemetryConnectorsApi.md#ListOpenTelemetryConnectorOperationsRequest)|-|-|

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


<a id="ListOpenTelemetryConnectorOperationsRequest"></a>
## ListOpenTelemetryConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## setOpenTelemetryConnectorOperations

> OperationAssignments setOpenTelemetryConnectorOperations(SetOpenTelemetryConnectorOperationsRequest)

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
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        List<String> requestBody = ["cb1b8033-ea2d-4e9b-a920-fe87850693cf"]; // List<String> |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.SetOpenTelemetryConnectorOperationsRequest request = OpenTelemetryConnectorsApi.SetOpenTelemetryConnectorOperationsRequest.builder()
                .id(id)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            OperationAssignments result = apiInstance.setOpenTelemetryConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#setOpenTelemetryConnectorOperations");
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
| request | [**SetOpenTelemetryConnectorOperationsRequest**](OpenTelemetryConnectorsApi.md#SetOpenTelemetryConnectorOperationsRequest)|-|-|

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

## setOpenTelemetryConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> setOpenTelemetryConnectorOperations setOpenTelemetryConnectorOperationsWithHttpInfo(SetOpenTelemetryConnectorOperationsRequest)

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
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        List<String> requestBody = ["cb1b8033-ea2d-4e9b-a920-fe87850693cf"]; // List<String> |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.SetOpenTelemetryConnectorOperationsRequest request = OpenTelemetryConnectorsApi.SetOpenTelemetryConnectorOperationsRequest.builder()
                .id(id)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            ApiResponse<OperationAssignments> response = apiInstance.setOpenTelemetryConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#setOpenTelemetryConnectorOperations");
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
| request | [**SetOpenTelemetryConnectorOperationsRequest**](OpenTelemetryConnectorsApi.md#SetOpenTelemetryConnectorOperationsRequest)|-|-|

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


<a id="SetOpenTelemetryConnectorOperationsRequest"></a>
## SetOpenTelemetryConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **requestBody** | [**List&lt;String&gt;**](String.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## updateOpenTelemetryConnector

> OpenTelemetryConnector updateOpenTelemetryConnector(UpdateOpenTelemetryConnectorRequest)

Update OpenTelemetry Connector

Updates the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        OpenTelemetryConnector openTelemetryConnector = new OpenTelemetryConnector(); // OpenTelemetryConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.UpdateOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.UpdateOpenTelemetryConnectorRequest.builder()
                .id(id)
                .openTelemetryConnector(openTelemetryConnector)
                .aid(aid)
                .build();
            OpenTelemetryConnector result = apiInstance.updateOpenTelemetryConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#updateOpenTelemetryConnector");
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
| request | [**UpdateOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#UpdateOpenTelemetryConnectorRequest)|-|-|

### Return type

[**OpenTelemetryConnector**](OpenTelemetryConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |

## updateOpenTelemetryConnectorWithHttpInfo

> ApiResponse<OpenTelemetryConnector> updateOpenTelemetryConnector updateOpenTelemetryConnectorWithHttpInfo(UpdateOpenTelemetryConnectorRequest)

Update OpenTelemetry Connector

Updates the OpenTelemetry connector specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryConnectorsApi apiInstance = new OpenTelemetryConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        OpenTelemetryConnector openTelemetryConnector = new OpenTelemetryConnector(); // OpenTelemetryConnector |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryConnectorsApi.UpdateOpenTelemetryConnectorRequest request = OpenTelemetryConnectorsApi.UpdateOpenTelemetryConnectorRequest.builder()
                .id(id)
                .openTelemetryConnector(openTelemetryConnector)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryConnector> response = apiInstance.updateOpenTelemetryConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryConnectorsApi#updateOpenTelemetryConnector");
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
| request | [**UpdateOpenTelemetryConnectorRequest**](OpenTelemetryConnectorsApi.md#UpdateOpenTelemetryConnectorRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryConnector**](OpenTelemetryConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated OpenTelemetry connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | A connector with the same name and type already exists in the account group. |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateOpenTelemetryConnectorRequest"></a>
## UpdateOpenTelemetryConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **openTelemetryConnector** | [**OpenTelemetryConnector**](OpenTelemetryConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |
