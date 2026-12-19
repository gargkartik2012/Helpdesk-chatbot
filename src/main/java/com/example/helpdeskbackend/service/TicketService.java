package com.example.helpdeskbackend.service;

import com.example.helpdeskbackend.dto.UpdateTicketRequest;
import com.example.helpdeskbackend.entity.Status;
import com.example.helpdeskbackend.entity.Ticket;
import com.example.helpdeskbackend.entity.Priority;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;

public interface TicketService {


//  CRUD
    Ticket createTicket(Ticket ticket);

    Ticket getTicketById(String ticketId);

    Ticket updateTicket(String ticketId, UpdateTicketRequest request);

    void deleteTicket(String ticketId);


    // Search tickets
    List<Ticket> getTicketsBySummary(String summary);

    // Filter tickets
    List<Ticket> getTicketsByStatus(Status status);

    List<Ticket> getTicketsByPriority(Priority priority);

    // User-specific tickets
    List<Ticket> getTicketsByUsername(String username);

    // Pagination
    Page<Ticket> getAllTickets(Pageable pageable);

    Page<Ticket> getTicketsByUsername(
            String username,
            Pageable pageable
    );

    Page<Ticket> getTicketsByStatusAndPriority(
            Status status,
            Priority priority,
            Pageable pageable
    );

    // Date filtering
    List<Ticket> getTicketsBetweenDates(
            Instant start,
            Instant end
    );

    // Statistics
    long countTicketsByStatus(Status status);

    long countTicketsByPriority(Priority priority);

    long countTicketsByUsername(String username);



}
