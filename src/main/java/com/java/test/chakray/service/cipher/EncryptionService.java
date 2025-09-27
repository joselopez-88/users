package com.java.test.chakray.service.cipher;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Slf4j
@Service
public class EncryptionService {

    private final SecretKeySpec secretKey;
    private final String algorithm;

    private static final String SECRET_KEY_ALGORITHM = "AES";
    private static final int KEY_BIT_SIZE = 256;
    private static final int IV_NUM_BYTES = 16;
    private static final int ITERATIONS = 65536;

    public EncryptionService(EncryptionProperties properties) throws Exception {
        this.algorithm = properties.getAlgorithm();
        this.secretKey = generateSecretKey(properties.getSecretKey(), properties.getSalt());
    }

    private SecretKeySpec generateSecretKey(String secret, String salt) throws Exception {
        PBEKeySpec keySpec = new PBEKeySpec(
                secret.toCharArray(),
                salt.getBytes(StandardCharsets.UTF_8),
                ITERATIONS,
                KEY_BIT_SIZE
        );

        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        SecretKey derivedKey = keyFactory.generateSecret(keySpec);
        return new SecretKeySpec(derivedKey.getEncoded(), SECRET_KEY_ALGORITHM);
    }

    private IvParameterSpec generateIv() {
        byte[] initVector = new byte[IV_NUM_BYTES];
        new SecureRandom().nextBytes(initVector);
        return new IvParameterSpec(initVector);
    }

    public String encrypt(String data) {
        if (data == null || data.isEmpty()) return data;

        try {
            IvParameterSpec initVectorSpec = generateIv();
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, initVectorSpec);

            byte[] encrypted = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));

            byte[] iv_cipher_combined = new byte[IV_NUM_BYTES + encrypted.length];
            System.arraycopy(initVectorSpec.getIV(), 0, iv_cipher_combined, 0, IV_NUM_BYTES);
            System.arraycopy(encrypted, 0, iv_cipher_combined, IV_NUM_BYTES, encrypted.length);

            return Base64.getEncoder().encodeToString(iv_cipher_combined);
        } catch (Exception e) {
            log.error("Error encrypting data", e);
            throw new RuntimeException("Encryption failed", e);
        }
    }

    public String decrypt(String encryptedData) {
        if (encryptedData == null || encryptedData.isEmpty()) return encryptedData;

        try {
            byte[] iv_cipher_combined = Base64.getDecoder().decode(encryptedData);

            byte[] iv = new byte[IV_NUM_BYTES];
            byte[] encrypted = new byte[iv_cipher_combined.length - IV_NUM_BYTES];
            System.arraycopy(iv_cipher_combined, 0, iv, 0, IV_NUM_BYTES);
            System.arraycopy(iv_cipher_combined, IV_NUM_BYTES, encrypted, 0, encrypted.length);

            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new IvParameterSpec(iv));

            byte[] decrypted = cipher.doFinal(encrypted);
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }
}
