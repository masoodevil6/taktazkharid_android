package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultAddToBasket {

    @SerializedName("total_num")
    private int num;
    private String errorAdd;
    private String errorLow;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getErrorAdd() {
        return errorAdd;
    }

    public void setErrorAdd(String errorAdd) {
        this.errorAdd = errorAdd;
    }

    public String getErrorLow() {
        return errorLow;
    }

    public void setErrorLow(String errorLow) {
        this.errorLow = errorLow;
    }
}
