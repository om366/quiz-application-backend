package org.example.quiztest.controller;
import org.example.quiztest.dto.AnswerRequest;
import org.example.quiztest.service.quizQuestionService;
import org.example.quiztest.entity.quizQuetsion;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Quiz")
public class quizQuestionController {
    private final quizQuestionService service;
    public quizQuestionController(quizQuestionService questionService){
        this.service=questionService;
    }

    @PostMapping("/add")
    public quizQuetsion addQuestion(@RequestBody quizQuetsion quetsion){
        service.addQuestion(quetsion);
        return quetsion;
    }

    @GetMapping("/getAll")
    public List<quizQuetsion> getAll(){
        return service.getAll();
    }


    @PostMapping("/submit")
    public Map<String, Object> submitAnswer(@RequestBody AnswerRequest request) {

        boolean isCorrect = service.checkAnswer(
                request.getQuestionId(),
                request.getSelectedOption()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("correct", isCorrect);
        response.put("questionId", request.getQuestionId());

        return response;
    }
}
