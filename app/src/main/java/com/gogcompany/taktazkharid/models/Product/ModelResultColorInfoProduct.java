package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultColorInfoProduct {

    @SerializedName("color_id")
    private int colorId;
    @SerializedName("color_name")
    private String colorNameFa;
    @SerializedName("color_name_en")
    private String colorNameEn;
    @SerializedName("color_hex")
    private String colorHex;
    @SerializedName("product_color_exist")
    private String colorNumExist;

    public int getColorId() {
        return colorId;
    }

    public void setColorId(int colorId) {
        this.colorId = colorId;
    }

    public String getColorNameFa() {
        return colorNameFa;
    }

    public void setColorNameFa(String colorNameFa) {
        this.colorNameFa = colorNameFa;
    }

    public String getColorNameEn() {
        return colorNameEn;
    }

    public void setColorNameEn(String colorNameEn) {
        this.colorNameEn = colorNameEn;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public String getColorNumExist() {
        return colorNumExist;
    }

    public void setColorNumExist(String colorNumExist) {
        this.colorNumExist = colorNumExist;
    }
}
