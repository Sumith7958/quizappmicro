package com.QuestionPaperService.QuestionPaperService.Controller;

import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperWrapperModel;
import com.QuestionPaperService.QuestionPaperService.Service.QuestionPaperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questionpaper")
public class QuestionPaperController {

    @Autowired
    private QuestionPaperService questionPaperService;

    @GetMapping("/create")
    public ResponseEntity<String> createQuestionPaper(@RequestParam String subject, @RequestParam int num){
         return questionPaperService.createQPBySubnum(subject,num);
    }

    @GetMapping("/viewQuestionPaper/{id}")
    public ResponseEntity<List<QuestionPaperWrapperModel>> viewQuestionPaper(@PathVariable int id){
        return questionPaperService.viewQuestionPaper(id);
    }
}
