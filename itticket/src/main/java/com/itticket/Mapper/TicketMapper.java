package com.itticket.Mapper;

import java.time.LocalDateTime;

import com.itticket.DTO.TicketDTO;
import com.itticket.Entity.Ticket;
import com.itticket.Entity.User;

public class TicketMapper {
	
	public static Ticket toEntity(TicketDTO dto, User user) {
		
		Ticket ticket=new Ticket();
		
		ticket.setTitle(dto.getTitle());
		ticket.setDescription(dto.getDescription());
		ticket.setPriority(dto.getPriority());
		ticket.setStatus("OPEN");
		ticket.setCreatedAt(LocalDateTime.now());
		ticket.setCreatedBy(user);
		
		return ticket;
	}

}
