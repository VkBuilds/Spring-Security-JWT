package com.SB.SpringJWT.Token.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SB.SpringJWT.Token.Entity.Users;
import com.SB.SpringJWT.Token.Service.UserService;

@RestController
public class Controller {
	
	@Autowired
	private UserService service;
	
	@GetMapping("/getUsers")
	public List<Users> getUsers() {
		return service.getUsers();
	}
	
	@PostMapping("/addUser")
	public Users addUser(@RequestBody Users user) {
		return service.addUser(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Users user) {
		return service.verify(user);
	}

	

}
