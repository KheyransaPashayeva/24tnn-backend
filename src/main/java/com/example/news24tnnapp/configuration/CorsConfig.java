package com.example.news24tnnapp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 1. İcazə verilən Origin-lər (Frontend ünvanı)
        // "*" qoysan hər yerdən icazə verir. Real layihədə "http://localhost:3000" kimi yazmaq məsləhətdir.
        configuration.setAllowedOriginPatterns(List.of("*"));

        // 2. İcazə verilən Metodlar
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD"));

        // 3. İcazə verilən Başlıqlar (Headers)
        configuration.setAllowedHeaders(List.of("*"));

        // 4. Credentials (Cookie və s.) icazəsi
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}