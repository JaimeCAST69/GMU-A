package utez.edu.mx.gmuback.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration

public class MainSecurity {
    @Bean
    public SecurityFilterChain doFilter(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors( c -> c.configurationSource(corsRegistry()))
                .authorizeHttpRequests( auth -> auth
                .requestMatchers("/**").permitAll()
                .anyRequest().authenticated()
            );

        return http.build();
    }

    private CorsConfigurationSource corsRegistry() { // no usages
        CorsConfiguration src = new CorsConfiguration();

        src.setAllowedOrigins(List.of("*:*")); // Deja de funcionar * cuando AllowCredentials está en true
        src.setAllowedHeaders(List.of("Accept", "Content-Type", "Authorization"));
        src.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        src.setAllowCredentials(false); // Cookies

        UrlBasedCorsConfigurationSource conf = new UrlBasedCorsConfigurationSource();
        conf.registerCorsConfiguration("/**", src);

        return conf;
    }
}
