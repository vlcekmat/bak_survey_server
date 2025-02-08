package cz.cvut.fit.tjv.vlcekm15.survey;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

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

        return security.build();
    }
}

