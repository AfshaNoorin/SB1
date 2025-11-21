package com.in28minutes.rest.webservices.restful_web_services.versioning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningPersonController {
	
	@GetMapping("/v1/person")
	public Person1 retriverPersonV1()
	{
		return new Person1("Bob");
	}
	
	@GetMapping("/v2/person")
	public Person2 retriverPersonV2()
	{
		return new Person2(new Name("Bob","Charlie"));
	}
	
	@GetMapping(path="/person",params="version=1")
	public Person1 retriverPersonV1RequestParams()
	{
		return new Person1("Bob");
	}
	
	@GetMapping(path="/person",params="version=2")
	public Person2 retriverPersonV2Params()
	{
		return new Person2(new Name("Bob","Charlie"));
	}
	
	@GetMapping(path="/person/header",headers="X-API-VERSION-HEADER=1")
	public Person1 retriverPersonV1RequestParamHeaders()
	{
		return new Person1("Bob");
	}
	
	@GetMapping(path="/person/header",headers="X-API-VERSION-HEADER=2")
	public Person2 retriverPersonV2RequestHeaders()
	{
		return new Person2(new Name("Bob","Charlie"));
	}
	
	@GetMapping(path="/person/accept",produces="application/vnd.company.app-v1+json")
	public Person1 retriverPersonV1PersonAcceptHeader()
	{
		return new Person1("Bob");
	}
	
	@GetMapping(path="/person/accept",produces="application/vnd.company.app-v2+json")
	public Person2 retriverPersonV2PersonAcceptHeader()
	{
		return new Person2(new Name("Bob","Charlie"));
	}
}
