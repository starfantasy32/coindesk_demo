package com.example.demo.util;

import java.util.Map;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
/**
 * @author tewei chou
 * @version 1.0
 * @since 2025-08-16
 */
public class RestApiUtil {
	private static final RestTemplate restTemplate = new RestTemplate();

    /** GET 請求 */
    public static <T> T get(String url, Class<T> responseType, Map<String, String> headersMap) {
        HttpHeaders headers = new HttpHeaders();
        if (headersMap != null) {
            headersMap.forEach(headers::set);
        }
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.GET, entity, responseType);
        return response.getBody();
    }

    /** POST 請求 */
    public static <T> T post(String url, Object requestBody, Class<T> responseType, Map<String, String> headersMap) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (headersMap != null) {
            headersMap.forEach(headers::set);
        }
        HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.POST, entity, responseType);
        return response.getBody();
    }

    /** PUT 請求 */
    public static <T> T put(String url, Object requestBody, Class<T> responseType, Map<String, String> headersMap) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (headersMap != null) {
            headersMap.forEach(headers::set);
        }
        HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.PUT, entity, responseType);
        return response.getBody();
    }

    /** DELETE 請求 */
    public static <T> T delete(String url, Class<T> responseType, Map<String, String> headersMap) {
        HttpHeaders headers = new HttpHeaders();
        if (headersMap != null) {
            headersMap.forEach(headers::set);
        }
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.DELETE, entity, responseType);
        return response.getBody();
    }
    
  
}
