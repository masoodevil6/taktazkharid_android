package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultPriceInfoProduct {

    @SerializedName("real_price")
    private int numRealPrice;
    @SerializedName("off_price")
    private int numOffPrice;
    @SerializedName("total_price")
    private int numTotalPrice;

    @SerializedName("text_real_price")
    private String stringRealPrice;
    @SerializedName("text_off_price")
    private String stringOffPrice;
    @SerializedName("text_total_price")
    private String stringTotalPrice;

    @SerializedName("spical")
    private int spical;
    @SerializedName("off_normal")
    private String offNormal;
    @SerializedName("off_spical")
    private String offSpical;

    private long timer;

    public int getNumRealPrice() {
        return numRealPrice;
    }

    public void setNumRealPrice(int numRealPrice) {
        this.numRealPrice = numRealPrice;
    }

    public int getNumOffPrice() {
        return numOffPrice;
    }

    public void setNumOffPrice(int numOffPrice) {
        this.numOffPrice = numOffPrice;
    }

    public int getNumTotalPrice() {
        return numTotalPrice;
    }

    public void setNumTotalPrice(int numTotalPrice) {
        this.numTotalPrice = numTotalPrice;
    }

    public String getStringRealPrice() {
        return stringRealPrice;
    }

    public void setStringRealPrice(String stringRealPrice) {
        this.stringRealPrice = stringRealPrice;
    }

    public String getStringOffPrice() {
        return stringOffPrice;
    }

    public void setStringOffPrice(String stringOffPrice) {
        this.stringOffPrice = stringOffPrice;
    }

    public String getStringTotalPrice() {
        return stringTotalPrice;
    }

    public void setStringTotalPrice(String stringTotalPrice) {
        this.stringTotalPrice = stringTotalPrice;
    }

    public int getSpical() {
        return spical;
    }

    public void setSpical(int spical) {
        this.spical = spical;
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

    public long getTimer() {
        return timer;
    }

    public void setTimer(long timer) {
        this.timer = timer;
    }
}
