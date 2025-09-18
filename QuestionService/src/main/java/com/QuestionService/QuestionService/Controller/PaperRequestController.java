package com.QuestionService.QuestionService.Controller;

import com.QuestionService.QuestionService.Model.QuestionPaperWrapperModel;
import com.QuestionService.QuestionService.Model.SubmitForm;
import com.QuestionService.QuestionService.Service.PaperRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fetch")
public class PaperRequestController {

    @Autowired
    private PaperRequestService papperRequestService;

    @GetMapping("/listofquestionsnumbers")
    public ResponseEntity<List<Integer>> questionnumList(@RequestParam String subject,@RequestParam int num){
            return papperRequestService.questionnumList(subject,num);
    }

    @PostMapping("/listofquestion")
    public ResponseEntity<List<QuestionPaperWrapperModel>> questionsList(@RequestBody List<Integer> qlist){
        return papperRequestService.questionsList(qlist);
    }

    @PostMapping("/resultPercentage")
    public ResponseEntity<Integer> resultPercentage(@RequestBody List<SubmitForm> submitForms){
        return papperRequestService.resultPercentage(submitForms);
    }

}
