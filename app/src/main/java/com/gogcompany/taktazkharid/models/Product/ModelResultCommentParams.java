package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultCommentParams {

    @SerializedName("category_comment_params_id")
    private int commentParamsId;

    @SerializedName("category_comment_params_title")
    private String commentParamsTitle;

    @SerializedName("comment_params_score")
    private int commentParamsValueScore;

    @SerializedName("width_comment_params_score")
    private int commentParamsWidthScore;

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

    public int getCommentParamsValueScore() {
        return commentParamsValueScore;
    }

    public void setCommentParamsValueScore(int commentParamsValueScore) {
        this.commentParamsValueScore = commentParamsValueScore;
    }

    public int getCommentParamsWidthScore() {
        return commentParamsWidthScore;
    }

    public void setCommentParamsWidthScore(int commentParamsWidthScore) {
        this.commentParamsWidthScore = commentParamsWidthScore;
    }
}
