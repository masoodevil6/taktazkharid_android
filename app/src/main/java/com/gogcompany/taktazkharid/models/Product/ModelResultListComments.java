package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultListComments {

    @SerializedName("product_comment_id")
    private int commentId;

    @SerializedName("product_comment_title")
    private String commentTitle;

    @SerializedName("product_comment_text")
    private String commentText;

    @SerializedName("product_comment_date")
    private String commentDateMiladi;

    @SerializedName("product_comment_date_text")
    private String commentDateShamci;

    @SerializedName("comment_offer_id")
    private int commentOfferId;

    @SerializedName("comment_offer")
    private String commentOfferTitle;

    @SerializedName("comment_offer_color")
    private String commentOfferColor;

    @SerializedName("user_comment")
    private int isUserComment;

    @SerializedName("user_liked_comment")
    private int CommentUserLicked;

    @SerializedName("user_liked_disliked")
    private String CommentUserLikedDisLicked;

    @SerializedName("num_like")
    private int CommentCountLick;

    @SerializedName("num_dislike")
    private int CommentCountDisLick;

    @SerializedName("user_id")
    private int CommentUserId;

    @SerializedName("user_name")
    private String CommentUserName;

    @SerializedName("user_family")
    private String CommentUserFamily;

    @SerializedName("userBuy")
    private int CommentUserBuy;

    @SerializedName("comment_postive")
    private List<ModelResultCommentPostive> CommentPostive;

    @SerializedName("comment_negative")
    private List<ModelResultCommentNegative> CommentNegative;

    @SerializedName("comment_params")
    private List<ModelResultCommentParams> CommentParams;

    @SerializedName("comment_params_score")
    private String  CommentParamsScore;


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

    public String getCommentDateMiladi() {
        return commentDateMiladi;
    }

    public void setCommentDateMiladi(String commentDateMiladi) {
        this.commentDateMiladi = commentDateMiladi;
    }

    public String getCommentDateShamci() {
        return commentDateShamci;
    }

    public void setCommentDateShamci(String commentDateShamci) {
        this.commentDateShamci = commentDateShamci;
    }

    public int getCommentOfferId() {
        return commentOfferId;
    }

    public void setCommentOfferId(int commentOfferId) {
        this.commentOfferId = commentOfferId;
    }

    public String getCommentOfferTitle() {
        return commentOfferTitle;
    }

    public void setCommentOfferTitle(String commentOfferTitle) {
        this.commentOfferTitle = commentOfferTitle;
    }

    public String getCommentOfferColor() {
        return commentOfferColor;
    }

    public void setCommentOfferColor(String commentOfferColor) {
        this.commentOfferColor = commentOfferColor;
    }

    public int getIsUserComment() {
        return isUserComment;
    }

    public void setIsUserComment(int isUserComment) {
        this.isUserComment = isUserComment;
    }

    public int getCommentUserLicked() {
        return CommentUserLicked;
    }

    public void setCommentUserLicked(int commentUserLicked) {
        CommentUserLicked = commentUserLicked;
    }

    public String getCommentUserLikedDisLicked() {
        return CommentUserLikedDisLicked;
    }

    public void setCommentUserLikedDisLicked(String commentUserLikedDisLicked) {
        CommentUserLikedDisLicked = commentUserLikedDisLicked;
    }

    public int getCommentCountLick() {
        return CommentCountLick;
    }

    public void setCommentCountLick(int commentCountLick) {
        CommentCountLick = commentCountLick;
    }

    public int getCommentCountDisLick() {
        return CommentCountDisLick;
    }

    public void setCommentCountDisLick(int commentCountDisLick) {
        CommentCountDisLick = commentCountDisLick;
    }

    public int getCommentUserId() {
        return CommentUserId;
    }

    public void setCommentUserId(int commentUserId) {
        CommentUserId = commentUserId;
    }

    public String getCommentUserName() {
        return CommentUserName;
    }

    public void setCommentUserName(String commentUserName) {
        CommentUserName = commentUserName;
    }

    public String getCommentUserFamily() {
        return CommentUserFamily;
    }

    public void setCommentUserFamily(String commentUserFamily) {
        CommentUserFamily = commentUserFamily;
    }

    public int getCommentUserBuy() {
        return CommentUserBuy;
    }

    public void setCommentUserBuy(int commentUserBuy) {
        CommentUserBuy = commentUserBuy;
    }

    public List<ModelResultCommentPostive> getCommentPostive() {
        return CommentPostive;
    }

    public void setCommentPostive(List<ModelResultCommentPostive> commentPostive) {
        CommentPostive = commentPostive;
    }

    public List<ModelResultCommentNegative> getCommentNegative() {
        return CommentNegative;
    }

    public void setCommentNegative(List<ModelResultCommentNegative> commentNegative) {
        CommentNegative = commentNegative;
    }

    public List<ModelResultCommentParams> getCommentParams() {
        return CommentParams;
    }

    public void setCommentParams(List<ModelResultCommentParams> commentParams) {
        CommentParams = commentParams;
    }

    public String getCommentParamsScore() {
        return CommentParamsScore;
    }

    public void setCommentParamsScore(String commentParamsScore) {
        CommentParamsScore = commentParamsScore;
    }
}
