package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultInfoPriceListProduct {

    @SerializedName("text_real_price")
    private String textRealPrice;
    @SerializedName("text_off_price")
    private String textOffPrice;
    @SerializedName("text_total_price")
    private String textTotalPrice;
    @SerializedName("off_normal")
    private String offNormal;
    @SerializedName("off_spical")
    private String offSpical;
    private int spical;


    public String getTextRealPrice() {
        return textRealPrice;
    }

    public void setTextRealPrice(String textRealPrice) {
        this.textRealPrice = textRealPrice;
    }

    public String getTextOffPrice() {
        return textOffPrice;
    }

    public void setTextOffPrice(String textOffPrice) {
        this.textOffPrice = textOffPrice;
    }

    public String getTextTotalPrice() {
        return textTotalPrice;
    }

    public void setTextTotalPrice(String textTotalPrice) {
        this.textTotalPrice = textTotalPrice;
    }

    public String getOffNormal() {
        return offNormal;
    }

    public void setOffNormal(String offNormal) {
        this.offNormal = offNormal;
    }

    public String getOffSpical() {
        return offSpical;
    }

    public void setOffSpical(String offSpical) {
        this.offSpical = offSpical;
    }

    public int getSpical() {
        return spical;
    }

    public void setSpical(int spical) {
        this.spical = spical;
    }
}
