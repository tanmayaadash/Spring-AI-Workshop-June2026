package com.example.Spring_AI_Workshop_June6.controller;

import com.example.Spring_AI_Workshop_June6.service.AudioService;
import com.example.Spring_AI_Workshop_June6.service.ChatService;
import com.example.Spring_AI_Workshop_June6.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class AiController {
    @Autowired
    private ChatService chatService;

    @Autowired
    private AudioService audioService;

    @Autowired
    private ImageService imageService;

    @GetMapping("/ask-ai")
    public String askAi(@RequestParam String prompt) {
        return chatService.askAI(prompt);
    }

    @GetMapping("/generate-audio")
    public String generateAudio(@RequestParam String text) {
        return audioService.convertTextToSpeech(text);
    }

    @GetMapping("/generate-image")
    public String generateImage(@RequestParam String prompt) throws IOException {
        return imageService.generateImage(prompt);
    }
}
