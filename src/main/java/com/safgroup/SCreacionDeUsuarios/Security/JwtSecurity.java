package com.safgroup.SCreacionDeUsuarios.Security;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.safgroup.SCreacionDeUsuarios.dto.Others.dtoUserjwt;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;

@Component
public class JwtSecurity {

    @Value("${FS_JWT_KEY}")
    public String secretKey;

    @Value("${FS_JWT_EXPIRATION}")
    public long expirationTime; // 1 dia en milisegundos
                                // - Se colocaron 5 dias para pruebas
    public static final String PREFIX = "Bearer ";
    public static final String REFRESH_TOKEN_ROUTE = "/RefreshToken";

    private long getExpirationTimeOnMiliseconds() {
        return (expirationTime * 24 * 60 * 60 * 1000);
    }

    public String generateJwtToken(dtoUserjwt user) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + getExpirationTimeOnMiliseconds());
        Map<String, Object> claims = new HashMap<>();
        claims.put("uid", user.getId());

        return Jwts.builder().setClaims(claims).setSubject(user.getId()).setIssuedAt(now).setExpiration(expiryDate)
                .signWith(getKey(), SignatureAlgorithm.HS256).compact();
    }

    private Key getKey() {
        byte[] keyBytes = Base64.getDecoder().decode(secretKey.getBytes());
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public Claims getAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody();
    }

    public <T> T getClaims(String token, Function<Claims, T> claimsResolve) {
        final Claims claims = getAllClaims(token);
        return claimsResolve.apply(claims);
    }

    public String getUserIdFromJwtToken(String token) {
        return getClaims(token, claims -> claims.get("uid", String.class));
    }

    public String getUsernameFromJwtToken(String token) {
        return getClaims(token, Claims::getSubject);
    }

    public dtoUserjwt getUserFromJwtToken(String token) {
        return getClaims(token, claims -> {
            dtoUserjwt user = new dtoUserjwt();
            user.setId(claims.get("uid", String.class));
            return user;
        });
    }

    public Date getExpiration(String token) {
        return getClaims(token, Claims::getExpiration);
    }

    public boolean validate(String token) {
        try {
            return !getExpiration(token).before(new Date());
        } catch (SignatureException | MalformedJwtException | ExpiredJwtException | UnsupportedJwtException
                | IllegalArgumentException e) {
            // Handle malformed JWT exception
        }
        return false;
    }
}