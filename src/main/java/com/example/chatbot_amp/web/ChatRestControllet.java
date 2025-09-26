package com.example.chatbot_amp.web;

import com.example.chatbot_amp.services.ChatAiService;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;

@RestController
@RequestMapping("/chat")
public class ChatRestControllet {
    private ChatAiService chatAiService;

    public ChatRestControllet(ChatAiService chatAiService) {
        this.chatAiService = chatAiService;
    }

    @GetMapping(value = "/ask",produces = MediaType.TEXT_PLAIN_VALUE)
    public String ask(String question){
        return chatAiService.ragChat(question);
    }
}
