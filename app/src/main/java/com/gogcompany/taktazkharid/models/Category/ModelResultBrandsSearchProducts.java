package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultBrandsSearchProducts {

    @SerializedName("category_id")
    private int BrandId;
    @SerializedName("category_title_fa")
    private String BrandTitleFa;
    @SerializedName("category_title_en")
    private String BrandTitleEn;
    @SerializedName("category_parent")
    private int categoryParentId;

    public int getBrandId() {
        return BrandId;
    }

    public void setBrandId(int brandId) {
        BrandId = brandId;
    }

    public String getBrandTitleFa() {
        return BrandTitleFa;
    }

    public void setBrandTitleFa(String brandTitleFa) {
        BrandTitleFa = brandTitleFa;
    }

    public String getBrandTitleEn() {
        return BrandTitleEn;
    }

    public void setBrandTitleEn(String brandTitleEn) {
        BrandTitleEn = brandTitleEn;
    }

    public int getCategoryParentId() {
        return categoryParentId;
    }

    public void setCategoryParentId(int categoryParentId) {
        this.categoryParentId = categoryParentId;
    }
}
