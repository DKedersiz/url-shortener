package com.example.dgkn.service;

import com.example.dgkn.exception.InvalidShortCodeException;
import com.example.dgkn.exception.InvalidUrlException;
import com.example.dgkn.helper.CodeGenerator;
import com.example.dgkn.model.Url;
import com.example.dgkn.repository.UrlRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final SecureRandom random = new SecureRandom();
    private final CodeGenerator codeGenerator;

    public UrlService(UrlRepository urlRepository, CodeGenerator codeGenerator) {
        this.urlRepository = urlRepository;
        this.codeGenerator = codeGenerator;
    }

    @Transactional
    public String shortenUrl(String originalUrl) {

        if (originalUrl == null || originalUrl.isEmpty())
            throw new InvalidUrlException("URL boş olamaz!");

        String shortCode;
        do {
            shortCode = codeGenerator.generate();
        } while (urlRepository.existsByShortCode(shortCode));

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);
        url.setCreatedDate(LocalDateTime.now());

        urlRepository.save(url);

        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {
        String originalUrl = urlRepository.findByShortCode(shortCode)
                .map(Url::getOriginalUrl)
                .orElseThrow(() -> new InvalidShortCodeException("Kısa kod bulunamadı: " + shortCode));


        if(!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
            originalUrl = "http://" + originalUrl;
        }

        return originalUrl;
    }


}
