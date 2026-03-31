package com.itticket.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itticket.DTO.TicketDTO;
import com.itticket.Entity.Ticket;
import com.itticket.Entity.User;
import com.itticket.Repository.TicketRepo;
import com.itticket.Repository.UserRepo;

@Service
public class TicketService {
	
	@Autowired
	private TicketRepo ticketRepository;

	
	 public Ticket createTicket(TicketDTO dto, User user) {

	        Ticket ticket = new Ticket();
	        ticket.setTitle(dto.getTitle());
	        ticket.setDescription(dto.getDescription());
	        ticket.setPriority(dto.getPriority());
	        ticket.setStatus("OPEN");
	        ticket.setCreatedAt(LocalDateTime.now());
	        ticket.setCreatedBy(user);

	        return ticketRepository.save(ticket);
	    }

	    public List<Ticket> getAllTickets() {
	        return ticketRepository.findAll();
	    }

	    public List<Ticket> getUserTickets(Long userId) {
	        return ticketRepository.findByCreatedById(userId);
	    }

	    public Ticket assignTicket(Long id, User admin) {
	        Ticket t = ticketRepository.findById(id).orElseThrow();
	        t.setAssignedTo(admin);
	        t.setStatus("IN_PROGRESS");
	        return ticketRepository.save(t);
	    }

	    public Ticket updateStatus(Long id, String status) {
	        Ticket t = ticketRepository.findById(id).orElseThrow();
	        t.setStatus(status);
	        return ticketRepository.save(t);
	    }
}
