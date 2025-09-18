package com.QuestionPaperService.QuestionPaperService.Model;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import org.springframework.stereotype.Controller;

@Controller
public class QuestionPaperWrapperModel {

    @Id
    private int qid;

    @Column(nullable = false, length = 255)
    private String question;

    @Column(length = 100)
    private String option1;

    @Column(length = 100)
    private String option2;

    @Column(length = 100)
    private String option3;

    @Column(length = 100)
    private String option4;

    @Column(length = 100)
    private String option5;

    public int getQid() {
        return qid;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOption1() {
        return option1;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public String getOption2() {
        return option2;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public String getOption3() {
        return option3;
    }

    public void setOption3(String option3) {
        this.option3 = option3;
    }

    public String getOption4() {
        return option4;
    }

    public void setOption4(String option4) {
        this.option4 = option4;
    }

    public String getOption5() {
        return option5;
    }

    public void setOption5(String option5) {
        this.option5 = option5;
    }
}
