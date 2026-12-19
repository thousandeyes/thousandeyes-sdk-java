# OpenTelemetryOperationsApi

All URIs are relative to *https://api.thousandeyes.com/v7*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createOpenTelemetryOperation**](OpenTelemetryOperationsApi.md#createOpenTelemetryOperation) | **POST** /operations/opentelemetry | Create OpenTelemetry Operation |
| [**createOpenTelemetryOperationWithHttpInfo**](OpenTelemetryOperationsApi.md#createOpenTelemetryOperationWithHttpInfo) | **POST** /operations/opentelemetry | Create OpenTelemetry Operation |
| [**deleteOpenTelemetryOperation**](OpenTelemetryOperationsApi.md#deleteOpenTelemetryOperation) | **DELETE** /operations/opentelemetry/{id} | Delete OpenTelemetry Operation |
| [**deleteOpenTelemetryOperationWithHttpInfo**](OpenTelemetryOperationsApi.md#deleteOpenTelemetryOperationWithHttpInfo) | **DELETE** /operations/opentelemetry/{id} | Delete OpenTelemetry Operation |
| [**getOpenTelemetryOperation**](OpenTelemetryOperationsApi.md#getOpenTelemetryOperation) | **GET** /operations/opentelemetry/{id} | Retrieve OpenTelemetry Operation |
| [**getOpenTelemetryOperationWithHttpInfo**](OpenTelemetryOperationsApi.md#getOpenTelemetryOperationWithHttpInfo) | **GET** /operations/opentelemetry/{id} | Retrieve OpenTelemetry Operation |
| [**getOpenTelemetryOperations**](OpenTelemetryOperationsApi.md#getOpenTelemetryOperations) | **GET** /operations/opentelemetry | List OpenTelemetry Operations |
| [**getOpenTelemetryOperationsWithHttpInfo**](OpenTelemetryOperationsApi.md#getOpenTelemetryOperationsWithHttpInfo) | **GET** /operations/opentelemetry | List OpenTelemetry Operations |
| [**updateOpenTelemetryOperation**](OpenTelemetryOperationsApi.md#updateOpenTelemetryOperation) | **PUT** /operations/opentelemetry/{id} | Replace OpenTelemetry Operation |
| [**updateOpenTelemetryOperationWithHttpInfo**](OpenTelemetryOperationsApi.md#updateOpenTelemetryOperationWithHttpInfo) | **PUT** /operations/opentelemetry/{id} | Replace OpenTelemetry Operation |



## createOpenTelemetryOperation

> OpenTelemetryOperation createOpenTelemetryOperation(CreateOpenTelemetryOperationRequest)

Create OpenTelemetry Operation

Creates an OpenTelemetry operation.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  Selecting network/app synthetics tests by test ID also requires the *View tests* permission (&#x60;SETTINGS_TESTS_READ&#x60;).  Selecting Endpoint Experience tests by test ID also requires the *View endpoint experience tests* permission (&#x60;SETTINGS_ENDPOINT_TESTS_READ&#x60;).  Selecting Endpoint Experience tests or their tags, selecting Endpoint Agent tags, or exporting &#x60;web-rtc&#x60; also requires all of the following permissions:  * *View endpoint experience data that identifies Endpoint Agents* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_AGENT_DATA&#x60;) * *View endpoint experience data that identifies users* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_USER_DATA&#x60;) * *View endpoint experience data that identifies location* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_LOCATION_DATA&#x60;) * *View endpoint experience data that identifies network* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_NETWORK_DATA&#x60;) * *View endpoint experience data that identifies visited pages* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_PAGE_DATA&#x60;)  Exporting &#x60;activity-log&#x60; also requires the *View activity log for all users in account group* permission (&#x60;AUDIT_USER_EVENTS_READ_ALL_USERS_IN_ACCOUNT&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        OpenTelemetryOperation openTelemetryOperation = new OpenTelemetryOperation(); // OpenTelemetryOperation |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.CreateOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.CreateOpenTelemetryOperationRequest.builder()
                .openTelemetryOperation(openTelemetryOperation)
                .aid(aid)
                .build();
            OpenTelemetryOperation result = apiInstance.createOpenTelemetryOperation(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#createOpenTelemetryOperation");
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
| request | [**CreateOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#CreateOpenTelemetryOperationRequest)|-|-|

### Return type

[**OpenTelemetryOperation**](OpenTelemetryOperation.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | An operation with the same name already exists in the account group. |  -  |
| **412** | The maximum number of operations has been reached. |  -  |
| **500** | Internal server error |  -  |

## createOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> createOpenTelemetryOperation createOpenTelemetryOperationWithHttpInfo(CreateOpenTelemetryOperationRequest)

Create OpenTelemetry Operation

Creates an OpenTelemetry operation.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  Selecting network/app synthetics tests by test ID also requires the *View tests* permission (&#x60;SETTINGS_TESTS_READ&#x60;).  Selecting Endpoint Experience tests by test ID also requires the *View endpoint experience tests* permission (&#x60;SETTINGS_ENDPOINT_TESTS_READ&#x60;).  Selecting Endpoint Experience tests or their tags, selecting Endpoint Agent tags, or exporting &#x60;web-rtc&#x60; also requires all of the following permissions:  * *View endpoint experience data that identifies Endpoint Agents* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_AGENT_DATA&#x60;) * *View endpoint experience data that identifies users* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_USER_DATA&#x60;) * *View endpoint experience data that identifies location* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_LOCATION_DATA&#x60;) * *View endpoint experience data that identifies network* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_NETWORK_DATA&#x60;) * *View endpoint experience data that identifies visited pages* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_PAGE_DATA&#x60;)  Exporting &#x60;activity-log&#x60; also requires the *View activity log for all users in account group* permission (&#x60;AUDIT_USER_EVENTS_READ_ALL_USERS_IN_ACCOUNT&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        OpenTelemetryOperation openTelemetryOperation = new OpenTelemetryOperation(); // OpenTelemetryOperation |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.CreateOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.CreateOpenTelemetryOperationRequest.builder()
                .openTelemetryOperation(openTelemetryOperation)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryOperation> response = apiInstance.createOpenTelemetryOperationWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#createOpenTelemetryOperation");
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
| request | [**CreateOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#CreateOpenTelemetryOperationRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryOperation**](OpenTelemetryOperation.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | An operation with the same name already exists in the account group. |  -  |
| **412** | The maximum number of operations has been reached. |  -  |
| **500** | Internal server error |  -  |


<a id="CreateOpenTelemetryOperationRequest"></a>
## CreateOpenTelemetryOperationRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **openTelemetryOperation** | [**OpenTelemetryOperation**](OpenTelemetryOperation.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## deleteOpenTelemetryOperation

> void deleteOpenTelemetryOperation(DeleteOpenTelemetryOperationRequest)

Delete OpenTelemetry Operation

Deletes the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated connector is retained.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.DeleteOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.DeleteOpenTelemetryOperationRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            apiInstance.deleteOpenTelemetryOperation(request);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#deleteOpenTelemetryOperation");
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
| request | [**DeleteOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#DeleteOpenTelemetryOperationRequest)|-|-|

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

## deleteOpenTelemetryOperationWithHttpInfo

> ApiResponse<Void> deleteOpenTelemetryOperation deleteOpenTelemetryOperationWithHttpInfo(DeleteOpenTelemetryOperationRequest)

Delete OpenTelemetry Operation

Deletes the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  The associated connector is retained.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.DeleteOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.DeleteOpenTelemetryOperationRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<Void> response = apiInstance.deleteOpenTelemetryOperationWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#deleteOpenTelemetryOperation");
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
| request | [**DeleteOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#DeleteOpenTelemetryOperationRequest)|-|-|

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


<a id="DeleteOpenTelemetryOperationRequest"></a>
## DeleteOpenTelemetryOperationRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The operation ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getOpenTelemetryOperation

> OpenTelemetryOperation getOpenTelemetryOperation(GetOpenTelemetryOperationRequest)

Retrieve OpenTelemetry Operation

Returns the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.GetOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.GetOpenTelemetryOperationRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            OpenTelemetryOperation result = apiInstance.getOpenTelemetryOperation(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#getOpenTelemetryOperation");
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
| request | [**GetOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#GetOpenTelemetryOperationRequest)|-|-|

### Return type

[**OpenTelemetryOperation**](OpenTelemetryOperation.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The requested OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> getOpenTelemetryOperation getOpenTelemetryOperationWithHttpInfo(GetOpenTelemetryOperationRequest)

Retrieve OpenTelemetry Operation

Returns the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.GetOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.GetOpenTelemetryOperationRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryOperation> response = apiInstance.getOpenTelemetryOperationWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#getOpenTelemetryOperation");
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
| request | [**GetOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#GetOpenTelemetryOperationRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryOperation**](OpenTelemetryOperation.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The requested OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetOpenTelemetryOperationRequest"></a>
## GetOpenTelemetryOperationRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The operation ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getOpenTelemetryOperations

> OpenTelemetryOperations getOpenTelemetryOperations(GetOpenTelemetryOperationsRequest)

List OpenTelemetry Operations

Returns all OpenTelemetry operations in the account group, including disabled and unassigned operations.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.GetOpenTelemetryOperationsRequest request = OpenTelemetryOperationsApi.GetOpenTelemetryOperationsRequest.builder()
                .aid(aid)
                .build();
            OpenTelemetryOperations result = apiInstance.getOpenTelemetryOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#getOpenTelemetryOperations");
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
| request | [**GetOpenTelemetryOperationsRequest**](OpenTelemetryOperationsApi.md#GetOpenTelemetryOperationsRequest)|-|-|

### Return type

[**OpenTelemetryOperations**](OpenTelemetryOperations.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of OpenTelemetry operations. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryOperationsWithHttpInfo

> ApiResponse<OpenTelemetryOperations> getOpenTelemetryOperations getOpenTelemetryOperationsWithHttpInfo(GetOpenTelemetryOperationsRequest)

List OpenTelemetry Operations

Returns all OpenTelemetry operations in the account group, including disabled and unassigned operations.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *View connectors and operations* permission (&#x60;INTEGRATIONS_ALL_READ&#x60;).  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.GetOpenTelemetryOperationsRequest request = OpenTelemetryOperationsApi.GetOpenTelemetryOperationsRequest.builder()
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryOperations> response = apiInstance.getOpenTelemetryOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#getOpenTelemetryOperations");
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
| request | [**GetOpenTelemetryOperationsRequest**](OpenTelemetryOperationsApi.md#GetOpenTelemetryOperationsRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryOperations**](OpenTelemetryOperations.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of OpenTelemetry operations. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetOpenTelemetryOperationsRequest"></a>
## GetOpenTelemetryOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## updateOpenTelemetryOperation

> OpenTelemetryOperation updateOpenTelemetryOperation(UpdateOpenTelemetryOperationRequest)

Replace OpenTelemetry Operation

Replaces the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  Selecting network/app synthetics tests by test ID also requires the *View tests* permission (&#x60;SETTINGS_TESTS_READ&#x60;).  Selecting Endpoint Experience tests by test ID also requires the *View endpoint experience tests* permission (&#x60;SETTINGS_ENDPOINT_TESTS_READ&#x60;).  Selecting Endpoint Experience tests or their tags, selecting Endpoint Agent tags, or exporting &#x60;web-rtc&#x60; also requires all of the following permissions:  * *View endpoint experience data that identifies Endpoint Agents* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_AGENT_DATA&#x60;) * *View endpoint experience data that identifies users* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_USER_DATA&#x60;) * *View endpoint experience data that identifies location* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_LOCATION_DATA&#x60;) * *View endpoint experience data that identifies network* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_NETWORK_DATA&#x60;) * *View endpoint experience data that identifies visited pages* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_PAGE_DATA&#x60;)  Exporting &#x60;activity-log&#x60; also requires the *View activity log for all users in account group* permission (&#x60;AUDIT_USER_EVENTS_READ_ALL_USERS_IN_ACCOUNT&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  Omitted optional settings are reset.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        OpenTelemetryOperation openTelemetryOperation = new OpenTelemetryOperation(); // OpenTelemetryOperation |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.UpdateOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.UpdateOpenTelemetryOperationRequest.builder()
                .id(id)
                .openTelemetryOperation(openTelemetryOperation)
                .aid(aid)
                .build();
            OpenTelemetryOperation result = apiInstance.updateOpenTelemetryOperation(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#updateOpenTelemetryOperation");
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
| request | [**UpdateOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#UpdateOpenTelemetryOperationRequest)|-|-|

### Return type

[**OpenTelemetryOperation**](OpenTelemetryOperation.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | An operation with the same name already exists in the account group. |  -  |
| **412** | The operation changed while the update was being processed. |  -  |
| **500** | Internal server error |  -  |

## updateOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> updateOpenTelemetryOperation updateOpenTelemetryOperationWithHttpInfo(UpdateOpenTelemetryOperationRequest)

Replace OpenTelemetry Operation

Replaces the OpenTelemetry operation specified by ID.  **Required permissions**  For access requirements that apply to all API operations, see [API access and permissions](https://developer.cisco.com/docs/thousandeyes/v7/authentication/#api-access-and-permissions).  This operation requires the *Edit connectors and operations* permission (&#x60;INTEGRATIONS_ALL_UPDATE&#x60;).  Selecting network/app synthetics tests by test ID also requires the *View tests* permission (&#x60;SETTINGS_TESTS_READ&#x60;).  Selecting Endpoint Experience tests by test ID also requires the *View endpoint experience tests* permission (&#x60;SETTINGS_ENDPOINT_TESTS_READ&#x60;).  Selecting Endpoint Experience tests or their tags, selecting Endpoint Agent tags, or exporting &#x60;web-rtc&#x60; also requires all of the following permissions:  * *View endpoint experience data that identifies Endpoint Agents* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_AGENT_DATA&#x60;) * *View endpoint experience data that identifies users* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_USER_DATA&#x60;) * *View endpoint experience data that identifies location* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_LOCATION_DATA&#x60;) * *View endpoint experience data that identifies network* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_NETWORK_DATA&#x60;) * *View endpoint experience data that identifies visited pages* (&#x60;VIEWS_ENDPOINT_AGENTS_PII_PAGE_DATA&#x60;)  Exporting &#x60;activity-log&#x60; also requires the *View activity log for all users in account group* permission (&#x60;AUDIT_USER_EVENTS_READ_ALL_USERS_IN_ACCOUNT&#x60;).  This operation is unavailable when the &#x60;READ_ONLY&#x60; restriction applies.  If a permission required for the request is missing, the API returns &#x60;403 Forbidden&#x60;.  Omitted optional settings are reset.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.OpenTelemetryOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");

        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        OpenTelemetryOperationsApi apiInstance = new OpenTelemetryOperationsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The operation ID.
        OpenTelemetryOperation openTelemetryOperation = new OpenTelemetryOperation(); // OpenTelemetryOperation |
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            OpenTelemetryOperationsApi.UpdateOpenTelemetryOperationRequest request = OpenTelemetryOperationsApi.UpdateOpenTelemetryOperationRequest.builder()
                .id(id)
                .openTelemetryOperation(openTelemetryOperation)
                .aid(aid)
                .build();
            ApiResponse<OpenTelemetryOperation> response = apiInstance.updateOpenTelemetryOperationWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling OpenTelemetryOperationsApi#updateOpenTelemetryOperation");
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
| request | [**UpdateOpenTelemetryOperationRequest**](OpenTelemetryOperationsApi.md#UpdateOpenTelemetryOperationRequest)|-|-|

### Return type

ApiResponse<[**OpenTelemetryOperation**](OpenTelemetryOperation.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated OpenTelemetry operation. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **409** | An operation with the same name already exists in the account group. |  -  |
| **412** | The operation changed while the update was being processed. |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateOpenTelemetryOperationRequest"></a>
## UpdateOpenTelemetryOperationRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The operation ID. | |
| **openTelemetryOperation** | [**OpenTelemetryOperation**](OpenTelemetryOperation.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |
