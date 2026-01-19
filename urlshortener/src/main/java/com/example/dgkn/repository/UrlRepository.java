package com.example.dgkn.repository;

import com.example.dgkn.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {

    boolean existsByShortCode(String shortCode);

    public Optional<Url> findByShortCode(String shortCode);



}
