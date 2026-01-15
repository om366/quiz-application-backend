package org.example.quiztest.service;
import org.example.quiztest.entity.quizQuetsion;
import org.example.quiztest.repository.quizQuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class quizQuestionService {
    private  final quizQuestionRepository repository;

    public quizQuestionService(quizQuestionRepository repository) {
        this.repository=repository;
    }
    public void addQuestion(quizQuetsion question){
        repository.addQuestion(question);
    }
    public List<quizQuetsion> getAll(){
        return repository.getAll();
    }
    public boolean checkAnswer(Long questionId, String selectedOption) {
        String correctAnswer = repository.getCorrectAnswer(questionId);
        return correctAnswer.equalsIgnoreCase(selectedOption);
    }
}
