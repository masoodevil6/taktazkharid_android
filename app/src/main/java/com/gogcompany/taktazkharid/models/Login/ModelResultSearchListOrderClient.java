package com.gogcompany.taktazkharid.models.Login;

import com.google.gson.annotations.SerializedName;

public class ModelResultSearchListOrderClient {

    @SerializedName("order_id")
    private int orderId;
    @SerializedName("order_time")
    private String orderTime;
    @SerializedName("order_res_num")
    private String orderResNum;
    @SerializedName("order_state_title")
    private String orderStateTitle;
    @SerializedName("text_total_price")
    private String orderTotalPrice;

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(String orderTime) {
        this.orderTime = orderTime;
    }

    public String getOrderResNum() {
        return orderResNum;
    }

    public void setOrderResNum(String orderResNum) {
        this.orderResNum = orderResNum;
    }

    public String getOrderStateTitle() {
        return orderStateTitle;
    }

    public void setOrderStateTitle(String orderStateTitle) {
        this.orderStateTitle = orderStateTitle;
    }

    public String getOrderTotalPrice() {
        return orderTotalPrice;
    }

    public void setOrderTotalPrice(String orderTotalPrice) {
        this.orderTotalPrice = orderTotalPrice;
    }
}
