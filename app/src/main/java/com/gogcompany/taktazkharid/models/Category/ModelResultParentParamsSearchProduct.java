package com.gogcompany.taktazkharid.models.Category;

import com.gogcompany.taktazkharid.models.Category.ModelResultValueParamsSearchProduct;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultParentParamsSearchProduct {
    @SerializedName("category_attr_title_id")
    private int attrParentId;
    @SerializedName("category_attr_title")
    private String attrParentTitle;
    @SerializedName("category_attr_values")
    private List<ModelResultValueParamsSearchProduct> valuesParams;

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

    public List<ModelResultValueParamsSearchProduct> getValuesParams() {
        return valuesParams;
    }

    public void setValuesParams(List<ModelResultValueParamsSearchProduct> valuesParams) {
        this.valuesParams = valuesParams;
    }
}
