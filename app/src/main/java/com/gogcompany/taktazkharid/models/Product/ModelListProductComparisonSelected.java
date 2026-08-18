package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelListProductComparisonSelected {

    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;
    @SerializedName("category_parent")
    private int categoryParentId;
    @SerializedName("info_price")
    private ModelResultPriceInfoProduct infoPrice;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductNameFa() {
        return productNameFa;
    }

    public void setProductNameFa(String productNameFa) {
        this.productNameFa = productNameFa;
    }

    public String getProductNameEn() {
        return productNameEn;
    }

    public void setProductNameEn(String productNameEn) {
        this.productNameEn = productNameEn;
    }

    public int getCategoryParentId() {
        return categoryParentId;
    }

    public void setCategoryParentId(int categoryParentId) {
        this.categoryParentId = categoryParentId;
    }

    public ModelResultPriceInfoProduct getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultPriceInfoProduct infoPrice) {
        this.infoPrice = infoPrice;
    }
}
