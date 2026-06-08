package com.cryptolearn.service;

import com.cryptolearn.dto.QuizAnswerDTO;
import com.cryptolearn.dto.SubmitQuizRequestDTO;
import com.cryptolearn.entity.Question;
import com.cryptolearn.entity.Quiz;
import com.cryptolearn.entity.QuizResult;
import com.cryptolearn.repository.QuestionRepository;
import com.cryptolearn.repository.QuizRepository;
import com.cryptolearn.repository.QuizResultRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final QuizResultRepository quizResultRepository;

    public QuizService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            QuizResultRepository quizResultRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.quizResultRepository = quizResultRepository;
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public List<Question> getQuestions(Long quizId) {
        return questionRepository.findByQuizId(quizId);
    }

    public Integer submitQuiz(
            SubmitQuizRequestDTO request) {

        int score = 0;

        for (QuizAnswerDTO answer :
                request.getAnswers()) {

            Question question =
                    questionRepository.findById(
                            answer.getQuestionId()
                    ).orElseThrow();

            if (question.getCorrectAnswer()
                    .equalsIgnoreCase(
                            answer.getSelectedAnswer())) {

                score++;
            }
        }

        QuizResult result =
                new QuizResult();

        result.setUserId(
                request.getUserId()
        );

        result.setQuizId(
                request.getQuizId()
        );

        result.setScore(score);

        result.setAttemptDate(
                LocalDateTime.now()
        );

        quizResultRepository.save(result);

        return score;
    }

    public List<QuizResult> getResults(
            Long userId) {

        return quizResultRepository
                .findByUserId(userId);
    }
}