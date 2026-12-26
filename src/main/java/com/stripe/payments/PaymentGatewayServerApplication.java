package com.stripe.payments;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class PaymentGatewayServerApplication {
	public static void main(String[] args) {
		SpringApplication.run(PaymentGatewayServerApplication.class, args);
		log.info("PaymentGatewayServerApplication started..................");
	}

	@Bean
	RouteLocator paymentGatewayLocator(RouteLocatorBuilder builder) {
	    return builder.routes()
	        .route(p -> p.path("/stripe/v1/payments/**")
	            .filters(f -> f
	                .rewritePath(
	                    "/stripe/(?<segment>.*)",
	                    "/${segment}"
	                )
	                .addResponseHeader(
	                    "X-Response-Time",
	                    LocalDateTime.now().toString()
	                )
	            )
	            .uri("lb://PAYMENT-VALIDATION-SERVICE"))
	        .build();
	}
}