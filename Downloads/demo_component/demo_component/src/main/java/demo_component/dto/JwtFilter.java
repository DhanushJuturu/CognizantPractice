//package demo_component.dto;
//
//import io.jsonwebtoken.Claims;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
// 
//import java.io.IOException;
//import java.util.List;
//import java.util.stream.Collectors;
// 
//@Component
//public class JwtFilter extends OncePerRequestFilter {
// 
//    @Autowired
//    private JwtUtil jwtUtil;
// 
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
//            throws ServletException, IOException {
// 
//        String authHeader = request.getHeader("Authorization");
// 
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            String jwt = authHeader.substring(7);
// 
//            Claims claims = jwtUtil.extractClaims(jwt);
//            String username = claims.getSubject();
//            List<String> roles = jwtUtil.extractRoles(jwt);
// 
//            UsernamePasswordAuthenticationToken authToken =
//                    new UsernamePasswordAuthenticationToken(username, null,
//                            roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
// 
//            SecurityContextHolder.getContext().setAuthentication(authToken);
//        }
// 
//        chain.doFilter(request, response);
//    }
//}
// 
// 