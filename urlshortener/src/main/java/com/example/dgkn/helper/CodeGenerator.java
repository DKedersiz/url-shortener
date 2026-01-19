package com.example.dgkn.helper;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class CodeGenerator {

    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final Random random = new Random();

    public String generate() {
        StringBuilder code = new StringBuilder();

        for(int i = 0; i < 6; i++) {
            int randomIndex = random.nextInt(ALPHABET.length());
            code.append(ALPHABET.charAt(randomIndex));
        }

        return code.toString();
    }

}
