package com.crudSpring.controller;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crudSpring.exception.UserNotFoundException;
import com.crudSpring.model.User;
import com.crudSpring.repository.UserRepository;

@RestController
@CrossOrigin("http://localhost:5173")
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@PostMapping("/user")
	User newUser(@RequestBody User newUser)
	{
//		System.out.println("Name :"+newUser.getName());
//		System.out.println("UserName :"+newUser.getUserName());
//		System.out.println("Email : "+newUser.getEmail());
		
		return userRepository.save(newUser);
	}
	
	@GetMapping("/users")
	List<User> getAllUser()
	{
		return userRepository.findAll();
	}

	@GetMapping("/user/{id}")
	User getUserById(@PathVariable Long id) {
		return userRepository.findById(id)
				.orElseThrow(()->new UserNotFoundException(id));
		
	}
	
	@PutMapping("/user/{id}")
	User updateUserById(@RequestBody User newUser, @PathVariable Long id) {
		return userRepository.findById(id)
				.map(user->{
					user.setUserName(newUser.getUserName());
					user.setName(newUser.getName());
					user.setEmail(newUser.getEmail());
					
					return userRepository.save(user);
					
				}).orElseThrow(()->new UserNotFoundException(id));
		
		
				
	}
	@DeleteMapping("/user/{id}")
	String deleteUser(@PathVariable Long id)
	{
		if(!userRepository.existsById(id)) {
			throw new UserNotFoundException(id);
		}
		userRepository.deleteById(id);
		return "User with id " +id+ " has been deleted success..";
		
	}
}
