package com.example.WebSocket_ChatApp.controller;

import com.example.WebSocket_ChatApp.model.ChatMessage;
import com.example.WebSocket_ChatApp.service.WebSocketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/chat")
public class ChatRestController {
    private final WebSocketService webSocketService;

    public ChatRestController(WebSocketService webSocketService) {
        this.webSocketService = webSocketService;
    }

    @PostMapping("/send")
    public ResponseEntity<ChatMessage> sendMessage(@RequestBody ChatMessage chatMessage) {
        System.out.println("Received: " + chatMessage.getContent());
        webSocketService.sendMessage(chatMessage);
        return new ResponseEntity<>(chatMessage, HttpStatus.OK);
    }
}
