package com.QuestionPaperService.QuestionPaperService.Repo;

import com.QuestionPaperService.QuestionPaperService.Model.QuestionPaperModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionPaperDAO extends JpaRepository<QuestionPaperModel,Integer> {
}
