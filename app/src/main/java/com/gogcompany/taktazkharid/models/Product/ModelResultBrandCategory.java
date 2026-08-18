package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultBrandCategory {

    @SerializedName("category_id")
    private int BrandID;

    @SerializedName("category_title_fa")
    private String BrandTitle;

    @SerializedName("category_title_en")
    private String BrandTitleEn;

    public int getBrandID() {
        return BrandID;
    }

    public void setBrandID(int brandID) {
        BrandID = brandID;
    }

    public String getBrandTitle() {
        return BrandTitle;
    }

    public void setBrandTitle(String brandTitle) {
        BrandTitle = brandTitle;
    }

    public String getBrandTitleEn() {
        return BrandTitleEn;
    }

    public void setBrandTitleEn(String brandTitleEn) {
        BrandTitleEn = brandTitleEn;
    }
}
