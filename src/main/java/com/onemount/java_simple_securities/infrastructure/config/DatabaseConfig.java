package com.onemount.java_simple_securities.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class DatabaseConfig {

    @Bean
    public AuditorAware<Long> auditorAware() {
        // TODO: Replace with real authenticated user ID retrieval
        return () -> {
            // Example: get user ID from SecurityContextHolder
            // Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            //     UserDetails user = (UserDetails) auth.getPrincipal();
            //     return Optional.of(Long.valueOf(user.getId()));
            // }
            // return Optional.empty();

            // Temporary static value for testing
            return Optional.of(0L);
        };
    }

}