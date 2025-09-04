//package demo_component.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
// 
//import demo_component.dto.AuthRequest;
//import demo_component.dto.AuthResponse;
//import demo_component.dto.JwtUtil;
// 
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
// 
//	 @Autowired
//	    private AuthenticationManager authManager;
//	  @Autowired
//	    private JwtUtil jwtUtil;
//	  
//	  @Autowired
//	    private UserDetailsService userDetailsService;
//       
//	  @PostMapping("/login")
//	  public ResponseEntity<?> login(@RequestBody AuthRequest request)
//	  {
//		  try {
//	            authManager.authenticate(
//	                new UsernamePasswordAuthenticationToken(
//	                    request.getUsername(),
//	                    request.getPassword()
//	                )
//	            );
// 
//	            var userDetails = userDetailsService.loadUserByUsername(request.getUsername());
//	            String token = jwtUtil.generateToken(userDetails);
// 
//	            return ResponseEntity.ok(new AuthResponse(token));
//	        } catch (AuthenticationException e) {
//	            return ResponseEntity.status(401).body("Invalid credentials");
//	        }
//	    }
// 
//		  
//		  
//	  }
//	  
//	  
//	  
//	  
// 
// 
// 