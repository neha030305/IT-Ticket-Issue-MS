package com.itticket.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.itticket.DTO.TicketDTO;
import com.itticket.Entity.Ticket;
import com.itticket.Entity.User;
import com.itticket.Repository.UserRepo;
import com.itticket.Security.JwtUtil;
import com.itticket.Service.TicketService;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "http://localhost:5174")
public class TicketController {
	
	@Autowired
	private TicketService ticketService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserRepo userRepository;
	

	  private User getUserFromToken(String header) {
	        String token = header.replace("Bearer ", "");
	        String email = jwtUtil.extractEmail(token);
	        return userRepository.findByEmail(email).orElseThrow();
	    }
	  
	  @PostMapping("/create")
	    public Ticket create(@RequestBody TicketDTO dto,
	                         @RequestHeader("Authorization") String header) {

	        User user = getUserFromToken(header);
	        return ticketService.createTicket(dto, user);
	    }

	    @GetMapping
	    public List<Ticket> getAll() {
	        return ticketService.getAllTickets();
	    }

	    @GetMapping("/user")
	    public List<Ticket> getMyTickets(@RequestHeader("Authorization") String header) {
	        User user = getUserFromToken(header);
	        return ticketService.getUserTickets(user.getId());
	    }

	    @PutMapping("/assign/{id}")
	    public Ticket assign(@PathVariable Long id,
	                         @RequestHeader("Authorization") String header) {

	        User admin = getUserFromToken(header);
	        return ticketService.assignTicket(id, admin);
	    }

	    @PutMapping("/status/{id}")
	    public Ticket updateStatus(@PathVariable Long id,
	                               @RequestParam String status) {
	        return ticketService.updateStatus(id, status);
	    }
}
