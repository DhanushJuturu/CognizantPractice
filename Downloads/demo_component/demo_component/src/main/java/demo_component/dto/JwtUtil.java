package demo_component.dto;
//
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import jakarta.annotation.PostConstruct;
// 
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//import java.security.Key;
//import java.util.*;
//import java.util.stream.Collectors;
// 
//@Component
//public class JwtUtil {
// 
//    @Value("MyJwtSecretKeyForRoleBasedAccess")
//    private String secret;
// 
//    private Key key;
// 
//    @PostConstruct
//    public void init() {
//        this.key = Keys.hmacShaKeyFor(secret.getBytes());
//    }
// 
//    public String generateToken(UserDetails userDetails) {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("roles", userDetails.getAuthorities().stream()
//                .map(auth -> auth.getAuthority())
//                .collect(Collectors.toList()));
// 
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(userDetails.getUsername())
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
// 
//    public Claims extractClaims(String token) {
//        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
//    }
// 
//    public String extractUsername(String token) {
//        return extractClaims(token).getSubject();
//    }
// 
//    public List<String> extractRoles(String token) {
//        return (List<String>) extractClaims(token).get("roles");
//    }
//}
// 
// 