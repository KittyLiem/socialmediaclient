# SocialmediasApi

All URIs are relative to *http://localhost:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createSocialMedia**](SocialmediasApi.md#createSocialMedia) | **POST** /socialmedias | Create a social media link |
| [**deleteSocialMedia**](SocialmediasApi.md#deleteSocialMedia) | **DELETE** /socialmedias/{id} | Delete a social media by id |
| [**getAllSocialMedias**](SocialmediasApi.md#getAllSocialMedias) | **GET** /socialmedias | Get all socialmedias |
| [**getSocialMedia**](SocialmediasApi.md#getSocialMedia) | **GET** /socialmedias/{id} | Get social media by id |
| [**updateSocialMedia**](SocialmediasApi.md#updateSocialMedia) | **PUT** /socialmedias/{id} | Update a socialmedia information |



## createSocialMedia

> SocialMedia createSocialMedia(socialMediaRequest)

Create a social media link

Create a social media link

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.SocialmediasApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        SocialmediasApi apiInstance = new SocialmediasApi(defaultClient);
        SocialMediaRequest socialMediaRequest = new SocialMediaRequest(); // SocialMediaRequest | create a socialmedia link
        try {
            SocialMedia result = apiInstance.createSocialMedia(socialMediaRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SocialmediasApi#createSocialMedia");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **socialMediaRequest** | [**SocialMediaRequest**](SocialMediaRequest.md)| create a socialmedia link | |

### Return type

[**SocialMedia**](SocialMedia.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Success |  -  |
| **400** | invalid input |  -  |


## deleteSocialMedia

> deleteSocialMedia(id)

Delete a social media by id

Delete a social media   by id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.SocialmediasApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        SocialmediasApi apiInstance = new SocialmediasApi(defaultClient);
        Long id = 56L; // Long | 
        try {
            apiInstance.deleteSocialMedia(id);
        } catch (ApiException e) {
            System.err.println("Exception when calling SocialmediasApi#deleteSocialMedia");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Long**|  | |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Delete successfully |  -  |


## getAllSocialMedias

> List&lt;SocialMedia&gt; getAllSocialMedias()

Get all socialmedias

Get all socialmedias

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.SocialmediasApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        SocialmediasApi apiInstance = new SocialmediasApi(defaultClient);
        try {
            List<SocialMedia> result = apiInstance.getAllSocialMedias();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SocialmediasApi#getAllSocialMedias");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**List&lt;SocialMedia&gt;**](SocialMedia.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | SocialMediaEntity not found |  -  |


## getSocialMedia

> List&lt;SocialMedia&gt; getSocialMedia(id)

Get social media by id

Get social media by id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.SocialmediasApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        SocialmediasApi apiInstance = new SocialmediasApi(defaultClient);
        Long id = 56L; // Long | 
        try {
            List<SocialMedia> result = apiInstance.getSocialMedia(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SocialmediasApi#getSocialMedia");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Long**|  | |

### Return type

[**List&lt;SocialMedia&gt;**](SocialMedia.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | SocialMediaEntity not found |  -  |


## updateSocialMedia

> SocialMedia updateSocialMedia(id)

Update a socialmedia information

Update socialmedia information using id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.SocialmediasApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        SocialmediasApi apiInstance = new SocialmediasApi(defaultClient);
        Long id = 56L; // Long | 
        try {
            SocialMedia result = apiInstance.updateSocialMedia(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SocialmediasApi#updateSocialMedia");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **Long**|  | |

### Return type

[**SocialMedia**](SocialMedia.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **404** | Social Media not found |  -  |

