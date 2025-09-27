package com.java.test.chakray.service.cipher;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "encryption")
@Data
public class EncryptionProperties {
    private String secretKey;
    private String salt;
    private String algorithm;
}