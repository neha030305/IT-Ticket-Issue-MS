package com.itticket.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itticket.Entity.Ticket;

public interface TicketRepo extends JpaRepository<Ticket, Long>{

	List<Ticket> findByCreatedById(Long userId);

}
