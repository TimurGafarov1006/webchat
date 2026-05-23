package com.chillypeppers.koster.webchat.controller;

import com.chillypeppers.koster.webchat.model.ChatMessage;
import com.chillypeppers.koster.webchat.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SubscribeMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/send")
    public void send(ChatMessage message) {
        message.setTimestamp(System.currentTimeMillis());
        messageService.save(message);
        messagingTemplate.convertAndSend("/topic/messages", message);
    }

    @SubscribeMapping("/history")
    public List<ChatMessage> history() {
        return messageService.getAll();
    }
}
