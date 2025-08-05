package com.quiz.controller;

import com.quiz.entities.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.quiz.services.QuizService;

import java.util.List;

@RestController
@RequestMapping("/quiz")

public class QuizController {

    @Autowired
    private QuizService quizService;

    // Adding data to database  /---
    @PostMapping
    public Quiz create(@RequestBody Quiz quiz){
        return quizService.add(quiz);
    }

    // Get List of Data from Database  /---
    @GetMapping("/")
    public List<Quiz> get(){
        return quizService.get(); // using this we get list of data's ...
    }

    // Fetch data using specific id only /---
    @GetMapping("/{id}")
    public Quiz getOne(@PathVariable Long id){
        return quizService.get(id); // using this we get one particular id data ...
    }

}
