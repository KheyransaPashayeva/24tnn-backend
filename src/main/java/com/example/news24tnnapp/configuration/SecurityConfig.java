package com.example.news24tnnapp.configuration;

import com.example.news24tnnapp.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .authorizeHttpRequests(auth -> auth
                        // 1. SWAGGER - Tamamilə açıq olsun (Test üçün)
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()

                        // 2. AUTH - Login və Register hər kəsə açıqdır
                        .requestMatchers("/api/v1/auth/**").permitAll()

                        // 3. XƏBƏRLƏR (News)
                        .requestMatchers(HttpMethod.GET, "/api/v1/news/**").permitAll() // Oxumaq: Hər kəsə
                        .requestMatchers("/api/v1/news/**").hasAnyRole("ADMIN", "EDITOR") // Yaratmaq/Silmək: Admin və ya Editor

                        // 4. MƏHSULLAR (Products)
                        .requestMatchers(HttpMethod.GET, "/api/v1/products/**").permitAll() // Məhsullara baxmaq: Hər kəsə
                        .requestMatchers("/api/v1/products/**").hasRole("ADMIN") // Məhsul əlavə etmək: Yalnız Admin

                        // 5. KATEQORİYALAR (Categories)
                        .requestMatchers(HttpMethod.GET, "/api/v1/categories/**").permitAll() // Baxmaq: Hər kəsə
                        .requestMatchers("/api/v1/categories/**").hasRole("ADMIN") // Dəyişmək: Yalnız Admin

                        // 6. ŞƏKİLLƏR (Uploads) - Şəkilləri görmək üçün açıq olmalıdır
                        .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()

                        // 7. İSTİFADƏÇİLƏR (Users)
                        .requestMatchers("/api/v1/users/**").hasRole("ADMIN") // İstifadəçiləri idarə etmək: Yalnız Admin

                        // Qalan hər şey üçün giriş tələb olunur (Məs: Rəy yazmaq, Səbət)
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}