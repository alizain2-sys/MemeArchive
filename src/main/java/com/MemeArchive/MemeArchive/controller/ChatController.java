package com.MemeArchive.MemeArchive.controller;

import com.MemeArchive.MemeArchive.service.GeminiChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final GeminiChatService geminiChatService;

    public ChatController(GeminiChatService geminiChatService) {
        this.geminiChatService = geminiChatService;
    }

    @PostMapping
    @SuppressWarnings("rawtypes")
    public ResponseEntity chat(@RequestBody Map body) {
        String message = body.get("message") != null ? body.get("message").toString().trim() : "";
        if (message.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Message cannot be empty."));
        }

        Long memeId = null;
        if (body.get("memeId") != null && !body.get("memeId").toString().isBlank()
                && !"ALL".equalsIgnoreCase(body.get("memeId").toString())) {
            try {
                memeId = Long.parseLong(body.get("memeId").toString());
            } catch (NumberFormatException ignored) {
            }
        }

        return ResponseEntity.ok(geminiChatService.askHistorian(message, memeId));
    }
}