//package demo_component.controller;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
// 
//@Configuration
//@EnableMethodSecurity
//public class SecurityConfig1 {
//	
//
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		return http
//				.csrf(csrf -> csrf.disable())
//				.authorizeHttpRequests(auth -> auth
//				.requestMatchers("/login", "/auth/**").permitAll()
//				.requestMatchers("/login", "/auth/**","/templates/**").permitAll()
//				
//				.anyRequest().authenticated()
//				)
//				.formLogin(form -> form
//						.loginPage("/login")
//						.defaultSuccessUrl("/home", true)
//						.permitAll()
//			)
//				.logout(logout -> logout.logoutSuccessUrl("/login"))
//				.build();
//				
//	}
//	
//	@Bean
//	public UserDetailsService users() {
//		UserDetails user1= User.withDefaultPasswordEncoder()
//		.username("ravi").password("ravi123").roles("USER").build();
//		UserDetails admin= User.withDefaultPasswordEncoder()
//				.username("admin").password("admin123").roles("ADMIN").build();			
//		return new InMemoryUserDetailsManager(user1,admin);
//		}
//	
//	
//}
// 
// 