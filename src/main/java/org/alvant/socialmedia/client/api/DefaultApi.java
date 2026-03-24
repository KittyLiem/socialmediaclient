package org.alvant.socialmedia.client.api;

import org.alvant.socialmedia.client.invoker.ApiClient;
import org.alvant.socialmedia.client.invoker.BaseApi;

import org.alvant.socialmedia.client.model.SocialMedia;
import org.alvant.socialmedia.client.model.SocialMediaNotFoundError;
import org.alvant.socialmedia.client.model.SocialMediaRequest;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-03-24T18:25:13.524284+01:00[Europe/Amsterdam]", comments = "Generator version: 7.20.0")
public class DefaultApi extends BaseApi {

    public DefaultApi() {
        super(new ApiClient());
    }

    public DefaultApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Create a social media link
     * Create a social media link
     * <p><b>201</b> - Success
     * <p><b>400</b> - invalid input
     * @param socialMediaRequest create a social media name with link (required)
     * @return SocialMedia
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SocialMedia createSocialMedia(SocialMediaRequest socialMediaRequest) throws RestClientException {
        return createSocialMediaWithHttpInfo(socialMediaRequest).getBody();
    }

    /**
     * Create a social media link
     * Create a social media link
     * <p><b>201</b> - Success
     * <p><b>400</b> - invalid input
     * @param socialMediaRequest create a social media name with link (required)
     * @return ResponseEntity&lt;SocialMedia&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SocialMedia> createSocialMediaWithHttpInfo(SocialMediaRequest socialMediaRequest) throws RestClientException {
        Object localVarPostBody = socialMediaRequest;
        
        // verify the required parameter 'socialMediaRequest' is set
        if (socialMediaRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'socialMediaRequest' when calling createSocialMedia");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<SocialMedia> localReturnType = new ParameterizedTypeReference<SocialMedia>() {};
        return apiClient.invokeAPI("/socialmedias", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a social media by id
     * Delete a social media by id
     * <p><b>204</b> - Delete successfully
     * @param id  (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteSocialMedia(Long id) throws RestClientException {
        deleteSocialMediaWithHttpInfo(id);
    }

    /**
     * Delete a social media by id
     * Delete a social media by id
     * <p><b>204</b> - Delete successfully
     * @param id  (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteSocialMediaWithHttpInfo(Long id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling deleteSocialMedia");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/socialmedias/{id}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get all social medias
     * Get all social medias
     * <p><b>200</b> - Success
     * @return List&lt;SocialMedia&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public List<SocialMedia> getAllSocialMedias() throws RestClientException {
        return getAllSocialMediasWithHttpInfo().getBody();
    }

    /**
     * Get all social medias
     * Get all social medias
     * <p><b>200</b> - Success
     * @return ResponseEntity&lt;List&lt;SocialMedia&gt;&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<List<SocialMedia>> getAllSocialMediasWithHttpInfo() throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<List<SocialMedia>> localReturnType = new ParameterizedTypeReference<List<SocialMedia>>() {};
        return apiClient.invokeAPI("/socialmedias", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get social media by id
     * Get social media by id
     * <p><b>200</b> - Success
     * <p><b>404</b> - SocialMedia not found
     * @param id  (required)
     * @return SocialMedia
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SocialMedia getSocialMediaById(Long id) throws RestClientException {
        return getSocialMediaByIdWithHttpInfo(id).getBody();
    }

    /**
     * Get social media by id
     * Get social media by id
     * <p><b>200</b> - Success
     * <p><b>404</b> - SocialMedia not found
     * @param id  (required)
     * @return ResponseEntity&lt;SocialMedia&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SocialMedia> getSocialMediaByIdWithHttpInfo(Long id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getSocialMediaById");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<SocialMedia> localReturnType = new ParameterizedTypeReference<SocialMedia>() {};
        return apiClient.invokeAPI("/socialmedias/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update a social media information
     * Update social media information using id
     * <p><b>200</b> - Success
     * <p><b>404</b> - SocialMedia not found
     * @param id  (required)
     * @param socialMediaRequest update social media information (required)
     * @return SocialMedia
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SocialMedia updateSocialMedia(Long id, SocialMediaRequest socialMediaRequest) throws RestClientException {
        return updateSocialMediaWithHttpInfo(id, socialMediaRequest).getBody();
    }

    /**
     * Update a social media information
     * Update social media information using id
     * <p><b>200</b> - Success
     * <p><b>404</b> - SocialMedia not found
     * @param id  (required)
     * @param socialMediaRequest update social media information (required)
     * @return ResponseEntity&lt;SocialMedia&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SocialMedia> updateSocialMediaWithHttpInfo(Long id, SocialMediaRequest socialMediaRequest) throws RestClientException {
        Object localVarPostBody = socialMediaRequest;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling updateSocialMedia");
        }
        
        // verify the required parameter 'socialMediaRequest' is set
        if (socialMediaRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'socialMediaRequest' when calling updateSocialMedia");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<SocialMedia> localReturnType = new ParameterizedTypeReference<SocialMedia>() {};
        return apiClient.invokeAPI("/socialmedias/{id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }

    @Override
    public <T> ResponseEntity<T> invokeAPI(String url, HttpMethod method, Object request, ParameterizedTypeReference<T> returnType) throws RestClientException {
        String localVarPath = url.replace(apiClient.getBasePath(), "");
        Object localVarPostBody = request;

        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
