package com.QuestionPaperService.QuestionPaperService.Controller;

import com.QuestionPaperService.QuestionPaperService.Model.SubmitForm;
import com.QuestionPaperService.QuestionPaperService.Service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/submit")
public class ResultsController {

    @Autowired
    ResultService resultService;

    @PostMapping("/results")
    public ResponseEntity<Integer>calPercentage(@RequestBody List<SubmitForm> submitForms){
        return resultService.calPercentage(submitForms);
    }
}
