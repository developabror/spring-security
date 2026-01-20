package uz.app.springsecurity.configs;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import uz.app.springsecurity.entity.enums.AuthoritiesEnum;
import uz.app.springsecurity.jwtConfig.JwtFilter;

@Configuration
@RequiredArgsConstructor
public class CustomConfiguration {

    final JwtFilter filter;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/auth/**")
                                .permitAll()
//                                .requestMatchers("/admin/**")
//                                .hasAuthority(AuthoritiesEnum.READ_ADMIN_DATA.name())
//                                .requestMatchers("/moderator/**")
//                                .hasAuthority(AuthoritiesEnum.READ_MODERATOR_DATA.name())
//                                .hasAnyRole("MODERATOR","ADMIN")
                                .anyRequest()
                                .authenticated()
                )
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
