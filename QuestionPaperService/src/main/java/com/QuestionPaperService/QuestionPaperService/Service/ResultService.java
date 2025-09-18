package com.QuestionPaperService.QuestionPaperService.Service;
import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperQs;
import com.QuestionPaperService.QuestionPaperService.Model.SubmitForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    @Autowired
    QuestionPaperQs questionPaperQs;

    public ResponseEntity<Integer> calPercentage(List<SubmitForm> submitForms) {
        int result=questionPaperQs.resultPercentage(submitForms).getBody();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
