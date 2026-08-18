package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultBankTransInDataOrderClient {

    @SerializedName("bank_trans_ref_num")
    private String bankTransRefNum;
    @SerializedName("bank_trans_amount")
    private String bankTransAmount;
    @SerializedName("bank_trans_time")
    private String bankTransTime;
    @SerializedName("bank_trans_title")
    private String bankTransTitle;
    @SerializedName("bank_trans_text")
    private String bankTransText;
    @SerializedName("bank_trans_num_message")
    private int bankTransNumMessage;
    @SerializedName("bank_trans_result")
    private int bankTransResult;

    public String getBankTransRefNum() {
        return bankTransRefNum;
    }

    public void setBankTransRefNum(String bankTransRefNum) {
        this.bankTransRefNum = bankTransRefNum;
    }

    public String getBankTransAmount() {
        return bankTransAmount;
    }

    public void setBankTransAmount(String bankTransAmount) {
        this.bankTransAmount = bankTransAmount;
    }

    public String getBankTransTime() {
        return bankTransTime;
    }

    public void setBankTransTime(String bankTransTime) {
        this.bankTransTime = bankTransTime;
    }

    public String getBankTransTitle() {
        return bankTransTitle;
    }

    public void setBankTransTitle(String bankTransTitle) {
        this.bankTransTitle = bankTransTitle;
    }

    public String getBankTransText() {
        return bankTransText;
    }

    public void setBankTransText(String bankTransText) {
        this.bankTransText = bankTransText;
    }

    public int getBankTransNumMessage() {
        return bankTransNumMessage;
    }

    public void setBankTransNumMessage(int bankTransNumMessage) {
        this.bankTransNumMessage = bankTransNumMessage;
    }

    public int getBankTransResult() {
        return bankTransResult;
    }

    public void setBankTransResult(int bankTransResult) {
        this.bankTransResult = bankTransResult;
    }
}
