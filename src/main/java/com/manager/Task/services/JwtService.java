package com.manager.Task.services;

import com.manager.Task.config.JwtConfig;
import com.manager.Task.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@AllArgsConstructor
public class JwtService {
	private JwtConfig jwtConfig;

	private String generateToken(User user, long tokenExpiration) {
		return Jwts.builder()
				.subject(user.getId().toString())
				.claim("username", user.getUsername())
				.claim("email", user.getEmail())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000 * tokenExpiration))
				.signWith(jwtConfig.getSecretKey())
				.compact();
	}

	public String generateAccessToken(User user) {
		return generateToken(user, jwtConfig.getAccessTokenExpiration());
	}

	public String generateRefreshToken(User user) {
		return generateToken(user, jwtConfig.getRefreshTokenExpiration());
	}

	public boolean isTokenValid(String token) {

		try {
			var claims = getClaims(token);
			return !claims.getExpiration().after(new Date());
		} catch (Exception ex) {
			return true;
		}

	}

	public Long extractUserId(String token) {
		return Long.valueOf(getClaims(token).getSubject());
	}

	private Claims getClaims(String token) {
		return Jwts.parser()
				.verifyWith(jwtConfig.getSecretKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}
