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

Creates an independent Operation with a server-generated ID. Requires explicit nonempty input.sources; empty selectors are accepted. Unknown/read-only input properties are ignored recursively. Supports metric v1/v2 and log/trace v2. If a create response is lost or times out, reconcile using list/GET and compare candidate configuration before retrying. Existing name uniqueness and SDK mutation retries can produce an already-exists error after an earlier successful create. A matching name alone does not prove request identity; no idempotency/replay-key guarantee is provided. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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
| **201** | Create OpenTelemetry Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## createOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> createOpenTelemetryOperation createOpenTelemetryOperationWithHttpInfo(CreateOpenTelemetryOperationRequest)

Create OpenTelemetry Operation

Creates an independent Operation with a server-generated ID. Requires explicit nonempty input.sources; empty selectors are accepted. Unknown/read-only input properties are ignored recursively. Supports metric v1/v2 and log/trace v2. If a create response is lost or times out, reconcile using list/GET and compare candidate configuration before retrying. Existing name uniqueness and SDK mutation retries can produce an already-exists error after an earlier successful create. A matching name alone does not prove request identity; no idempotency/replay-key guarantee is provided. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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
| **201** | Create OpenTelemetry Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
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

Deletes the Operation and its association, leaving its Connector intact. Returns 204 on success and 404 when missing. Customer attempts on partner-managed Operations return 403. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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

Deletes the Operation and its association, leaving its Connector intact. Returns 204 on success and 404 when missing. Customer attempts on partner-managed Operations return 403. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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

Returns the full Operation configuration and read-only state. Requires IntegrationsRead; account-group and source access checks also apply.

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
| **200** | Retrieve OpenTelemetry Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> getOpenTelemetryOperation getOpenTelemetryOperationWithHttpInfo(GetOpenTelemetryOperationRequest)

Retrieve OpenTelemetry Operation

Returns the full Operation configuration and read-only state. Requires IntegrationsRead; account-group and source access checks also apply.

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
| **200** | Retrieve OpenTelemetry Operation successfully. |  -  |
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

Returns complete accessible Operations in the selected account group, including disabled and unassociated resources. The list is unpaginated. Requires IntegrationsRead; account-group and source access checks also apply.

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
| **200** | List OpenTelemetry Operations successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getOpenTelemetryOperationsWithHttpInfo

> ApiResponse<OpenTelemetryOperations> getOpenTelemetryOperations getOpenTelemetryOperationsWithHttpInfo(GetOpenTelemetryOperationsRequest)

List OpenTelemetry Operations

Returns complete accessible Operations in the selected account group, including disabled and unassociated resources. The list is unpaginated. Requires IntegrationsRead; account-group and source access checks also apply.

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
| **200** | List OpenTelemetry Operations successfully. |  -  |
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

Replaces all writable configuration on an existing Operation using the same required fields and optional defaults as create. Omitted/null optional groups, siblings and lists reset to empty selections or no filtering; [] clears supported lists. signal/dataModelVersion are required and must match stored values, otherwise 400. Nonempty selectors for no selected source return 400. Unknown/read-only properties are ignored recursively. A missing Operation returns 404; PUT does not create one. Connector association is unchanged. lastModifiedDate is informational; there are no client ETag/If-Match preconditions. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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
| **200** | Replace OpenTelemetry Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## updateOpenTelemetryOperationWithHttpInfo

> ApiResponse<OpenTelemetryOperation> updateOpenTelemetryOperation updateOpenTelemetryOperationWithHttpInfo(UpdateOpenTelemetryOperationRequest)

Replace OpenTelemetry Operation

Replaces all writable configuration on an existing Operation using the same required fields and optional defaults as create. Omitted/null optional groups, siblings and lists reset to empty selections or no filtering; [] clears supported lists. signal/dataModelVersion are required and must match stored values, otherwise 400. Nonempty selectors for no selected source return 400. Unknown/read-only properties are ignored recursively. A missing Operation returns 404; PUT does not create one. Connector association is unchanged. lastModifiedDate is informational; there are no client ETag/If-Match preconditions. Requires IntegrationsUpdate; account-group/source validation and partner ownership restrictions apply.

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
| **200** | Replace OpenTelemetry Operation successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateOpenTelemetryOperationRequest"></a>
## UpdateOpenTelemetryOperationRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The operation ID. | |
| **openTelemetryOperation** | [**OpenTelemetryOperation**](OpenTelemetryOperation.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |
