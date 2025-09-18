package com.QuestionService.QuestionService.Controller;
import com.QuestionService.QuestionService.Model.QuestionsModel;
import com.QuestionService.QuestionService.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("/{subject}")
    public ResponseEntity<List<QuestionsModel>> getQuestions(@PathVariable String subject){
        return questionService.getAllQuestions(subject);
    }

    @PostMapping("/add")
    public ResponseEntity<String> setQuestions(@RequestBody QuestionsModel question){
        return questionService.setQuestions(question);
    }
}
