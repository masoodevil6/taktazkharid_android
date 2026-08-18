package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultCategorySearch {

    @SerializedName("id")
    private int CategoryId;

    @SerializedName("title")
    private String CategoryTitleFa;

    @SerializedName("title_en")
    private String CategoryTitleEn;

    @SerializedName("step")
    private int CategoryStep;

    @SerializedName("parent")
    private ModelResultParentCategorySearch parentCategory;

    public int getCategoryId() {
        return CategoryId;
    }

    public void setCategoryId(int categoryId) {
        CategoryId = categoryId;
    }

    public String getCategoryTitleFa() {
        return CategoryTitleFa;
    }

    public void setCategoryTitleFa(String categoryTitleFa) {
        CategoryTitleFa = categoryTitleFa;
    }

    public String getCategoryTitleEn() {
        return CategoryTitleEn;
    }

    public void setCategoryTitleEn(String categoryTitleEn) {
        CategoryTitleEn = categoryTitleEn;
    }

    public int getCategoryStep() {
        return CategoryStep;
    }

    public void setCategoryStep(int categoryStep) {
        CategoryStep = categoryStep;
    }

    public ModelResultParentCategorySearch getParentCategory() {
        return parentCategory;
    }

    public void setParentCategory(ModelResultParentCategorySearch parentCategory) {
        this.parentCategory = parentCategory;
    }

    public class ModelResultParentCategorySearch{

        @SerializedName("title")
        private String parentCategoryTitleFa;

        @SerializedName("title_en")
        private String parentCategoryTitleEn;

        @SerializedName("id")
        private int parentCategoryTitleId;

        public String getParentCategoryTitleFa() {
            return parentCategoryTitleFa;
        }

        public void setParentCategoryTitleFa(String parentCategoryTitleFa) {
            this.parentCategoryTitleFa = parentCategoryTitleFa;
        }

        public String getParentCategoryTitleEn() {
            return parentCategoryTitleEn;
        }

        public void setParentCategoryTitleEn(String parentCategoryTitleEn) {
            this.parentCategoryTitleEn = parentCategoryTitleEn;
        }

        public int getParentCategoryTitleId() {
            return parentCategoryTitleId;
        }

        public void setParentCategoryTitleId(int parentCategoryTitleId) {
            this.parentCategoryTitleId = parentCategoryTitleId;
        }
    }
}
