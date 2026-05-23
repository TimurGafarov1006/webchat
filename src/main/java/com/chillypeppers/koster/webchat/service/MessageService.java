package com.chillypeppers.koster.webchat.service;

import com.chillypeppers.koster.webchat.model.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private static final String MESSAGES_KEY = "chat:messages";
    private static final long MAX_MESSAGES = 100;

    private final RedisTemplate<String, ChatMessage> redisTemplate;

    public void save(ChatMessage message) {
        redisTemplate.opsForList().rightPush(MESSAGES_KEY, message);
        redisTemplate.opsForList().trim(MESSAGES_KEY, -MAX_MESSAGES, -1);
    }

    public List<ChatMessage> getAll() {
        List<ChatMessage> messages = redisTemplate.opsForList().range(MESSAGES_KEY, 0, -1);
        return messages != null ? messages : Collections.emptyList();
    }
}
