package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultOrderStateInDataOrderClient {

    @SerializedName("order_state_id")
    private int orderStateId;
    @SerializedName("order_state_title")
    private String orderStateTitle;

    public int getOrderStateId() {
        return orderStateId;
    }

    public void setOrderStateId(int orderStateId) {
        this.orderStateId = orderStateId;
    }

    public String getOrderStateTitle() {
        return orderStateTitle;
    }

    public void setOrderStateTitle(String orderStateTitle) {
        this.orderStateTitle = orderStateTitle;
    }
}
