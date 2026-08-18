package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultSurveyProduct {

    @SerializedName("answer_question")
    private List<ModelResultListQuestionSurveyProduct> listQuestionAndAnswer;
    @SerializedName("answer_do_me")
    private int isDisableSurvey;
    private String titleParentCategory;

    public List<ModelResultListQuestionSurveyProduct> getListQuestionAndAnswer() {
        return listQuestionAndAnswer;
    }

    public void setListQuestionAndAnswer(List<ModelResultListQuestionSurveyProduct> listQuestionAndAnswer) {
        this.listQuestionAndAnswer = listQuestionAndAnswer;
    }

    public int getIsDisableSurvey() {
        return isDisableSurvey;
    }

    public void setIsDisableSurvey(int isDisableSurvey) {
        this.isDisableSurvey = isDisableSurvey;
    }

    public String getTitleParentCategory() {
        return titleParentCategory;
    }

    public void setTitleParentCategory(String titleParentCategory) {
        this.titleParentCategory = titleParentCategory;
    }
}
