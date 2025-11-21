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

import com.in28minutes.rest.webservices.restful_web_services.jpa.PostJpaRepository;
import com.in28minutes.rest.webservices.restful_web_services.jpa.UserJpaRepository;

import jakarta.validation.Valid;

@RestController
public class UserResourceController {
	
	@Autowired
	UserJpaRepository userJpaRepository;
	
	@Autowired
	PostJpaRepository postJpaRepository;
	
	@GetMapping("/jpa/users")
	public List<User> retriveAllUsers()
	{
		return userJpaRepository.findAll();
	}
	
	@GetMapping("/jpa/users/{id}")
	public EntityModel<User> retriveForSpecificUser(@PathVariable Integer id)
	{
		Optional<User> user= userJpaRepository.findById(id);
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
	
	@PostMapping("/jpa/users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user)
	{
	
		 User savedUser=userJpaRepository.save(user);
		 URI location=ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		 return ResponseEntity.created(location).build();
	}
	
	@DeleteMapping("/jpa/users/{id}")
	public Optional<User> deleteUserById(@PathVariable Integer id)
	{
		Optional<User> user= userJpaRepository.findById(id);
		System.out.println(user);
		if(user.isEmpty())
		{
			throw new UserNotFoundException("user not found with user id :"+id);
		}
		else
		{
			userJpaRepository.deleteById(id);
		}
		
		return user;
	}
	
	@GetMapping("/jpa/users/{id}/post")
	public List<Post> retrivePostForUser(@PathVariable Integer id)
	{
		Optional<User> user= userJpaRepository.findById(id);
		System.out.println(user);
		if(user.isEmpty())
		{
			throw new UserNotFoundException("user not found with user id :"+id);
		}
		
		
		return user.get().getPosts();
	}
	
	@PostMapping("/jpa/users/{id}/createPost")
	public ResponseEntity<Object> createPostForUser(@PathVariable Integer id,@Valid @RequestBody Post post)
	{
		Optional<User> identifiedUser= userJpaRepository.findById(id);
		if(identifiedUser.isEmpty())
		{
			throw new UserNotFoundException("user not found with user id :"+id);
		}
		
		post.setUser(identifiedUser.get());
		
		Post savedPost=postJpaRepository.save(post);
		
		 URI location=ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedPost.getId()).toUri();
		 return ResponseEntity.created(location).build();
	}

}
