package com.ps016.gateway.config;

import com.ps016.gateway.security.JwtService;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {

        return builder.routes()

                .route("auth", route -> route
                        .path("/api/auth/**")
                        .uri("lb://AUTH-SERVICE"))

                .route("rooms", route -> route
                        .path("/api/rooms/**")
                        .uri("lb://ROOM-SERVICE"))

                .route("bookings", route -> route
                        .path("/api/bookings/**")
                        .uri("lb://BOOKING-SERVICE"))

                .route("payments", route -> route
                        .path("/api/payments/**")
                        .uri("lb://PAYMENT-SERVICE"))

                .build();
    }

    @Bean
    public GlobalAuthFilter globalAuthFilter(JwtService jwtService) {
        return new GlobalAuthFilter(jwtService);
    }

    public static class GlobalAuthFilter
            implements org.springframework.cloud.gateway.filter.GlobalFilter,
                       org.springframework.core.Ordered {

        private final JwtService jwtService;

        public GlobalAuthFilter(JwtService jwtService) {
            this.jwtService = jwtService;
        }

        @Override
        public int getOrder() {
            return -10;
        }

        @Override
        public Mono<Void> filter(
                ServerWebExchange exchange,
                GatewayFilterChain chain) {

            String path = exchange.getRequest()
                    .getURI()
                    .getPath();

            // Public endpoints
            if (!path.startsWith("/api/")
                    || path.startsWith("/api/auth/")
                    || path.startsWith("/api/rooms/")) {

                return chain.filter(exchange);
            }

            // Protected endpoints
            String authorization =
                    exchange.getRequest()
                            .getHeaders()
                            .getFirst("Authorization");

            if (authorization == null
                    || !authorization.startsWith("Bearer ")) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }

            try {

                String token = authorization.substring(7);

                jwtService.parse(token);

                return chain.filter(exchange);

            } catch (Exception e) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse().setComplete();
            }
        }
    }
}