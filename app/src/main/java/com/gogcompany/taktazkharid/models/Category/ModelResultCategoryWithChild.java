package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultCategoryWithChild {

    @SerializedName("category_id")
    private int categoryId;

    @SerializedName("category_title_fa")
    private String categoryTitleFa;

    @SerializedName("category_title_en")
    private String categoryTitleEn;

    @SerializedName("children")
    private List<ModelResultCategoryWithoutChild> categoryChildren;


    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryTitleFa() {
        return categoryTitleFa;
    }

    public void setCategoryTitleFa(String categoryTitleFa) {
        this.categoryTitleFa = categoryTitleFa;
    }

    public String getCategoryTitleEn() {
        return categoryTitleEn;
    }

    public void setCategoryTitleEn(String categoryTitleEn) {
        this.categoryTitleEn = categoryTitleEn;
    }

    public List<ModelResultCategoryWithoutChild> getCategoryChildren() {
        return categoryChildren;
    }

    public void setCategoryChildren(List<ModelResultCategoryWithoutChild> categoryChildren) {
        this.categoryChildren = categoryChildren;
    }
}
