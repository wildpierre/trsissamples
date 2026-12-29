package info.stepanoff.trsis.samples.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider dbAuthProvider = new DaoAuthenticationProvider(userDetailsService);
        dbAuthProvider.setPasswordEncoder(passwordEncoder);

        InMemoryUserDetailsManager inMemoryUsers = new InMemoryUserDetailsManager(
                User.withUsername("guest").password("{noop}hello").authorities("MIN").build(),
                User.withUsername("admin").password("{noop}hello").authorities("MIN", "ALL").build(),
                User.withUsername("anotheradmin").password("{noop}hello").authorities("MIN", "ALL").build()
        );
        DaoAuthenticationProvider inMemoryAuthProvider = new DaoAuthenticationProvider(inMemoryUsers);
        inMemoryAuthProvider.setPasswordEncoder(PasswordEncoderFactories.createDelegatingPasswordEncoder());

        return new ProviderManager(dbAuthProvider, inMemoryAuthProvider);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
        http
                .authenticationManager(authenticationManager)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/css/**", "/js/**", "/images/**", "/public/rest/**").permitAll()
                        .anyRequest().permitAll())
                .formLogin(form -> form
                        .loginPage("/login")
                        .failureUrl("/login?error")
                        .usernameParameter("login")
                        .passwordParameter("pass")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll())
                .exceptionHandling(ex -> ex.accessDeniedPage("/forbidden"));
        return http.build();
    }

}
