package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultTypePayInDataOrderClient {

    @SerializedName("type_pay_id")
    private int typePayId;
    @SerializedName("type_pay_name")
    private String typePayName;
    @SerializedName("type_pay_value")
    private String typePayValue;
    @SerializedName("type_pay_active")
    private int typePayActive;
    @SerializedName("type_pay_bank")
    private int typePayBank;

    public int getTypePayId() {
        return typePayId;
    }

    public void setTypePayId(int typePayId) {
        this.typePayId = typePayId;
    }

    public String getTypePayName() {
        return typePayName;
    }

    public void setTypePayName(String typePayName) {
        this.typePayName = typePayName;
    }

    public String getTypePayValue() {
        return typePayValue;
    }

    public void setTypePayValue(String typePayValue) {
        this.typePayValue = typePayValue;
    }

    public int getTypePayActive() {
        return typePayActive;
    }

    public void setTypePayActive(int typePayActive) {
        this.typePayActive = typePayActive;
    }

    public int getTypePayBank() {
        return typePayBank;
    }

    public void setTypePayBank(int typePayBank) {
        this.typePayBank = typePayBank;
    }
}
