package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultValueParamsSearchProduct {

    @SerializedName("category_attr_value_id")
    private int attrValueId;
    @SerializedName("category_attr_value_title")
    private String attrValueTitle;

    public int getAttrValueId() {
        return attrValueId;
    }

    public void setAttrValueId(int attrValueId) {
        this.attrValueId = attrValueId;
    }

    public String getAttrValueTitle() {
        return attrValueTitle;
    }

    public void setAttrValueTitle(String attrValueTitle) {
        this.attrValueTitle = attrValueTitle;
    }

}
