package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrParentProductComparision {

    @SerializedName("category_attr_parent_id")
    private int attrParentId;
    @SerializedName("category_attr_parent_title")
    private String attrParentTitle;
    @SerializedName("category_attr_titles")
    private List<ModelResultAttrTitleProductComparision> listTitleAttr;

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

    public List<ModelResultAttrTitleProductComparision> getListTitleAttr() {
        return listTitleAttr;
    }

    public void setListTitleAttr(List<ModelResultAttrTitleProductComparision> listTitleAttr) {
        this.listTitleAttr = listTitleAttr;
    }
}
