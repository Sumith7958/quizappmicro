package com.QuestionPaperService.QuestionPaperService.Model;
import org.springframework.stereotype.Controller;

@Controller
public class SubmitForm {
    int qid;
    String rightAns;

    public int getQid() {
        return qid;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    public String getRightAns() {
        return rightAns;
    }

    public void setRightAns(String rightAns) {
        this.rightAns = rightAns;
    }
}
