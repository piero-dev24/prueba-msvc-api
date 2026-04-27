package com.msvc.cliente.security;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;


@Component
@RequiredArgsConstructor
public class JwtFilter implements WebFilter {

    private final JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
    // busca el header Authorization
        String authHeader = exchange.getRequest()
            .getHeaders()
            .getFirst("Authorization");

        // si no hay header o no empieza con Bearer, deja pasar
        // el SecurityConfig decidirá si la ruta necesita token o no
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return chain.filter(exchange);
        }
        // extrae el token quitando "Bearer "
        String token = authHeader.substring(7);

        // valida el token
        if (!jwtUtil.isValid(token)) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // token válido — deja pasar
        return chain.filter(exchange);
    }
}
