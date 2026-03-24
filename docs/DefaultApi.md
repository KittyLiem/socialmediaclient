# DefaultApi

All URIs are relative to *http://localhost:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createSocialMedia**](DefaultApi.md#createSocialMedia) | **POST** /socialmedias | Create a social media link |
| [**deleteSocialMedia**](DefaultApi.md#deleteSocialMedia) | **DELETE** /socialmedias/{id} | Delete a social media by id |
| [**getAllSocialMedias**](DefaultApi.md#getAllSocialMedias) | **GET** /socialmedias | Get all social medias |
| [**getSocialMediaById**](DefaultApi.md#getSocialMediaById) | **GET** /socialmedias/{id} | Get social media by id |
| [**updateSocialMedia**](DefaultApi.md#updateSocialMedia) | **PUT** /socialmedias/{id} | Update a social media information |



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
import org.alvant.socialmedia.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        SocialMediaRequest socialMediaRequest = new SocialMediaRequest(); // SocialMediaRequest | create a social media name with link
        try {
            SocialMedia result = apiInstance.createSocialMedia(socialMediaRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#createSocialMedia");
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
| **socialMediaRequest** | [**SocialMediaRequest**](SocialMediaRequest.md)| create a social media name with link | |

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

Delete a social media by id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        Long id = 56L; // Long | 
        try {
            apiInstance.deleteSocialMedia(id);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#deleteSocialMedia");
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

Get all social medias

Get all social medias

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        try {
            List<SocialMedia> result = apiInstance.getAllSocialMedias();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#getAllSocialMedias");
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


## getSocialMediaById

> SocialMedia getSocialMediaById(id)

Get social media by id

Get social media by id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        Long id = 56L; // Long | 
        try {
            SocialMedia result = apiInstance.getSocialMediaById(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#getSocialMediaById");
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
| **404** | SocialMedia not found |  -  |


## updateSocialMedia

> SocialMedia updateSocialMedia(id, socialMediaRequest)

Update a social media information

Update social media information using id

### Example

```java
// Import classes:
import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.ApiException;
import org.alvant.socialmedia.client.invoker.Configuration;
import org.alvant.socialmedia.client.invoker.models.*;
import org.alvant.socialmedia.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8080");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        Long id = 56L; // Long | 
        SocialMediaRequest socialMediaRequest = new SocialMediaRequest(); // SocialMediaRequest | update social media information
        try {
            SocialMedia result = apiInstance.updateSocialMedia(id, socialMediaRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#updateSocialMedia");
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
| **socialMediaRequest** | [**SocialMediaRequest**](SocialMediaRequest.md)| update social media information | |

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
| **200** | Success |  -  |
| **404** | SocialMedia not found |  -  |

