package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultCommentSelectedInfoProduct {

    @SerializedName("product_comment_title")
    private String commentTitle;
    @SerializedName("product_comment_text")
    private String commentText;
    @SerializedName("product_comment_date")
    private String commentDate;
    @SerializedName("user_name")
    private String commentUserName;
    @SerializedName("user_family")
    private String commentUserFamily;
    @SerializedName("score")
    private String commentScore;

    public String getCommentTitle() {
        return commentTitle;
    }

    public void setCommentTitle(String commentTitle) {
        this.commentTitle = commentTitle;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public String getCommentDate() {
        return commentDate;
    }

    public void setCommentDate(String commentDate) {
        this.commentDate = commentDate;
    }

    public String getCommentUserName() {
        return commentUserName;
    }

    public void setCommentUserName(String commentUserName) {
        this.commentUserName = commentUserName;
    }

    public String getCommentUserFamily() {
        return commentUserFamily;
    }

    public void setCommentUserFamily(String commentUserFamily) {
        this.commentUserFamily = commentUserFamily;
    }

    public String getCommentScore() {
        return commentScore;
    }

    public void setCommentScore(String commentScore) {
        this.commentScore = commentScore;
    }
}
