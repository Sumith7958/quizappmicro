package com.QuestionPaperService.QuestionPaperService.Model;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTIONSERVICE")
public interface QuestionPaperQs {

    @GetMapping("fetch/listofquestionsnumbers")//important to add fetch sometime missed
    public ResponseEntity<List<Integer>> questionnumList(@RequestParam String subject, @RequestParam int num);

    @PostMapping("fetch/listofquestion")
    public ResponseEntity<List<QuestionPaperWrapperModel>> questionsList(@RequestBody List<Integer> qlist);

    @PostMapping("fetch/resultPercentage")
    public ResponseEntity<Integer> resultPercentage(@RequestBody List<SubmitForm> submitForms);

}
