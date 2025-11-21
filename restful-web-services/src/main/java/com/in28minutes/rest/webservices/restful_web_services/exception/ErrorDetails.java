package com.in28minutes.rest.webservices.restful_web_services.exception;

import java.time.LocalDateTime;

public record ErrorDetails(LocalDateTime timestamp,String message ,String details) {

}
