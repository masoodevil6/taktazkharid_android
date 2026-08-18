package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultListAnswerSurveyProduct {

    @SerializedName("category_answer_id")
    private int surveyAnswerId;
    @SerializedName("category_answer")
    private String surveyAnswerTitle;
    @SerializedName("category_answer_score")
    private int surveyAnswerScore;

    public int getSurveyAnswerId() {
        return surveyAnswerId;
    }

    public void setSurveyAnswerId(int surveyAnswerId) {
        this.surveyAnswerId = surveyAnswerId;
    }

    public String getSurveyAnswerTitle() {
        return surveyAnswerTitle;
    }

    public void setSurveyAnswerTitle(String surveyAnswerTitle) {
        this.surveyAnswerTitle = surveyAnswerTitle;
    }

    public int getSurveyAnswerScore() {
        return surveyAnswerScore;
    }

    public void setSurveyAnswerScore(int surveyAnswerScore) {
        this.surveyAnswerScore = surveyAnswerScore;
    }
}
