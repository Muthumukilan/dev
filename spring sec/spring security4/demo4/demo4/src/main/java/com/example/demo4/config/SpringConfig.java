package com.example.demo4.config;

import com.example.demo4.filter.JwtGen;
import com.example.demo4.filter.JwtValid;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class SpringConfig {

    @Bean
    public DefaultSecurityFilterChain springSecurityConfig(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(request->request
                .requestMatchers("testing","testing1").hasAnyAuthority("user","admin")
                .requestMatchers("testing2","testing3").hasAuthority("admin"))
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterAfter(new JwtGen(),BasicAuthenticationFilter.class)
                .addFilterBefore(new JwtValid(), BasicAuthenticationFilter.class)
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

//    @Bean
//    public UserDetailsService users(){
//        UserDetails user1= User.withUsername("Muthu").password("{noop}Muthu").build();
//        return new InMemoryUserDetailsManager(user1);
//    }

}
