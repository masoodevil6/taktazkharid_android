package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultQuestionProduct {

    @SerializedName("question_id")
    private int questionId;
    @SerializedName("question_text")
    private String questionText;
    @SerializedName("question_date")
    private String questionDateMiladi;
    @SerializedName("question_date_text")
    private String questionDateShamci;
    @SerializedName("question_user")
    private String questionUser;
    @SerializedName("answers")
    private List<ModelResultAnswerQuestionProduct> answers;


    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getQuestionDateMiladi() {
        return questionDateMiladi;
    }

    public void setQuestionDateMiladi(String questionDateMiladi) {
        this.questionDateMiladi = questionDateMiladi;
    }

    public String getQuestionDateShamci() {
        return questionDateShamci;
    }

    public void setQuestionDateShamci(String questionDateShamci) {
        this.questionDateShamci = questionDateShamci;
    }

    public String getQuestionUser() {
        return questionUser;
    }

    public void setQuestionUser(String questionUser) {
        this.questionUser = questionUser;
    }

    public List<ModelResultAnswerQuestionProduct> getAnswers() {
        return answers;
    }

    public void setAnswers(List<ModelResultAnswerQuestionProduct> answers) {
        this.answers = answers;
    }
}
