package com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct;

import com.google.gson.annotations.SerializedName;

public class ModelResultInfoPriceInProductsInListFavoriteProduct {

    @SerializedName("text_real_price")
    private String realPriceText;
    @SerializedName("text_off_price")
    private String offPriceText;
    @SerializedName("text_total_price")
    private String totalPriceText;
    @SerializedName("off_normal")
    private int offNormal;
    @SerializedName("off_spical")
    private int offSpical;

    public String getRealPriceText() {
        return realPriceText;
    }

    public void setRealPriceText(String realPriceText) {
        this.realPriceText = realPriceText;
    }

    public String getOffPriceText() {
        return offPriceText;
    }

    public void setOffPriceText(String offPriceText) {
        this.offPriceText = offPriceText;
    }

    public String getTotalPriceText() {
        return totalPriceText;
    }

    public void setTotalPriceText(String totalPriceText) {
        this.totalPriceText = totalPriceText;
    }

    public int getOffNormal() {
        return offNormal;
    }

    public void setOffNormal(int offNormal) {
        this.offNormal = offNormal;
    }

    public int getOffSpical() {
        return offSpical;
    }

    public void setOffSpical(int offSpical) {
        this.offSpical = offSpical;
    }
}
