package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultAnswerQuestionProduct {

    @SerializedName("answer_id")
    private int answerId;
    @SerializedName("answer_text")
    private String answerText;
    @SerializedName("answer_user")
    private String answetUser;
    @SerializedName("answer_date")
    private String answerDateMiladi;
    @SerializedName("answer_date_text")
    private String answerDateShamci;

    public int getAnswerId() {
        return answerId;
    }

    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }

    public String getAnswerText() {
        return answerText;
    }

    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }

    public String getAnswetUser() {
        return answetUser;
    }

    public void setAnswetUser(String answetUser) {
        this.answetUser = answetUser;
    }

    public String getAnswerDateMiladi() {
        return answerDateMiladi;
    }

    public void setAnswerDateMiladi(String answerDateMiladi) {
        this.answerDateMiladi = answerDateMiladi;
    }

    public String getAnswerDateShamci() {
        return answerDateShamci;
    }

    public void setAnswerDateShamci(String answerDateShamci) {
        this.answerDateShamci = answerDateShamci;
    }
}
