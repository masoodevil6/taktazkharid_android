package com.gogcompany.taktazkharid.models.Login;

import com.google.gson.annotations.SerializedName;

public class ModelResultListCommentProductClient {

    @SerializedName("product_comment_id")
    private int commentId;
    @SerializedName("product_comment_title")
    private String commentTitle;
    @SerializedName("product_comment_text")
    private String commentText;
    @SerializedName("product_comment_date")
    private String commentDate;
    @SerializedName("num_like")
    private int commentNumLick;
    @SerializedName("num_dislike")
    private int commentNumDisLick;

    @SerializedName("comment_state_id")
    private int commentStateId;
    @SerializedName("comment_state")
    private String commentStateTitle;

    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;


    public int getCommentId() {
        return commentId;
    }

    public void setCommentId(int commentId) {
        this.commentId = commentId;
    }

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

    public int getCommentNumLick() {
        return commentNumLick;
    }

    public void setCommentNumLick(int commentNumLick) {
        this.commentNumLick = commentNumLick;
    }

    public int getCommentNumDisLick() {
        return commentNumDisLick;
    }

    public void setCommentNumDisLick(int commentNumDisLick) {
        this.commentNumDisLick = commentNumDisLick;
    }

    public int getCommentStateId() {
        return commentStateId;
    }

    public void setCommentStateId(int commentStateId) {
        this.commentStateId = commentStateId;
    }

    public String getCommentStateTitle() {
        return commentStateTitle;
    }

    public void setCommentStateTitle(String commentStateTitle) {
        this.commentStateTitle = commentStateTitle;
    }

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductNameFa() {
        return productNameFa;
    }

    public void setProductNameFa(String productNameFa) {
        this.productNameFa = productNameFa;
    }

    public String getProductNameEn() {
        return productNameEn;
    }

    public void setProductNameEn(String productNameEn) {
        this.productNameEn = productNameEn;
    }
}
