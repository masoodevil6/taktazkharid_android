package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultCommentSubmittedForProduct {

    @SerializedName("product_comment_id")
    private int commentId;
    @SerializedName("product_comment_title")
    private String commentTitle;
    @SerializedName("product_comment_text")
    private String commentText;
    @SerializedName("product_comment_date")
    private String commentDate;
    @SerializedName("num_like")
    private int commentLike;
    @SerializedName("num_dislike")
    private int commentDisLike;
    @SerializedName("product_comment_postive")
    private List<ModelResultCommentPostive> commentPostives;
    @SerializedName("product_comment_negative")
    private List<ModelResultCommentNegative> commentNegative;
    private String client;
    @SerializedName("product_comment_data")
    private List<ModelResultGalleryCommentSubmittedForProduct> listGalleryComment;
    @SerializedName("product_comment_params")
    private List<ModelResultCommentParams> params;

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

    public int getCommentLike() {
        return commentLike;
    }

    public void setCommentLike(int commentLike) {
        this.commentLike = commentLike;
    }

    public int getCommentDisLike() {
        return commentDisLike;
    }

    public void setCommentDisLike(int commentDisLike) {
        this.commentDisLike = commentDisLike;
    }

    public List<ModelResultCommentPostive> getCommentPostives() {
        return commentPostives;
    }

    public void setCommentPostives(List<ModelResultCommentPostive> commentPostives) {
        this.commentPostives = commentPostives;
    }

    public List<ModelResultCommentNegative> getCommentNegative() {
        return commentNegative;
    }

    public void setCommentNegative(List<ModelResultCommentNegative> commentNegative) {
        this.commentNegative = commentNegative;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public List<ModelResultGalleryCommentSubmittedForProduct> getListGalleryComment() {
        return listGalleryComment;
    }

    public void setListGalleryComment(List<ModelResultGalleryCommentSubmittedForProduct> listGalleryComment) {
        this.listGalleryComment = listGalleryComment;
    }

    public List<ModelResultCommentParams> getParams() {
        return params;
    }

    public void setParams(List<ModelResultCommentParams> params) {
        this.params = params;
    }
}
