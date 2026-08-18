package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultListQuestionSurveyProduct {

    @SerializedName("category_question_id")
    private int surveyQuestionId;
    @SerializedName("category_question")
    private String surveyQuestionTitle;
    @SerializedName("count_answer")
    private int surveyCountAnswer;
    @SerializedName("answers")
    private List<ModelResultListAnswerSurveyProduct> answers;

    public int getSurveyQuestionId() {
        return surveyQuestionId;
    }

    public void setSurveyQuestionId(int surveyQuestionId) {
        this.surveyQuestionId = surveyQuestionId;
    }

    public String getSurveyQuestionTitle() {
        return surveyQuestionTitle;
    }

    public void setSurveyQuestionTitle(String surveyQuestionTitle) {
        this.surveyQuestionTitle = surveyQuestionTitle;
    }

    public int getSurveyCountAnswer() {
        return surveyCountAnswer;
    }

    public void setSurveyCountAnswer(int surveyCountAnswer) {
        this.surveyCountAnswer = surveyCountAnswer;
    }

    public List<ModelResultListAnswerSurveyProduct> getAnswers() {
        return answers;
    }

    public void setAnswers(List<ModelResultListAnswerSurveyProduct> answers) {
        this.answers = answers;
    }
}
