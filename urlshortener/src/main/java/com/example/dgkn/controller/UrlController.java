package com.example.dgkn.controller;

import com.example.dgkn.model.Url;
import com.example.dgkn.service.UrlService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = "/rest/api/url")
public class UrlController {

    @Value("${appUrl}")
    private String baseUrl;

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping(path = "/save")
    public ResponseEntity<String> saveUrl(@RequestBody Url url) {
        String shortCode = urlService.shortenUrl(url.getOriginalUrl());
        String finalUrl = baseUrl + shortCode;
        return ResponseEntity.ok(finalUrl);
    }


}
