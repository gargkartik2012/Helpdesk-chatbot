
package com.example.helpdeskbackend.entity;

import lombok.Data;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Document(collection = "help_tickets")
public class Ticket {

    @Id
    private String ticketId;

    private String summary;

    private Priority priority = Priority.MEDIUM;

    @Indexed
    private String username;

    private Status status = Status.OPEN;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    
}

