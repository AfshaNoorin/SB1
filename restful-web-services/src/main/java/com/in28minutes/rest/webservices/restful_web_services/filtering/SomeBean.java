package com.in28minutes.rest.webservices.restful_web_services.filtering;

import org.hibernate.annotations.Filter;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@JsonFilter("someBeanFilter")
public record SomeBean(//@JsonIgnore 
		String field1,String field2,String field3) {

}