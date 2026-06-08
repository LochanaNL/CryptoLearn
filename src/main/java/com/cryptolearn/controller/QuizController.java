package com.cryptolearn.controller;

import com.cryptolearn.dto.SubmitQuizRequestDTO;
import com.cryptolearn.entity.Question;
import com.cryptolearn.entity.Quiz;
import com.cryptolearn.entity.QuizResult;
import com.cryptolearn.service.QuizService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "http://localhost:5173")
public class QuizController {

    private final QuizService quizService;

    public QuizController(
            QuizService quizService) {

        this.quizService = quizService;
    }

    @GetMapping
    public List<Quiz> getAllQuizzes() {

        return quizService.getAllQuizzes();
    }

    @GetMapping("/{quizId}/questions")
    public List<Question> getQuestions(
            @PathVariable Long quizId) {

        return quizService.getQuestions(quizId);
    }

    @PostMapping("/submit")
    public Integer submitQuiz(
            @RequestBody SubmitQuizRequestDTO request) {

        return quizService.submitQuiz(request);
    }

    @GetMapping("/results/{userId}")
    public List<QuizResult> getResults(
            @PathVariable Long userId) {

        return quizService.getResults(userId);
    }
}