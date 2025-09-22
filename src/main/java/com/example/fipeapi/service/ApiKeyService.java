package com.example.fipeapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;

@Service
public class ApiKeyService {

    private final RestTemplate restTemplate;

    public ApiKeyService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String fetchDataWithApiKey(String apiUrl, String apiKey) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + apiKey);
        
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(apiUrl, HttpMethod.GET, entity, String.class);
        
        return response.getBody();
    }
}