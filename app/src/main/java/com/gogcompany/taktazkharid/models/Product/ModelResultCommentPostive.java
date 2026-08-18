package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultCommentPostive {

    @SerializedName("product_comment_postive_id")
    private  int commentPostiveId;

    @SerializedName("product_comment_postive_text")
    private  String commentPostiveText;

    public int getCommentPostiveId() {
        return commentPostiveId;
    }

    public void setCommentPostiveId(int commentPostiveId) {
        this.commentPostiveId = commentPostiveId;
    }

    public String getCommentPostiveText() {
        return commentPostiveText;
    }

    public void setCommentPostiveText(String commentPostiveText) {
        this.commentPostiveText = commentPostiveText;
    }
}
