package com.itticket.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itticket.DTO.AuthResponse;
import com.itticket.DTO.LoginDTO;
import com.itticket.DTO.UserDTO;
import com.itticket.Entity.User;
import com.itticket.Repository.UserRepo;
import com.itticket.Security.JwtUtil;

@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private JwtUtil jwtUtil;

	public String addUser(UserDTO dto) {
		  Optional<User> existing = userRepo.findByEmail(dto.getEmail());

	        if (existing.isPresent()) {
	            return "User already exists";
	        }
		
		User user= new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setRole("USER");
		userRepo.save(user);
		
		return "User Added Successfully";
	}
	
    public AuthResponse login(LoginDTO dto) {

        User user = userRepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token , user);
    }
}
