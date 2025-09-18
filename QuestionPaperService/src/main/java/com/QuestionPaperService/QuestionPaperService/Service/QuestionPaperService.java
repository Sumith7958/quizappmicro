package com.QuestionPaperService.QuestionPaperService.Service;

import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperModel;
import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperQs;
import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperWrapperModel;
import com.QuestionPaperService.QuestionPaperService.Repo.QuestionPaperDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionPaperService {
    @Autowired
    QuestionPaperDAO questionPaperDAO;
    @Autowired
    QuestionPaperQs questionPaperQs;

    public ResponseEntity<String> createQPBySubnum(String subject, int num) {

        List<Integer> listq=questionPaperQs.questionnumList(subject,num).getBody();
        QuestionPaperModel questionPaperModel=new QuestionPaperModel();
        questionPaperModel.setQuestions(listq);
        questionPaperDAO.save(questionPaperModel);
        return new ResponseEntity<>("QPCreated", HttpStatus.OK);

    }

    public ResponseEntity<List<QuestionPaperWrapperModel>> viewQuestionPaper(int id) {
        QuestionPaperModel qp = questionPaperDAO.findById(id).orElseThrow();
        List<QuestionPaperWrapperModel> list=questionPaperQs.questionsList(qp.getQuestions()).getBody();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
}
