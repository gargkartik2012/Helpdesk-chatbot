package com.example.helpdeskbackend.controller;


import com.example.helpdeskbackend.dto.UpdateTicketRequest;
import com.example.helpdeskbackend.entity.Ticket;
import com.example.helpdeskbackend.entity.Status;
import com.example.helpdeskbackend.entity.Priority;

import com.example.helpdeskbackend.service.TicketService;
import com.example.helpdeskbackend.entity.ApiResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    // 1. Create Ticket
    @PostMapping("/generate-ticket")
    public ResponseEntity<ApiResponse<Ticket>> createTicket(
            @RequestBody Ticket ticket) {

        Ticket created = ticketService.createTicket(ticket);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        201,
                        "Ticket created successfully",
                        created
                ));
    }

    // 2. Get Ticket By ID
    @GetMapping("/{ticketId}")
    public ResponseEntity<ApiResponse<Ticket>> getTicketById(
            @PathVariable String ticketId) {

        Ticket ticket = ticketService.getTicketById(ticketId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Ticket retrieved successfully",
                        ticket
                )
        );
    }

    // 3. Update Ticket
    @PutMapping("/{ticketId}")
    public ResponseEntity<ApiResponse<Ticket>> updateTicket(
            @PathVariable String ticketId,
            @RequestBody UpdateTicketRequest request) {

        Ticket updated = ticketService.updateTicket(
                ticketId,
                request
        );

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Ticket updated successfully",
                        updated
                )
        );
    }

    // 4. Delete Ticket
    @DeleteMapping("/{ticketId}")
    public ResponseEntity<ApiResponse<Void>> deleteTicket(
            @PathVariable String ticketId) {

        ticketService.deleteTicket(ticketId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Ticket deleted successfully",
                        null
                )
        );
    }

    // 5. Get All Tickets With Pagination
    @GetMapping("/all/tickets")
    public ResponseEntity<ApiResponse<Page<Ticket>>> getAllTickets(
            Pageable pageable) {

        Page<Ticket> tickets =
                ticketService.getAllTickets(pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Tickets retrieved successfully",
                        tickets
                )
        );
    }

    // 6. Search Tickets By Summary
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Ticket>>> getTicketsBySummary(
            @RequestParam String summary) {

        List<Ticket> tickets =
                ticketService.getTicketsBySummary(summary);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        tickets.isEmpty()
                                ? "No tickets found matching the summary"
                                : "Tickets retrieved successfully",
                        tickets
                )
        );
    }

    // 7. Get Tickets By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Ticket>>> getTicketsByStatus(
            @PathVariable Status status) {

        List<Ticket> tickets =
                ticketService.getTicketsByStatus(status);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Tickets filtered by status successfully",
                        tickets
                )
        );
    }

    // 8. Get Tickets By Priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<ApiResponse<List<Ticket>>> getTicketsByPriority(
            @PathVariable Priority priority) {

        List<Ticket> tickets =
                ticketService.getTicketsByPriority(priority);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Tickets filtered by priority successfully",
                        tickets
                )
        );
    }

    // 9. Get Tickets By Username
    @GetMapping("/user/{username}")
    public ResponseEntity<ApiResponse<List<Ticket>>> getTicketsByUsername(
            @PathVariable String username) {

        List<Ticket> tickets =
                ticketService.getTicketsByUsername(username);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "User tickets retrieved successfully",
                        tickets
                )
        );
    }

    // 10. Get User Tickets With Pagination
    @GetMapping("/user/{username}/page")
    public ResponseEntity<ApiResponse<Page<Ticket>>> getUserTickets(
            @PathVariable String username,
            Pageable pageable) {

        Page<Ticket> tickets =
                ticketService.getTicketsByUsername(
                        username,
                        pageable
                );

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "User tickets retrieved successfully",
                        tickets
                )
        );
    }

    // 11. Filter By Status And Priority
    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<Page<Ticket>>> filterTickets(
            @RequestParam Status status,
            @RequestParam Priority priority,
            Pageable pageable) {

        Page<Ticket> tickets =
                ticketService.getTicketsByStatusAndPriority(
                        status,
                        priority,
                        pageable
                );

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Tickets filtered successfully",
                        tickets
                )
        );
    }

    // 12. Get Tickets Between Dates
    @GetMapping("/date-range")
    public ResponseEntity<ApiResponse<List<Ticket>>> getTicketsBetweenDates(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            Instant start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            Instant end) {

        if (start.isAfter(end)) {
            throw new IllegalArgumentException(
                    "Start date must not be after end date"
            );
        }

        List<Ticket> tickets =
                ticketService.getTicketsBetweenDates(start, end);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Tickets retrieved for the specified date range",
                        tickets
                )
        );
    }

    // 13. Count Tickets By Status
    @GetMapping("/count/status/{status}")
    public ResponseEntity<ApiResponse<Long>> countByStatus(
            @PathVariable Status status) {

        long count =
                ticketService.countTicketsByStatus(status);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Ticket count by status retrieved successfully",
                        count
                )
        );
    }

    // 14. Count Tickets By Priority
    @GetMapping("/count/priority/{priority}")
    public ResponseEntity<ApiResponse<Long>> countByPriority(
            @PathVariable Priority priority) {

        long count =
                ticketService.countTicketsByPriority(priority);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Ticket count by priority retrieved successfully",
                        count
                )
        );
    }

    // 15. Count Tickets By Username
    @GetMapping("/count/user/{username}")
    public ResponseEntity<ApiResponse<Long>> countByUsername(
            @PathVariable String username) {

        long count =
                ticketService.countTicketsByUsername(username);

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "User ticket count retrieved successfully",
                        count
                )
        );
    }
}
