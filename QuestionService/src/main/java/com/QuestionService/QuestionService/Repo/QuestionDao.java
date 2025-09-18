package com.QuestionService.QuestionService.Repo;
import com.QuestionService.QuestionService.Model.QuestionsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<QuestionsModel, Integer> {

    List<QuestionsModel> findBySubject(String subject);

    @Query(value = "SELECT * FROM questions WHERE subject = :subject ORDER BY RANDOM() LIMIT :num", nativeQuery = true)
    List<QuestionsModel> findRandomQuestionsBySubject(@Param("subject") String subject, @Param("num") int num);

    @Query(value = "SELECT qid FROM questions WHERE subject = :subject ORDER BY RANDOM() LIMIT :num", nativeQuery = true)
    List<Integer> findRandomQuestionsNumbersBySubject(@Param("subject") String subject, @Param("num") int num);
}
