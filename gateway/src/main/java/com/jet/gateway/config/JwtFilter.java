package com.jet.gateway.config;

import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Date;

@Component
public class JwtFilter implements GatewayFilter {
    @Value("${jwt.secret}")
    private String SECRET;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String token = extractJwtFromRequest(exchange.getRequest().getHeaders().getFirst("Authorization"));

        if (token.isEmpty() || token == null){
            throw new RuntimeException("token is NULL");
        }

        var userId = extractUserId(token);
//
//        exchange.getRequest()
//                .mutate()
//                .header("User-Id", String.valueOf(userId));

        ServerHttpRequest mutatedRequest = exchange.getRequest()
                .mutate()
                .header("User-Id", userId)
                .build();

        ServerWebExchange mutatedExchange = exchange
                .mutate()
                .request(mutatedRequest)
                .build();

        return chain.filter(mutatedExchange);
    }

    private String extractJwtFromRequest(String authorizationHeader) {
        if(authorizationHeader != null && authorizationHeader.startsWith("Bearer ")){
            return authorizationHeader.substring(7);
        }
        return null;
    }

    public String extractUserId(String token){
        var jwtPayload = Jwts.parserBuilder()
                .setSigningKey(SECRET.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
        var userId = jwtPayload.getSubject();
        var expireDate = jwtPayload.getExpiration();

        if(expireDate.before(new Date())){
            throw new RuntimeException("Token expired");
        }
        return userId;
    }
}
