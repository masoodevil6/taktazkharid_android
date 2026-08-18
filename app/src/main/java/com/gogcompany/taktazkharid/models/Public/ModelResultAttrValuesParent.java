package com.gogcompany.taktazkharid.models.Public;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrValuesParent {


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
