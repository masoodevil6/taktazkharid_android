package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelItemSubmitParamComment {

    @SerializedName("id")
    private int paramId;
    @SerializedName("score")
    private int paramValue = 1;

    public int getParamId() {
        return paramId;
    }

    public void setParamId(int paramId) {
        this.paramId = paramId;
    }

    public int getParamValue() {
        return paramValue;
    }

    public void setParamValue(int paramValue) {
        this.paramValue = paramValue;
    }
}
