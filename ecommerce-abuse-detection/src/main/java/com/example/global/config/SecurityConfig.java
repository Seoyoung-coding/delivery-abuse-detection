package com.example.global.config;

import com.example.global.jwt.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import lombok.RequiredArgsConstructor;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;


    // ======================================================
    // 1. Security Filter Chain
    // ======================================================
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                // ======================================================
                // 1-1. CORS & CSRF
                // ======================================================
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())


                // ======================================================
                // 1-2. Session Management
                // ======================================================
                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )


                // ======================================================
                // 1-3. Disable Default Authentication Methods
                // ======================================================
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())


                // ======================================================
                // 1-4. Authorization
                // ======================================================
                .authorizeHttpRequests(auth -> auth

                        // Public : Registration & Login
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/customers/signup",
                                "/api/customers/login",
                                "/api/admin/login"
                        ).permitAll()


                        // Public : Product View
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/products/store/*",
                                "/api/products/*"
                        ).permitAll()


                        // Customer : Seller Application
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/seller/apply"
                        ).hasRole("CUSTOMER")


                        // Seller : Product Registration
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/products"
                        ).hasRole("SELLER")


                        // Seller : Seller Management
                        .requestMatchers("/api/seller/**")
                        .hasRole("SELLER")


                        // Customer : Customer Functions
                        .requestMatchers("/api/customers/**")
                        .hasAnyRole("CUSTOMER", "SELLER")


                        // Admin : Administration
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")



                        // ======================================================
                        // Review Authorization
                        // ======================================================

                        // Public : View Product Reviews
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/reviews/item/*"
                        ).permitAll()


                        // Customer & Seller : View My Reviews
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/reviews/my"
                        ).hasAnyRole("CUSTOMER", "SELLER")


                        // Customer & Seller : Update Review
                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/reviews/*"
                        ).hasAnyRole("CUSTOMER", "SELLER")


                        // Customer & Seller : Delete Review
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/reviews/*"
                        ).hasAnyRole("CUSTOMER", "SELLER")


                        // Review Registration : Until Order Implementation
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/reviews"
                        ).denyAll()


                        // ======================================================
                        // Order Authorization
                        // ======================================================

                        // 1. Customer : Purchase Product
                        .requestMatchers(HttpMethod.POST, "/api/orders")
                        .hasRole("CUSTOMER")

                        // 2. Customer : Request Refund
                        .requestMatchers(HttpMethod.PATCH, "/api/orders/*/refund")
                        .hasRole("CUSTOMER")

                        // 3. Admin : Complete Refund
                        .requestMatchers(HttpMethod.PATCH, "/api/orders/*/refund/complete")
                        .hasRole("ADMIN")
                        .requestMatchers("/api/admin/auth/**").permitAll()

                        // 4. Customer : View My Orders
                        .requestMatchers(HttpMethod.GET, "/api/orders/my")
                        .hasRole("CUSTOMER")

                        .anyRequest().denyAll() // Other Requests

                        .requestMatchers("/api/admin/stats/**")
                        .hasRole("STATS_ADMIN")

                )


                // ======================================================
                // 1-5. JWT Authentication Filter
                // ======================================================
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );


    //판매자 신청 제출은 ROLE_CUSTOMER만 가능!

        return http.build();
    }
}