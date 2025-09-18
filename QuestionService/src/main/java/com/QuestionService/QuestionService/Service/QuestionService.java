package com.QuestionService.QuestionService.Service;
import com.QuestionService.QuestionService.Model.QuestionsModel;
import com.QuestionService.QuestionService.Repo.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<QuestionsModel>> getAllQuestions(String subject) {
        return new ResponseEntity<>(questionDao.findBySubject(subject), HttpStatus.OK);
    }

    public ResponseEntity<String> setQuestions(QuestionsModel question) {
        questionDao.save(question);
        return new ResponseEntity<>("Question Added",HttpStatus.OK);
    }
}
