package com.QuestionPaperService.QuestionPaperService.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class QuestionPaperModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int paperid;
    @ElementCollection
    private List<Integer> questions;
    public List<Integer> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Integer> questions) {
        this.questions = questions;
    }

    public int getPaperid() {
        return paperid;
    }

    public void setPaperid(int paperid) {
        this.paperid = paperid;
    }

}
