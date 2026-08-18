package com.gogcompany.taktazkharid.models.Public;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrChildrenProduct {

    @SerializedName("category_attr_title_id")
    private int attrChildId;
    @SerializedName("category_attr_title")
    private String attrChildTitle;
    @SerializedName("category_attr_title_notice")
    private String attrChildNotice;
    @SerializedName("category_attr_values")
    private List<ModelResultAttrValuesParent> attrValues;

    public int getAttrChildId() {
        return attrChildId;
    }

    public void setAttrChildId(int attrChildId) {
        this.attrChildId = attrChildId;
    }

    public String getAttrChildTitle() {
        return attrChildTitle;
    }

    public void setAttrChildTitle(String attrChildTitle) {
        this.attrChildTitle = attrChildTitle;
    }

    public String getAttrChildNotice() {
        return attrChildNotice;
    }

    public void setAttrChildNotice(String attrChildNotice) {
        this.attrChildNotice = attrChildNotice;
    }

    public List<ModelResultAttrValuesParent> getAttrValues() {
        return attrValues;
    }

    public void setAttrValues(List<ModelResultAttrValuesParent> attrValues) {
        this.attrValues = attrValues;
    }
}
