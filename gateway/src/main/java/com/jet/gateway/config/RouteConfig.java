package com.jet.gateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RouteConfig {

    @Value("${services.test1}")
    private String test1;

    @Value("${services.test2}")
    private String test2;

    private final JwtFilter jwtFilter;


    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder){
        return builder.routes()
                .route("test1", r->r
                        .path("/api/v1/test1/**", "/api/v1/security/**")
                        .filters(f->f.filter(jwtFilter))//controller api-ler
                        .uri(test1))
                .route("test2", r->r
                        .path("/api/v1/auth/**")
                        .uri(test2)
                ).build();

        // Huseyn solution
//        return builder.routes()
//                .route("test1", r->r
//                        .path("/test1/**")
//                        .filters(f-> f.stripPrefix(1))//controller api-ler
//                        .uri(test1))
//                .route("test2", r->r
//                        .path("/test2/**")
//                        .filters(f->f.stripPrefix(1))
//                        .uri(test2)
//                ).build();
    }
}
