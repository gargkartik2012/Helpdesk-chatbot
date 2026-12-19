package com.example.helpdeskbackend.dto;

import com.example.helpdeskbackend.entity.Status;
import com.example.helpdeskbackend.entity.Priority;

import lombok.Data;

@Data
public class UpdateTicketRequest {

    private String summary;

    private Status status;

    private Priority priority;

    private String username;
}
