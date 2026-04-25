package com.ai.ChatAssist.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ai.ChatAssist.service.QnAService;

@RestController
@RequestMapping("/api/qna")
public class AIController {

    private final QnAService qnAService;

    public AIController(QnAService qnAService) {
        this.qnAService = qnAService;
    }

    @PostMapping("/ask")
    public ResponseEntity<String> askQuestion(@RequestBody Map<String, String> payload) {

        String question = payload.get("question");

        String answer = qnAService.getAnswer(question);

        return ResponseEntity.ok(answer);
    }
}