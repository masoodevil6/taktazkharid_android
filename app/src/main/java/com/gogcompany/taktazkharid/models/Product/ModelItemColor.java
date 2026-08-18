package com.gogcompany.taktazkharid.models.Product;

import android.widget.FrameLayout;

public class ModelItemColor {

    private FrameLayout itemColor;
    private int colorId;
    private String hexColor;
    private String titleColor;

    public int getColorId() {
        return colorId;
    }

    public void setColorId(int colorId) {
        this.colorId = colorId;
    }

    public FrameLayout getItemColor() {
        return itemColor;
    }

    public void setItemColor(FrameLayout itemColor) {
        this.itemColor = itemColor;
    }

    public String getHexColor() {
        return hexColor;
    }

    public void setHexColor(String hexColor) {
        this.hexColor = hexColor;
    }

    public String getTitleColor() {
        return titleColor;
    }

    public void setTitleColor(String titleColor) {
        this.titleColor = titleColor;
    }
}
