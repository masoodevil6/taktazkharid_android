package com.gogcompany.taktazkharid.models.Login;

import com.google.gson.annotations.SerializedName;

public class ModelResultInfoProfileClient {

    @SerializedName("user_email")
    private String userEmail;
    @SerializedName("user_name")
    private String userName;
    @SerializedName("user_family")
    private String userFamily;
    @SerializedName("user_code_meli")
    private String userCodeMeli;
    @SerializedName("user_phone")
    private String userPhone;
    @SerializedName("news_active")
    private int userActive;
    @SerializedName("user_face")
    private int userFace;
    @SerializedName("user_date")
    private long userDate;
    @SerializedName("user_price")
    private String userPrice;

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserFamily() {
        return userFamily;
    }

    public void setUserFamily(String userFamily) {
        this.userFamily = userFamily;
    }

    public String getUserCodeMeli() {
        return userCodeMeli;
    }

    public void setUserCodeMeli(String userCodeMeli) {
        this.userCodeMeli = userCodeMeli;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    public int getUserActive() {
        return userActive;
    }

    public void setUserActive(int userActive) {
        this.userActive = userActive;
    }

    public int getUserFace() {
        return userFace;
    }

    public void setUserFace(int userFace) {
        this.userFace = userFace;
    }

    public long getUserDate() {
        return userDate;
    }

    public void setUserDate(long userDate) {
        this.userDate = userDate;
    }

    public String getUserPrice() {
        return userPrice;
    }

    public void setUserPrice(String userPrice) {
        this.userPrice = userPrice;
    }
}
