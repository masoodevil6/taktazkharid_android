package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultOrderInDataOrderClient {

    @SerializedName("order_id")
    private int orderId;
    @SerializedName("code_off_text")
    private String orderOffText;
    @SerializedName("order_off")
    private int orderOff;
    @SerializedName("order_res_num")
    private String orderResNum;
    @SerializedName("order_ref_num")
    private String orderRefNum;
    @SerializedName("order_time")
    private String orderTime;
    @SerializedName("user_id")
    private int userId;
    @SerializedName("user_price")
    private int userPrice;
    @SerializedName("order_state_peymant")
    private int orderStatePayment;
    @SerializedName("exist_pay_location")
    private int existPayLocation;



    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getOrderOffText() {
        return orderOffText;
    }

    public void setOrderOffText(String orderOffText) {
        this.orderOffText = orderOffText;
    }

    public int getOrderOff() {
        return orderOff;
    }

    public void setOrderOff(int orderOff) {
        this.orderOff = orderOff;
    }

    public String getOrderResNum() {
        return orderResNum;
    }

    public void setOrderResNum(String orderResNum) {
        this.orderResNum = orderResNum;
    }

    public String getOrderRefNum() {
        return orderRefNum;
    }

    public void setOrderRefNum(String orderRefNum) {
        this.orderRefNum = orderRefNum;
    }

    public String getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(String orderTime) {
        this.orderTime = orderTime;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getUserPrice() {
        return userPrice;
    }

    public void setUserPrice(int userPrice) {
        this.userPrice = userPrice;
    }

    public int getOrderStatePayment() {
        return orderStatePayment;
    }

    public void setOrderStatePayment(int orderStatePayment) {
        this.orderStatePayment = orderStatePayment;
    }

    public int getExistPayLocation() {
        return existPayLocation;
    }

    public void setExistPayLocation(int existPayLocation) {
        this.existPayLocation = existPayLocation;
    }


}
