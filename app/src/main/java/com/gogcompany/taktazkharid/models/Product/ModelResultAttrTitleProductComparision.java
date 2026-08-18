package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrTitleProductComparision {

    @SerializedName("category_attr_title_id")
    private int attrTitleId;
    @SerializedName("category_attr_title")
    private String attrTitle;
    @SerializedName("category_attr_title_notice")
    private String attrTitleNotice;
    @SerializedName("category_attr_values")
    private List<ModelResultAttrValueProductComparision> listValueAttr;

    public int getAttrTitleId() {
        return attrTitleId;
    }

    public void setAttrTitleId(int attrTitleId) {
        this.attrTitleId = attrTitleId;
    }

    public String getAttrTitle() {
        return attrTitle;
    }

    public void setAttrTitle(String attrTitle) {
        this.attrTitle = attrTitle;
    }

    public String getAttrTitleNotice() {
        return attrTitleNotice;
    }

    public void setAttrTitleNotice(String attrTitleNotice) {
        this.attrTitleNotice = attrTitleNotice;
    }

    public List<ModelResultAttrValueProductComparision> getListValueAttr() {
        return listValueAttr;
    }

    public void setListValueAttr(List<ModelResultAttrValueProductComparision> listValueAttr) {
        this.listValueAttr = listValueAttr;
    }
}
