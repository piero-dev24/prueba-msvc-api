package com.msvc.cliente.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.msvc.cliente.model.Customer;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {


  // clave secreta — ponla en application.properties
    @Value("${jwt.secret}")
    private String secret;

    // genera el token con el customerId adentro
    public String generateToken(Customer customer) {
        return Jwts.builder()
            .subject(customer.getEmail())
            .claim("customerId",   customer.getId())
            .claim("customerName", customer.getName() + " " + customer.getLastName())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 86400000)) // 24 horas
            .signWith(getKey())
            .compact();
    }

    // saca el customerId del token
    public Long extractCustomerId(String token) {
        return getClaims(token).get("customerId", Long.class);
    }

    // saca el nombre del token
    public String extractCustomerName(String token) {
        return getClaims(token).get("customerName", String.class);
    }

    // valida que el token sea correcto
    public boolean isValid(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    private SecretKey getKey() {
        byte[] bytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(bytes);
    }

}