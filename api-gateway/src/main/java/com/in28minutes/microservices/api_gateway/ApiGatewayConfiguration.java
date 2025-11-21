package com.in28minutes.microservices.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfiguration {
	
	@Bean
	public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
	    return builder.routes()

	            // Route 1: httpbin
	            .route(p -> p.path("/get")
	                    .filters(f -> f.addRequestHeader("MyHeader", "MyURI")
	                                   .addRequestParameter("param", "MyValue"))
	                    .uri("http://httpbin.org:80"))

	            // Route 2: Currency Exchange Service
	            .route(p -> p.path("/currency-exchange/**")
	                    .uri("lb://currency-exchange"))

	            // Route 3: Currency Conversion Service (RestTemplate-based)
	            .route(p -> p.path("/currency-conversion/**")
	                    .uri("lb://currency-conversion"))

	            // Route 4: Currency Conversion Feign Service
	            .route(p -> p.path("/currency-conversion-feign/**")
	                    .uri("lb://currency-conversion"))
	            // Route 5: New Clean URL using rewritePath
	            .route(p -> p.path("/currency-conversion-new/**")
	                    .filters(f -> f.rewritePath(
	                            "/currency-conversion-new/(?<segment>.*)",
	                            "/currency-conversion-feign/${segment}"
	                    ))
	                    .uri("lb://currency-conversion"))
	            .build();
	}
	
	}
