package com.example.chatbot_amp.services;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.hilla.BrowserCallable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@BrowserCallable
@AnonymousAllowed
public class ChatAiService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/prompts/promptsTemplate.st")
    private Resource presource;

    // Injection via constructeur
    public ChatAiService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore; // <-- IMPORTANT
    }

    public String ragChat(String question) {
        List<Document> documents = vectorStore.similaritySearch(question);
        List<String> list = documents.stream()
                .map(Document::getText)
                .toList();
        System.out.println("Contexte envoyé au modèle: " + list);

        PromptTemplate promptTemplate = new PromptTemplate(presource);
            Prompt prompt = promptTemplate.create(
                    Map.of("context", list, "question", question)
            );

        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
