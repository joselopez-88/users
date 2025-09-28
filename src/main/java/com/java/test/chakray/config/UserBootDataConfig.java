package com.java.test.chakray.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.java.test.chakray.entity.Address;
import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.CountryCode;
import com.java.test.chakray.service.cipher.EncryptionService;
import com.java.test.chakray.util.DateTimeUtils;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class UserBootDataConfig {

    private final EncryptionService encryptionService;

    @Bean
    public List<User> users() {

        Address a1 = Address.builder()
            .id(1)
            .name("Oficina")
            .street("500 Market St, Floor 10")
            .countryCode(CountryCode.US)
            .build();
        Address a2 = Address.builder()
            .id(2)
            .name("Casa")
            .street("Av. Insurgentes Sur 200")
            .countryCode(CountryCode.MX)
            .build();
        Address a3 = Address.builder()
            .id(3)
            .name("Vacaciones")
            .street("Calle Playa 7, Condo 2")
            .countryCode(CountryCode.CR)
            .build();
        Address a4 = Address.builder()
            .id(4)
            .name("Oficina MX")
            .street("Paseo de la Reforma 250")
            .countryCode(CountryCode.MX)
            .build();
        Address a5 = Address.builder()
            .id(5)
            .name("Oficina UK")
            .street("10 Downing St, Suite 3")
            .countryCode(CountryCode.UA)
            .build();            

        String sdate1 = "27-09-2025 08:30";
        String sdate2 = "27-09-2025 14:45";
        String sdate3 = "27-09-2025 20:15";

        User user1 = User.builder()
            .id(UUID.randomUUID())
            .email("jose.gonzalez@example.com")
            .name("José Alberto González Jiménez")
            .phone("5512345678")
            .password(encryptionService.encrypt("S3gura!2025"))
            .taxId("GONJ850324H12")
            .addresses(new HashSet<>(Arrays.asList(a1, a2)))
            .createdAt(DateTimeUtils.parseToMadagascarZonedDateTime(sdate1))
            .build();
        User user2 = User.builder()
             .id(UUID.randomUUID())
            .email("maria.martinez@example.com")
            .name("María Teresa Martínez López")
            .phone("3398765432")
            .password(encryptionService.encrypt("M@rt!nez#99"))
            .taxId("MART990101A1B")
            .addresses(new HashSet<>(Arrays.asList(a3, a4)))
            .createdAt(DateTimeUtils.parseToMadagascarZonedDateTime(sdate2))
            .build();
        User user3 = User.builder()
            .id(UUID.randomUUID())
            .email("luis.lopez@example.org")
            .name("Luis Alberto López Ortega")
            .phone("8144443333")
            .password(encryptionService.encrypt("LLoP_0305$"))
            .taxId("LOPE030515Z9X")
            .addresses(new HashSet<>(Arrays.asList(a5)))
            .createdAt(DateTimeUtils.parseToMadagascarZonedDateTime(sdate3))
            .build();    

        return new ArrayList<>(Arrays.asList(user1, user2, user3));
    }
}
