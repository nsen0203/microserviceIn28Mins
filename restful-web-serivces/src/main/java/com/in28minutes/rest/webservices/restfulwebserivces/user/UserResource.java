package com.in28minutes.rest.webservices.restfulwebserivces.user;

import java.net.URI;
import java.util.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponents;

import jakarta.validation.Valid;

@RestController
public class UserResource {
	
	@Autowired
	private UserDaoService userDaoService;
	
	//Get /users
	@GetMapping("/users")
	public List<User> retrieveAllUser(){
		return userDaoService.findAll();
		
	}
	
	// Get specific /user/1
//	@GetMapping("/users/{id}")
//	public User retrieveUser(@PathVariable int id) {
//		//return userDaoService.findOne(id);
//		User user = userDaoService.findOne(id);
//		if(user==null) {
//			throw new UserNotFoundException("id:"+id);
//		}
//		return user;
//	}
	
	@GetMapping("/users/{id}")
	public EntityModel<User> retrieveUser(@PathVariable int id) {
		//return userDaoService.findOne(id);
		User user = userDaoService.findOne(id);
		if(user==null) {
			throw new UserNotFoundException("id:"+id);
		}
		EntityModel<User> entityModel = EntityModel.of(user);
		WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllUser());
		entityModel.add(link.withRel("all-user"));
		
		return entityModel;
	}
	
	// Delete specific /user/1
	@DeleteMapping("/users/{id}")
	public void deleteUser(@PathVariable int id) {
		// return userDaoService.findOne(id);
		userDaoService.deleteById(id);
	}
	
	//Post /users
	@PostMapping("/users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		User savedUser = userDaoService.save(user);
		// /user/4 => /user/{id},    user.getID
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).build();	
	}
	

}
