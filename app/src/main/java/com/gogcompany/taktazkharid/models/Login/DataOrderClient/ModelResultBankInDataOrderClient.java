package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultBankInDataOrderClient {

    @SerializedName("bank_id")
    private int bankId;
    @SerializedName("bank_name")
    private String bankName;
    @SerializedName("bank_active")
    private int bankActive;
    @SerializedName("bank_action_pay")
    private int bankActionPay;

    public int getBankId() {
        return bankId;
    }

    public void setBankId(int bankId) {
        this.bankId = bankId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public int getBankActive() {
        return bankActive;
    }

    public void setBankActive(int bankActive) {
        this.bankActive = bankActive;
    }

    public int getBankActionPay() {
        return bankActionPay;
    }

    public void setBankActionPay(int bankActionPay) {
        this.bankActionPay = bankActionPay;
    }
}
