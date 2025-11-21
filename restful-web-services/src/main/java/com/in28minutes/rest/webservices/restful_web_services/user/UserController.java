package com.in28minutes.rest.webservices.restful_web_services.user;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	UserDaoService userDaoService;
	
	@GetMapping("/users")
	public List<User> retriveAllUsers()
	{
		return userDaoService.findAll();
	}
	
	@GetMapping("/users/{id}")
	public EntityModel<User> retriveForSpecificUser(@PathVariable Integer id)
	{
		Optional<User> user= userDaoService.findById(id);
		System.out.println(user);
		if(user.isEmpty())
		{
			throw new UserNotFoundException("user not found with user id :"+id);
		}
		EntityModel<User> entityModel=EntityModel.of(user.get());
				
	    WebMvcLinkBuilder linkToUsers = WebMvcLinkBuilder.linkTo(
	            WebMvcLinkBuilder.methodOn(this.getClass()).retriveAllUsers()
	    );	
	    
	    entityModel.add(linkToUsers.withRel("all-users"));
		return entityModel;
	}
	
	@PostMapping("/users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user)
	{
	
		 User savedUser=userDaoService.save(user);
		 URI location=ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		 return ResponseEntity.created(location).build();
	}
	
	@DeleteMapping("/users/{id}")
	public Optional<User> deleteUserById(@PathVariable Integer id)
	{
		Optional<User> user= userDaoService.findById(id);
		System.out.println(user);
		if(user.isEmpty())
		{
			throw new UserNotFoundException("user not found with user id :"+id);
		}
		else
		{
			userDaoService.removeUserById(id);
		}
		
		return user;
	}

}
