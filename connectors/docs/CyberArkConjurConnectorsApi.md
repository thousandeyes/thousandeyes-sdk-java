# CyberArkConjurConnectorsApi

All URIs are relative to *https://api.thousandeyes.com/v7*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createConjurConnector**](CyberArkConjurConnectorsApi.md#createConjurConnector) | **POST** /connectors/conjur | Create Conjur connector |
| [**createConjurConnectorWithHttpInfo**](CyberArkConjurConnectorsApi.md#createConjurConnectorWithHttpInfo) | **POST** /connectors/conjur | Create Conjur connector |
| [**deleteConjurConnector**](CyberArkConjurConnectorsApi.md#deleteConjurConnector) | **DELETE** /connectors/conjur/{id} | Delete a Conjur connector |
| [**deleteConjurConnectorWithHttpInfo**](CyberArkConjurConnectorsApi.md#deleteConjurConnectorWithHttpInfo) | **DELETE** /connectors/conjur/{id} | Delete a Conjur connector |
| [**getConjurConnector**](CyberArkConjurConnectorsApi.md#getConjurConnector) | **GET** /connectors/conjur/{id} | Retrieve a Conjur connector |
| [**getConjurConnectorWithHttpInfo**](CyberArkConjurConnectorsApi.md#getConjurConnectorWithHttpInfo) | **GET** /connectors/conjur/{id} | Retrieve a Conjur connector |
| [**getConjurConnectorOperations**](CyberArkConjurConnectorsApi.md#getConjurConnectorOperations) | **GET** /connectors/conjur/{id}/operations | List assigned operations |
| [**getConjurConnectorOperationsWithHttpInfo**](CyberArkConjurConnectorsApi.md#getConjurConnectorOperationsWithHttpInfo) | **GET** /connectors/conjur/{id}/operations | List assigned operations |
| [**getConjurConnectors**](CyberArkConjurConnectorsApi.md#getConjurConnectors) | **GET** /connectors/conjur | List Conjur connectors |
| [**getConjurConnectorsWithHttpInfo**](CyberArkConjurConnectorsApi.md#getConjurConnectorsWithHttpInfo) | **GET** /connectors/conjur | List Conjur connectors |
| [**setConjurConnectorOperations**](CyberArkConjurConnectorsApi.md#setConjurConnectorOperations) | **PUT** /connectors/conjur/{id}/operations | Assign operations to a Conjur connector |
| [**setConjurConnectorOperationsWithHttpInfo**](CyberArkConjurConnectorsApi.md#setConjurConnectorOperationsWithHttpInfo) | **PUT** /connectors/conjur/{id}/operations | Assign operations to a Conjur connector |
| [**updateConjurConnector**](CyberArkConjurConnectorsApi.md#updateConjurConnector) | **PUT** /connectors/conjur/{id} | Update a Conjur connector |
| [**updateConjurConnectorWithHttpInfo**](CyberArkConjurConnectorsApi.md#updateConjurConnectorWithHttpInfo) | **PUT** /connectors/conjur/{id} | Update a Conjur connector |



## createConjurConnector

> ConjurConnector createConjurConnector(CreateConjurConnectorRequest)

Create Conjur connector

Creates a new CyberArk Conjur connector.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        ConjurConnector conjurConnector = new ConjurConnector(); // ConjurConnector | 
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.CreateConjurConnectorRequest request = CyberArkConjurConnectorsApi.CreateConjurConnectorRequest.builder()
                .conjurConnector(conjurConnector)
                .aid(aid)
                .build();
            ConjurConnector result = apiInstance.createConjurConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#createConjurConnector");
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
| request | [**CreateConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#CreateConjurConnectorRequest)|-|-|

### Return type

[**ConjurConnector**](ConjurConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created Conjur connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## createConjurConnectorWithHttpInfo

> ApiResponse<ConjurConnector> createConjurConnector createConjurConnectorWithHttpInfo(CreateConjurConnectorRequest)

Create Conjur connector

Creates a new CyberArk Conjur connector.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        ConjurConnector conjurConnector = new ConjurConnector(); // ConjurConnector | 
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.CreateConjurConnectorRequest request = CyberArkConjurConnectorsApi.CreateConjurConnectorRequest.builder()
                .conjurConnector(conjurConnector)
                .aid(aid)
                .build();
            ApiResponse<ConjurConnector> response = apiInstance.createConjurConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#createConjurConnector");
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
| request | [**CreateConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#CreateConjurConnectorRequest)|-|-|

### Return type

ApiResponse<[**ConjurConnector**](ConjurConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The created Conjur connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="CreateConjurConnectorRequest"></a>
## CreateConjurConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **conjurConnector** | [**ConjurConnector**](ConjurConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## deleteConjurConnector

> void deleteConjurConnector(DeleteConjurConnectorRequest)

Delete a Conjur connector

Deleted the CyberArk Conjur connector specified by ID. Note: This operation may disable affected objects (such as tests).

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        Boolean confirmDisabledObjects = false; // Boolean | Confirmation to disable affected objects (for example, tests) for Conjur connectors.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.DeleteConjurConnectorRequest request = CyberArkConjurConnectorsApi.DeleteConjurConnectorRequest.builder()
                .id(id)
                .confirmDisabledObjects(confirmDisabledObjects)
                .aid(aid)
                .build();
            apiInstance.deleteConjurConnector(request);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#deleteConjurConnector");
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
| request | [**DeleteConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#DeleteConjurConnectorRequest)|-|-|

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

## deleteConjurConnectorWithHttpInfo

> ApiResponse<Void> deleteConjurConnector deleteConjurConnectorWithHttpInfo(DeleteConjurConnectorRequest)

Delete a Conjur connector

Deleted the CyberArk Conjur connector specified by ID. Note: This operation may disable affected objects (such as tests).

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        Boolean confirmDisabledObjects = false; // Boolean | Confirmation to disable affected objects (for example, tests) for Conjur connectors.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.DeleteConjurConnectorRequest request = CyberArkConjurConnectorsApi.DeleteConjurConnectorRequest.builder()
                .id(id)
                .confirmDisabledObjects(confirmDisabledObjects)
                .aid(aid)
                .build();
            ApiResponse<Void> response = apiInstance.deleteConjurConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#deleteConjurConnector");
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
| request | [**DeleteConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#DeleteConjurConnectorRequest)|-|-|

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


<a id="DeleteConjurConnectorRequest"></a>
## DeleteConjurConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **confirmDisabledObjects** | **Boolean** | Confirmation to disable affected objects (for example, tests) for Conjur connectors. | [default to false] |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getConjurConnector

> ConjurConnector getConjurConnector(GetConjurConnectorRequest)

Retrieve a Conjur connector

Retrieves details of a CyberArk Conjur connector by its ID.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ConjurConnector result = apiInstance.getConjurConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnector");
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
| request | [**GetConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorRequest)|-|-|

### Return type

[**ConjurConnector**](ConjurConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | CyberArk Conjur Connector details. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getConjurConnectorWithHttpInfo

> ApiResponse<ConjurConnector> getConjurConnector getConjurConnectorWithHttpInfo(GetConjurConnectorRequest)

Retrieve a Conjur connector

Retrieves details of a CyberArk Conjur connector by its ID.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<ConjurConnector> response = apiInstance.getConjurConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnector");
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
| request | [**GetConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorRequest)|-|-|

### Return type

ApiResponse<[**ConjurConnector**](ConjurConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | CyberArk Conjur Connector details. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetConjurConnectorRequest"></a>
## GetConjurConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getConjurConnectorOperations

> OperationAssignments getConjurConnectorOperations(GetConjurConnectorOperationsRequest)

List assigned operations

Returns the operations assigned to the connector. Use &#x60;operations&#x60; for typed operation references. The deprecated &#x60;items&#x60; field contains IDs for compatibility with existing clients.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorOperationsRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            OperationAssignments result = apiInstance.getConjurConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnectorOperations");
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
| request | [**GetConjurConnectorOperationsRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorOperationsRequest)|-|-|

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
| **200** | The operation assignments for the connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getConjurConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> getConjurConnectorOperations getConjurConnectorOperationsWithHttpInfo(GetConjurConnectorOperationsRequest)

List assigned operations

Returns the operations assigned to the connector. Use &#x60;operations&#x60; for typed operation references. The deprecated &#x60;items&#x60; field contains IDs for compatibility with existing clients.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorOperationsRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorOperationsRequest.builder()
                .id(id)
                .aid(aid)
                .build();
            ApiResponse<OperationAssignments> response = apiInstance.getConjurConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnectorOperations");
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
| request | [**GetConjurConnectorOperationsRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorOperationsRequest)|-|-|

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
| **200** | The operation assignments for the connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetConjurConnectorOperationsRequest"></a>
## GetConjurConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## getConjurConnectors

> ConjurConnectors getConjurConnectors(GetConjurConnectorsRequest)

List Conjur connectors

Returns a list of CyberArk Conjur connectors in the specified account group. If no account group is specified, the user’s default account group is used.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorsRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorsRequest.builder()
                .aid(aid)
                .build();
            ConjurConnectors result = apiInstance.getConjurConnectors(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnectors");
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
| request | [**GetConjurConnectorsRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorsRequest)|-|-|

### Return type

[**ConjurConnectors**](ConjurConnectors.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of Conjur connectors. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## getConjurConnectorsWithHttpInfo

> ApiResponse<ConjurConnectors> getConjurConnectors getConjurConnectorsWithHttpInfo(GetConjurConnectorsRequest)

List Conjur connectors

Returns a list of CyberArk Conjur connectors in the specified account group. If no account group is specified, the user’s default account group is used.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.GetConjurConnectorsRequest request = CyberArkConjurConnectorsApi.GetConjurConnectorsRequest.builder()
                .aid(aid)
                .build();
            ApiResponse<ConjurConnectors> response = apiInstance.getConjurConnectorsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#getConjurConnectors");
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
| request | [**GetConjurConnectorsRequest**](CyberArkConjurConnectorsApi.md#GetConjurConnectorsRequest)|-|-|

### Return type

ApiResponse<[**ConjurConnectors**](ConjurConnectors.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of Conjur connectors. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="GetConjurConnectorsRequest"></a>
## GetConjurConnectorsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## setConjurConnectorOperations

> OperationAssignments setConjurConnectorOperations(SetConjurConnectorOperationsRequest)

Assign operations to a Conjur connector

Assigns operations to a CyberArk Conjur connector. This replaces any existing assignments. Note: This operation may disable affected objects (such as tests) if operations are changed.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        Boolean confirmDisabledObjects = false; // Boolean | Confirmation to disable affected objects (for example, tests) for Conjur connectors.
        List<String> requestBody = ["ca39314d-eb4f-496f-9435-b5d20b1bfbff","a32cfbab-32f6-41d8-9027-7127cba965dd"]; // List<String> | List of operation IDs to assign to the connector.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.SetConjurConnectorOperationsRequest request = CyberArkConjurConnectorsApi.SetConjurConnectorOperationsRequest.builder()
                .id(id)
                .confirmDisabledObjects(confirmDisabledObjects)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            OperationAssignments result = apiInstance.setConjurConnectorOperations(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#setConjurConnectorOperations");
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
| request | [**SetConjurConnectorOperationsRequest**](CyberArkConjurConnectorsApi.md#SetConjurConnectorOperationsRequest)|-|-|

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
| **200** | Operations assigned successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## setConjurConnectorOperationsWithHttpInfo

> ApiResponse<OperationAssignments> setConjurConnectorOperations setConjurConnectorOperationsWithHttpInfo(SetConjurConnectorOperationsRequest)

Assign operations to a Conjur connector

Assigns operations to a CyberArk Conjur connector. This replaces any existing assignments. Note: This operation may disable affected objects (such as tests) if operations are changed.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        Boolean confirmDisabledObjects = false; // Boolean | Confirmation to disable affected objects (for example, tests) for Conjur connectors.
        List<String> requestBody = ["ca39314d-eb4f-496f-9435-b5d20b1bfbff","a32cfbab-32f6-41d8-9027-7127cba965dd"]; // List<String> | List of operation IDs to assign to the connector.
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.SetConjurConnectorOperationsRequest request = CyberArkConjurConnectorsApi.SetConjurConnectorOperationsRequest.builder()
                .id(id)
                .confirmDisabledObjects(confirmDisabledObjects)
                .requestBody(requestBody)
                .aid(aid)
                .build();
            ApiResponse<OperationAssignments> response = apiInstance.setConjurConnectorOperationsWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#setConjurConnectorOperations");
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
| request | [**SetConjurConnectorOperationsRequest**](CyberArkConjurConnectorsApi.md#SetConjurConnectorOperationsRequest)|-|-|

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
| **200** | Operations assigned successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="SetConjurConnectorOperationsRequest"></a>
## SetConjurConnectorOperationsRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **confirmDisabledObjects** | **Boolean** | Confirmation to disable affected objects (for example, tests) for Conjur connectors. | [default to false] |
| **requestBody** | [**List&lt;String&gt;**](String.md) | List of operation IDs to assign to the connector. | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |



## updateConjurConnector

> ConjurConnector updateConjurConnector(UpdateConjurConnectorRequest)

Update a Conjur connector

Updates the CyberArk Conjur connector specified by ID.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        ConjurConnector conjurConnector = new ConjurConnector(); // ConjurConnector | 
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.UpdateConjurConnectorRequest request = CyberArkConjurConnectorsApi.UpdateConjurConnectorRequest.builder()
                .id(id)
                .conjurConnector(conjurConnector)
                .aid(aid)
                .build();
            ConjurConnector result = apiInstance.updateConjurConnector(request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#updateConjurConnector");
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
| request | [**UpdateConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#UpdateConjurConnectorRequest)|-|-|

### Return type

[**ConjurConnector**](ConjurConnector.md)


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |

## updateConjurConnectorWithHttpInfo

> ApiResponse<ConjurConnector> updateConjurConnector updateConjurConnectorWithHttpInfo(UpdateConjurConnectorRequest)

Update a Conjur connector

Updates the CyberArk Conjur connector specified by ID.

### Example

```java
// Import classes:
import com.thousandeyes.sdk.client.ApiClient;
import com.thousandeyes.sdk.common.ApiException;
import com.thousandeyes.sdk.common.ApiResponse;
import com.thousandeyes.sdk.Configuration;
import com.thousandeyes.sdk.authentication.*;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.connectors.CyberArkConjurConnectorsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.thousandeyes.com/v7");
        
        // Configure HTTP bearer authorization: BearerAuth
        HttpBearerAuth BearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("BearerAuth");
        BearerAuth.setBearerToken("BEARER TOKEN");

        CyberArkConjurConnectorsApi apiInstance = new CyberArkConjurConnectorsApi(defaultClient);
        String id = "cb1b8033-ea2d-4e9b-a920-fe87850693cf"; // String | The connector ID.
        ConjurConnector conjurConnector = new ConjurConnector(); // ConjurConnector | 
        String aid = "1234"; // String | A unique identifier associated with your account group. You can retrieve your `AccountGroupId` from the `/account-groups` endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response.
        try {
            CyberArkConjurConnectorsApi.UpdateConjurConnectorRequest request = CyberArkConjurConnectorsApi.UpdateConjurConnectorRequest.builder()
                .id(id)
                .conjurConnector(conjurConnector)
                .aid(aid)
                .build();
            ApiResponse<ConjurConnector> response = apiInstance.updateConjurConnectorWithHttpInfo(request);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CyberArkConjurConnectorsApi#updateConjurConnector");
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
| request | [**UpdateConjurConnectorRequest**](CyberArkConjurConnectorsApi.md#UpdateConjurConnectorRequest)|-|-|

### Return type

ApiResponse<[**ConjurConnector**](ConjurConnector.md)>


### Authorization

[BearerAuth](../README.md#BearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/hal+json, application/json, application/problem+json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The updated connector. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Insufficient permissions to query endpoint |  -  |
| **404** | Not found |  -  |
| **500** | Internal server error |  -  |


<a id="UpdateConjurConnectorRequest"></a>
## UpdateConjurConnectorRequest
### Properties

|     Name      |    Type       | Description   |     Notes    |
| ------------- | ------------- | ------------- | -------------|
| **id** | **String** | The connector ID. | |
| **conjurConnector** | [**ConjurConnector**](ConjurConnector.md) |  | |
| **aid** | **String** | A unique identifier associated with your account group. You can retrieve your &#x60;AccountGroupId&#x60; from the &#x60;/account-groups&#x60; endpoint. Note that you must be assigned to the target account group. Specifying this parameter without being assigned to the target account group will result in an error response. | [optional] |


