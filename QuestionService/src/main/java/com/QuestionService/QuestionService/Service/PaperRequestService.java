package com.QuestionService.QuestionService.Service;
import com.QuestionService.QuestionService.Model.QuestionPaperWrapperModel;
import com.QuestionService.QuestionService.Model.QuestionsModel;
import com.QuestionService.QuestionService.Model.SubmitForm;
import com.QuestionService.QuestionService.Repo.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PaperRequestService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Integer>> questionnumList(String subject, int num) {
        List<Integer>qlist=questionDao.findRandomQuestionsNumbersBySubject(subject,num);
        return new ResponseEntity<>(qlist, HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionPaperWrapperModel>> questionsList(List<Integer> qlist) {
        List<QuestionPaperWrapperModel> qplist = new ArrayList<>();
        for(Integer it:qlist){
            QuestionsModel questionsModel=questionDao.findById(it).orElseThrow();
            QuestionPaperWrapperModel questionPaperWrapperModel=new QuestionPaperWrapperModel();
            questionPaperWrapperModel.setQuestion(questionsModel.getQuestion());
            questionPaperWrapperModel.setOption1(questionsModel.getOption1());
            questionPaperWrapperModel.setOption2(questionsModel.getOption2());
            questionPaperWrapperModel.setOption3(questionsModel.getOption3());
            questionPaperWrapperModel.setOption4(questionsModel.getOption3());
            questionPaperWrapperModel.setOption5(questionsModel.getOption5());
            questionPaperWrapperModel.setQid(questionsModel.getQid());
            qplist.add(questionPaperWrapperModel);
        }
        return new ResponseEntity<>(qplist,HttpStatus.OK);
    }

    public ResponseEntity<Integer> resultPercentage(List<SubmitForm> submitForms) {
        int marks=0;
        int total=0;
        for(SubmitForm it:submitForms){
            QuestionsModel questionsModel=questionDao.findById(it.getQid()).orElseThrow();
            if(it.getRightAns().equals(questionsModel.getRightans())){
                marks+=questionsModel.getMarks();
            }
            total+= questionsModel.getMarks();
        }
        int percentage = (int) (((double) marks / total) * 100);
        return new ResponseEntity<>(percentage,HttpStatus.OK);
    }
}
