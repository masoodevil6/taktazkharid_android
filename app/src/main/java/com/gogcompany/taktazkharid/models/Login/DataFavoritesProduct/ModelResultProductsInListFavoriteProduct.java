package com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct;

import com.google.gson.annotations.SerializedName;

public class ModelResultProductsInListFavoriteProduct {

    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_en")
    private String productNameEn;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("info_price")
    private ModelResultInfoPriceInProductsInListFavoriteProduct infoPrice;


    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductNameEn() {
        return productNameEn;
    }

    public void setProductNameEn(String productNameEn) {
        this.productNameEn = productNameEn;
    }

    public String getProductNameFa() {
        return productNameFa;
    }

    public void setProductNameFa(String productNameFa) {
        this.productNameFa = productNameFa;
    }

    public ModelResultInfoPriceInProductsInListFavoriteProduct getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultInfoPriceInProductsInListFavoriteProduct infoPrice) {
        this.infoPrice = infoPrice;
    }
}
