
package com.example.helpdeskbackend.repository;

import com.example.helpdeskbackend.entity.Ticket;
import com.example.helpdeskbackend.entity.Priority;
import com.example.helpdeskbackend.entity.Status;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;

import java.util.List;
import java.util.Optional;


@Repository
public interface TicketRepository
        extends MongoRepository<Ticket, String> {

    // Find ticket by ID
    Optional<Ticket> findByTicketId(String ticketId);

    // Find all tickets created by a user
    List<Ticket> findByUsername(String username);

    // Pagination for user tickets
    Page<Ticket> findByUsername(
            String username,
            Pageable pageable
    );

    // Filter tickets by status
    List<Ticket> findByStatus(Status status);

    // Filter tickets by priority
    List<Ticket> findByPriority(Priority priority);

    // Filter by status and priority
    Page<Ticket> findByStatusAndPriority(
            Status status,
            Priority priority,
            Pageable pageable
    );

    // Search tickets by summary
    List<Ticket> findBySummaryContainingIgnoreCase(
            String summary
    );

    // Find user tickets by status
    Page<Ticket> findByUsernameAndStatus(
            String username,
            Status status,
            Pageable pageable
    );

    // Check ticket existence
    boolean existsByTicketId(String ticketId);

    // Count tickets
    long countByUsername(String username);

    long countByStatus(Status status);

    long countByPriority(Priority priority);

    // Delete ticket
    void deleteByTicketId(String ticketId);

    // Search by summary and status
    Page<Ticket> findBySummaryContainingIgnoreCaseAndStatus(
            String summary,
            Status status,
            Pageable pageable
    );

    // Find tickets created within a date range
    List<Ticket> findByCreatedAtBetween(
            Instant start,
            Instant end
    );

    // Find tickets by username and priority
    Page<Ticket> findByUsernameAndPriority(
            String username,
            Priority priority,
            Pageable pageable
    );

    // Count tickets by priority and status
    long countByPriorityAndStatus(
            Priority priority,
            Status status
    );
}
