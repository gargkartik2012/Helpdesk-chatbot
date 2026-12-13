package com.example.helpdeskbackend.config;

import com.example.helpdeskbackend.entity.Ticket;

import org.springframework.data.mongodb.core.mapping.event.BeforeConvertCallback;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.time.Instant;


@Component
public class TicketEntityCallback
        implements BeforeConvertCallback<Ticket> {

    @Override
    @NonNull
    public Ticket onBeforeConvert(
            @NonNull Ticket ticket,
            @NonNull String collection
    ) {

        Instant now = Instant.now();

        if (ticket.getCreatedAt() == null) {
            ticket.setCreatedAt(now);
        }

        ticket.setUpdatedAt(now);

        return ticket;
    }
}