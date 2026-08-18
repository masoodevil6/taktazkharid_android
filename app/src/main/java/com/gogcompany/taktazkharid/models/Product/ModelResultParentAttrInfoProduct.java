package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultParentAttrInfoProduct {

    @SerializedName("category_attr_title_id")
    private int attrParentId;
    @SerializedName("category_attr_title")
    private String attrParentTitle;
    @SerializedName("values")
    private List<ModelResultValueAttrInfoProduct> values;

    public int getAttrParentId() {
        return attrParentId;
    }

    public void setAttrParentId(int attrParentId) {
        this.attrParentId = attrParentId;
    }

    public String getAttrParentTitle() {
        return attrParentTitle;
    }

    public void setAttrParentTitle(String attrParentTitle) {
        this.attrParentTitle = attrParentTitle;
    }

    public List<ModelResultValueAttrInfoProduct> getValues() {
        return values;
    }

    public void setValues(List<ModelResultValueAttrInfoProduct> values) {
        this.values = values;
    }
}
