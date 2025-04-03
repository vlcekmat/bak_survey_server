package cz.cvut.fit.tjv.vlcekm15.survey;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain secConfig(HttpSecurity security) throws Exception {

        security.cors().and().csrf().disable();

        security.authorizeRequests()
                .antMatchers("/admin/**")
                .authenticated()
                .and()
                .oauth2ResourceServer().jwt();

        // TODO: Uncomment this code to secure the POST method for the /question endpoint
        security.authorizeRequests()
                .antMatchers(HttpMethod.POST, "/question/**")
                .permitAll()
                /*.authenticated()
                .and()
                .oauth2ResourceServer().jwt()*/;
                security.authorizeRequests().antMatchers(HttpMethod.PUT, "/question/**").permitAll();
        security.authorizeRequests().antMatchers(HttpMethod.DELETE, "/question/**").permitAll();

        return security.build();
    }

    // Generated with ai assistant
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173")); // Allow your frontend origin
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")); // Allow HTTP methods
        configuration.setAllowedHeaders(List.of("*")); // Allow all headers
        configuration.setExposedHeaders(List.of("Authorization", "Cache-Control", "Content-Type"));
        configuration.setAllowCredentials(true); // Allow cookies/auth credentials

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}

