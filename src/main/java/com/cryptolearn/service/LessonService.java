package com.cryptolearn.service;

import com.cryptolearn.entity.Lesson;
import com.cryptolearn.repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;

    public LessonService(
            LessonRepository lessonRepository) {

        this.lessonRepository = lessonRepository;
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    public Lesson getLesson(Long lessonId) {

        return lessonRepository.findById(lessonId)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Lesson not found"
                        )
                );
    }
}