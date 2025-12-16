package ceb;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception{
        security.authorizeHttpRequests(p -> p.requestMatchers("/", "/auth/login", "/auth/register", "/css/*", "/js/*")
        .permitAll().anyRequest().authenticated())
        .formLogin(p -> p.loginPage("/auth/login").defaultSuccessUrl("/auth?success", true).permitAll())
        .logout(p -> p.logoutUrl("/auth/logout").logoutSuccessUrl("/auth/login?logout").permitAll());

        return security.build();
 }      
 @Bean
 public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder(); 
 }
}
