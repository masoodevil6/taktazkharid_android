package com.gogcompany.taktazkharid.models.Public;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrParentProduct {

    @SerializedName("category_attr_parent_id")
    private int attrParentId;
    @SerializedName("category_attr_parent_title")
    private String attrParentTitle;
    @SerializedName("category_attr_titles")
    private List<ModelResultAttrChildrenProduct> attrChildren;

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

    public List<ModelResultAttrChildrenProduct> getAttrChildren() {
        return attrChildren;
    }

    public void setAttrChildren(List<ModelResultAttrChildrenProduct> attrChildren) {
        this.attrChildren = attrChildren;
    }
}
