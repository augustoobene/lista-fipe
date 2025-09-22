package com.example.fipeapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.fipeapi.model.FipeModel;

@Service
public class FipeService {

    private final RestTemplate restTemplate;

    public FipeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public FipeModel getFipeValue(String marca, String modelo, String ano) {
        String url = String.format("https://api.fipe.org.br/api/v1/vehicles/%s/%s/%s", marca, modelo, ano);
        return restTemplate.getForObject(url, FipeModel.class);
    }
}