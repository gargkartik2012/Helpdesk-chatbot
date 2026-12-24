package com.example.helpdeskbackend.tools;

import com.example.helpdeskbackend.dto.UpdateTicketRequest;
import com.example.helpdeskbackend.entity.Ticket;
import com.example.helpdeskbackend.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import com.example.helpdeskbackend.entity.Status;
import com.example.helpdeskbackend.entity.Priority;
import java.util.List;


@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {


    private final TicketService ticketService;

    @Tool(description = "This tool helps to create new ticket in database.")
    public Ticket createTicketTool(@ToolParam(description = "Ticket details") Ticket ticket){
        return ticketService.createTicket(ticket);
    }


    @Tool(description = "This tool helps to retrieve tickets by username.")
    public List<Ticket> getTicketByUserName(@ToolParam(description = "username whose tickets you want to retrieve") String username){
        return ticketService.getTicketsByUsername(username);
    }


    @Tool(description = "This tool helps to update ticket in database.")
    public Ticket updateTicketTool(@ToolParam(description = "Ticket details") String ticketId, UpdateTicketRequest request){
        return ticketService.updateTicket(ticketId, request);
    }


    @Tool(description = "This tool helps to delete ticket from database.")
    public void deleteTicketTool(@ToolParam(description = "Ticket details") String ticketId){
          ticketService.deleteTicket(ticketId);
    }

    @Tool(description = "This tool helps to retrieve ticket from database by summary.")
    public List<Ticket> getTicketBySummaryTool(@ToolParam(description = "Ticket summary") String summary){
        return ticketService.getTicketsBySummary(summary);
    }


    @Tool(description = "This tool helps to retrieve ticket from database by status.")
    public List<Ticket> getTicketsByStatusTool(@ToolParam(description = "Ticket status") Status status){
        return ticketService.getTicketsByStatus(status);

    }


    @Tool(description = "This tool helps to retrieve ticket from database by priority.")
    public List<Ticket> getTicketsByPriorityTool(@ToolParam(description = "Ticket priority") Priority priority){
        return ticketService.getTicketsByPriority(priority);
    }


    @Tool(description = "This tool helps to retrieve ticket from database by username.")
    public List<Ticket> getTicketsByUsernameTool(@ToolParam(description = "username whose tickets you want to retrieve") String username){
        return ticketService.getTicketsByUsername(username);
    }


}
