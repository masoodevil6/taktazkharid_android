package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultListParamsComment {

    @SerializedName("category_comment_params_id")
    private int commentParamsId;

    @SerializedName("category_comment_params_title")
    private String commentParamsTitle;

    @SerializedName("num_total_score")
    private int commentParamsWidthScore;

    @SerializedName("text_total_score")
    private String commentParamsValueScore;

    @SerializedName("title_score")
    private String commentParamsTitleScore;

    public int getCommentParamsId() {
        return commentParamsId;
    }

    public void setCommentParamsId(int commentParamsId) {
        this.commentParamsId = commentParamsId;
    }

    public String getCommentParamsTitle() {
        return commentParamsTitle;
    }

    public void setCommentParamsTitle(String commentParamsTitle) {
        this.commentParamsTitle = commentParamsTitle;
    }

    public int getCommentParamsWidthScore() {
        return commentParamsWidthScore;
    }

    public void setCommentParamsWidthScore(int commentParamsWidthScore) {
        this.commentParamsWidthScore = commentParamsWidthScore;
    }

    public String getCommentParamsValueScore() {
        return commentParamsValueScore;
    }

    public void setCommentParamsValueScore(String commentParamsValueScore) {
        this.commentParamsValueScore = commentParamsValueScore;
    }

    public String getCommentParamsTitleScore() {
        return commentParamsTitleScore;
    }

    public void setCommentParamsTitleScore(String commentParamsTitleScore) {
        this.commentParamsTitleScore = commentParamsTitleScore;
    }
}
