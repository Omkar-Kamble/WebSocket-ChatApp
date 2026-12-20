package com.example.WebSocket_ChatApp.controller;

import com.example.WebSocket_ChatApp.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message){
        System.out.println("Received: " + message.getContent());
        return message;
    }
}
