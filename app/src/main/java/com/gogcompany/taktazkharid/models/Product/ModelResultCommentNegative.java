package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultCommentNegative {

    @SerializedName("product_comment_negative_id")
    private int commentNegativeId;

    @SerializedName("product_comment_negative_text")
    private String commentNegativeText;

    public int getCommentNegativeId() {
        return commentNegativeId;
    }

    public void setCommentNegativeId(int commentNegativeId) {
        this.commentNegativeId = commentNegativeId;
    }

    public String getCommentNegativeText() {
        return commentNegativeText;
    }

    public void setCommentNegativeText(String commentNegativeText) {
        this.commentNegativeText = commentNegativeText;
    }
}
