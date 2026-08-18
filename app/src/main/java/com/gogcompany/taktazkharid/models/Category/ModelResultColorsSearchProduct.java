package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

public class ModelResultColorsSearchProduct {
    @SerializedName("color_id")
    private int colorId;
    @SerializedName("color_name")
    private String colorTitleFa;
    @SerializedName("color_hex")
    private String colorHex;
    @SerializedName("color_name_en")
    private String colorTitleEn;

    public int getColorId() {
        return colorId;
    }

    public void setColorId(int colorId) {
        this.colorId = colorId;
    }

    public String getColorTitleFa() {
        return colorTitleFa;
    }

    public void setColorTitleFa(String colorTitleFa) {
        this.colorTitleFa = colorTitleFa;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public String getColorTitleEn() {
        return colorTitleEn;
    }

    public void setColorTitleEn(String colorTitleEn) {
        this.colorTitleEn = colorTitleEn;
    }
}
