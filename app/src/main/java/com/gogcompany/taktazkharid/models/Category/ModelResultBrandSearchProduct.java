package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultBrandSearchProduct {

    @SerializedName("id")
    private int brandId;

    @SerializedName("title")
    private String brandTitleFa;

    @SerializedName("title_en")
    private String brandTitleEn;

    @SerializedName("parent")
    private ModelResultCategoryBrandSearch categoryBrand;

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getBrandTitleFa() {
        return brandTitleFa;
    }

    public void setBrandTitleFa(String brandTitleFa) {
        this.brandTitleFa = brandTitleFa;
    }

    public String getBrandTitleEn() {
        return brandTitleEn;
    }

    public void setBrandTitleEn(String brandTitleEn) {
        this.brandTitleEn = brandTitleEn;
    }

    public ModelResultCategoryBrandSearch getCategoryBrand() {
        return categoryBrand;
    }

    public void setCategoryBrand(ModelResultCategoryBrandSearch categoryBrand) {
        this.categoryBrand = categoryBrand;
    }

    public class ModelResultCategoryBrandSearch {

        @SerializedName("title")
        private String categoryTitleFa;

        @SerializedName("title_en")
        private String categoryTitleEn;

        @SerializedName("id")
        private int categoryTitleId;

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

        public int getCategoryTitleId() {
            return categoryTitleId;
        }

        public void setCategoryTitleId(int categoryTitleId) {
            this.categoryTitleId = categoryTitleId;
        }
    }

}
