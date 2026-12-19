
package com.example.helpdeskbackend.service;

import com.example.helpdeskbackend.dto.UpdateTicketRequest;
import com.example.helpdeskbackend.entity.Ticket;
import com.example.helpdeskbackend.entity.Priority;
import com.example.helpdeskbackend.entity.Status;
import com.example.helpdeskbackend.exceptions.ResourceNotFoundException;
import com.example.helpdeskbackend.repository.TicketRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    // Create ticket
    @Override
    public Ticket createTicket(Ticket ticket) {

        return ticketRepository.save(ticket);
    }

    // Get ticket by ID
    @Override
    public Ticket getTicketById(String ticketId) {

        return ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Ticket not found with ID: " + ticketId
                        )
                );
    }

    // Update ticket
    @Override
    public Ticket updateTicket(
            String ticketId,
            UpdateTicketRequest request) {

        Ticket existingTicket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Ticket does not exist"));

        if (request.getSummary() != null) {
            existingTicket.setSummary(request.getSummary());
        }


        if (request.getStatus() != null) {
            existingTicket.setStatus(request.getStatus());
        }

        if (request.getPriority() != null) {
            existingTicket.setPriority(request.getPriority());
        }

        if (request.getUsername() != null) {
            existingTicket.setUsername(request.getUsername());
        }

        return ticketRepository.save(existingTicket);
    }

    // Delete ticket
    @Override
    public void deleteTicket(String ticketId) {

        if (!ticketRepository.existsById(ticketId)) {
            throw new ResourceNotFoundException(
                    "Ticket not found with ID: " + ticketId

            );
        }

        ticketRepository.deleteById(ticketId);
    }

    // Search by summary
    @Override
    public List<Ticket> getTicketsBySummary(String summary) {

        return ticketRepository
                .findBySummaryContainingIgnoreCase(summary);
    }

    // Get tickets by status
    @Override
    public List<Ticket> getTicketsByStatus(Status status) {

        return ticketRepository.findByStatus(status);
    }

    // Get tickets by priority
    @Override
    public List<Ticket> getTicketsByPriority(Priority priority) {

        return ticketRepository.findByPriority(priority);
    }

    // Get tickets by username
    @Override
    public List<Ticket> getTicketsByUsername(String username) {

        return ticketRepository.findByUsername(username);
    }

    // Get all tickets with pagination
    @Override
    public Page<Ticket> getAllTickets(Pageable pageable) {

        return ticketRepository.findAll(pageable);
    }

    // Get user tickets with pagination
    @Override
    public Page<Ticket> getTicketsByUsername(
            String username,
            Pageable pageable) {

        return ticketRepository.findByUsername(
                username,
                pageable
        );
    }

    // Filter by status and priority
    @Override
    public Page<Ticket> getTicketsByStatusAndPriority(
            Status status,
            Priority priority,
            Pageable pageable) {

        return ticketRepository.findByStatusAndPriority(
                status,
                priority,
                pageable
        );
    }


    // Get tickets between dates
    @Override
    public List<Ticket> getTicketsBetweenDates(
            Instant start,
            Instant end) {

        return ticketRepository.findByCreatedAtBetween(
                start,
                end
        );
    }

    // Count tickets by status
    @Override
    public long countTicketsByStatus(Status status) {

        return ticketRepository.countByStatus(status);
    }

    // Count tickets by priority
    @Override
    public long countTicketsByPriority(Priority priority) {

        return ticketRepository.countByPriority(priority);
    }

    // Count tickets by username
    @Override
    public long countTicketsByUsername(String username) {

        return ticketRepository.countByUsername(username);
    }
}
