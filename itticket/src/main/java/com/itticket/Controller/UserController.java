package com.itticket.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itticket.DTO.AuthResponse;
import com.itticket.DTO.LoginDTO;
import com.itticket.DTO.UserDTO;
import com.itticket.Service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5174")
public class UserController {
	
	@Autowired
	private UserService userService;


	@PostMapping("/register")
	public String addUser(@RequestBody UserDTO dto) {
		return userService.addUser(dto);
		
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginDTO dto) {
		return userService.login(dto);
	}

}
