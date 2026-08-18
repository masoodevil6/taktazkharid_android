package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultOfferComment {

    @SerializedName("comment_offer_id")
    private int commentOfferId;
    @SerializedName("comment_offer")
    private String commentOfferTitle;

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
}
