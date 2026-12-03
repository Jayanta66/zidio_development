package com.key_stones.security;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.key_stones.ENUM.Permissions;
import com.key_stones.entity.UserAuth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTTokenUtil {
	
	private final Key key;
	
	private final long validToken = 12*60*60*1000L;
	
//    @Value("${secreteJwtString}")
//    private static String secreteJwtString;
//	
    public JWTTokenUtil(@Value("${app.jwt.secret}") String secret) {
        if (secret == null || secret.getBytes().length < 32) {
            throw new IllegalArgumentException("app.jwt.secret must be at least 32 bytes");
        }
        this.key = Keys.hmacShaKeyFor(secret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

	public String generateToken(UserAuth user) {
		
		Map<String, Object> claim = new HashMap<>();
		claim.put("role", user.getRole().name());
		Set<Permissions> perm = RoleBasedPermission.getRoleBasedPermission().get(user.getRole());
		 Date now = new Date();
		 Date exoire = new Date(now.getTime()+validToken);
		 
		 return Jwts.builder().setClaims(claim).setSubject(user
				 .getUserEmail())
				 .setIssuedAt(now)
				 .setExpiration(exoire)
				 .signWith(key, SignatureAlgorithm.HS256)
				 .compact();
	}
	
	public boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		}catch(Exception e) {
			return false;
		}
	}

	public Claims getClaims(String token) {
		
		return Jwts.parser().setSigningKey(key)
						.setSigningKey(key)
						.build()
						.parseClaimsJws(token)
						.getBody();
						
	}
	
	
	public String getUserEmail(String token) {
		
		return getClaims(token).getSubject();
	}

	public String extractToken(String header) {
		
		if(header!=null && header.startsWith("Bearer ")) {
			return header.substring(7);
		}
		return header;
	}
	
}
