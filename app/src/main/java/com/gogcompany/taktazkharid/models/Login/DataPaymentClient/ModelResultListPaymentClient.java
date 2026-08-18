package com.gogcompany.taktazkharid.models.Login.DataPaymentClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultListPaymentClient {

    @SerializedName("bank_id")
    private int bankId;
    @SerializedName("bank_id_name")
    private String bankIdName;
    @SerializedName("bank_name")
    private String bankName;

    public int getBankId() {
        return bankId;
    }

    public void setBankId(int bankId) {
        this.bankId = bankId;
    }

    public String getBankIdName() {
        return bankIdName;
    }

    public void setBankIdName(String bankIdName) {
        this.bankIdName = bankIdName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
}
