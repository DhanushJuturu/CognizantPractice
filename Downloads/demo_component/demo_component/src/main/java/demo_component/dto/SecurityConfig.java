//package demo_component.dto;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.context.annotation.Bean;
//
//import org.springframework.context.annotation.Configuration;
//
//import org.springframework.security.authentication.AuthenticationManager;
//
//import org.springframework.security.authentication.AuthenticationProvider;
//
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//import org.springframework.security.core.userdetails.User;
//
//import org.springframework.security.core.userdetails.UserDetailsService;
//
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
// 
//@Configuration
//@EnableMethodSecurity
//public class SecurityConfig {
// 
//    @Autowired
//    private JwtFilter jwtFilter;
// 
//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        return new InMemoryUserDetailsManager(
//
//                User.withUsername("admin").password("admin").roles("ADMIN").build(),
//
//                User.withUsername("user").password("user").roles("USER").build()
//
//        );
//
//    }
// 
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http.csrf().disable()
//
//            .authorizeHttpRequests(auth -> auth
//
//                .requestMatchers("/auth/login").permitAll()
//
//                .anyRequest().authenticated())
//
//            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
// 
//        return http.build();
//
//    }
// 
//    @Bean
//    public AuthenticationProvider authenticationProvider() {
//
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//
//        provider.setUserDetailsService(userDetailsService());
//
//        provider.setPasswordEncoder(passwordEncoder());
//
//        return provider;
//
//    }
// 
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//
//        return NoOpPasswordEncoder.getInstance(); // Not for production!
//
//    }
// 
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//
//        return config.getAuthenticationManager();
//
//    }
//
//}
//
// 