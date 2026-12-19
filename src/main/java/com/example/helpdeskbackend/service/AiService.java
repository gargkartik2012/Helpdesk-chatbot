package com.example.helpdeskbackend.service;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Getter
@Setter
public class AiService {

    private final ChatClient chatClient;


    public String getResponseFromAssistant(String query){
        return this.chatClient.
                prompt()
                .user(query)
                .call()
                .content();
    }
}
