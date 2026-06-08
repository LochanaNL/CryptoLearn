package com.cryptolearn.controller;

import com.cryptolearn.entity.Lesson;
import com.cryptolearn.service.LessonService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@CrossOrigin(origins = "http://localhost:5173")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(
            LessonService lessonService) {

        this.lessonService = lessonService;
    }

    @GetMapping
    public List<Lesson> getAllLessons() {

        return lessonService.getAllLessons();
    }

    @GetMapping("/{lessonId}")
    public Lesson getLesson(
            @PathVariable Long lessonId) {

        return lessonService.getLesson(lessonId);
    }
}