package cz.cvut.fit.tjv.vlcekm15.survey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Value("${frontend.origin}")
    private String frontendOrigin;

    @Bean
    public SecurityFilterChain secConfig(HttpSecurity security) throws Exception {
        security
                .cors()
                .and()
                .csrf().disable() // Disable CSRF protection for simplicity
                .authorizeRequests()
                .antMatchers(HttpMethod.GET, "/swagger-ui/**").permitAll() // Allow documentation
                .antMatchers(HttpMethod.GET, "/v3/**").permitAll() // Allow documentation
                .antMatchers(HttpMethod.GET, "/respondent/survey/**").permitAll() // Allow GET requests to /survey/** without authentication
                .antMatchers(HttpMethod.POST, "/respondent/gender").permitAll()
                .antMatchers(HttpMethod.GET, "/respondent/*/finishedSurvey").permitAll()
                .antMatchers(HttpMethod.GET, "/question/**").permitAll()
                .antMatchers(HttpMethod.GET, "/survey/**").permitAll() // Allow GET requests to /survey/** without authentication
                .antMatchers(HttpMethod.POST, "/answer/**").permitAll() // Allow POST requests to /answer/** without authentication
                .antMatchers(HttpMethod.POST, "/survey/*/access/validate").permitAll() // Allow POST requests to /survey/*/access/validate without authentication
                .antMatchers(HttpMethod.OPTIONS, "/**").permitAll() // Allow CORS preflight requests
                .anyRequest().authenticated(); // All other requests require authentication

        security.oauth2ResourceServer(OAuth2ResourceServerConfigurer::jwt);
        return security.build();
    }

    // Generated with ai assistant
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(frontendOrigin)); // Allow your frontend origin
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")); // Allow HTTP methods
        configuration.setAllowedHeaders(List.of("*")); // Allow all headers
        configuration.setExposedHeaders(List.of("Authorization", "Cache-Control", "Content-Type"));
        configuration.setAllowCredentials(true); // Allow cookies/auth credentials

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}

