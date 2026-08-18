package com.gogcompany.taktazkharid.models.Basket;

import com.google.gson.annotations.SerializedName;

public class ModelResultGetInfoPriceBasket {

    @SerializedName("num_in_basket")
    private int numInBasket;
    @SerializedName("text_total_product")
    private String totalProduct;
    @SerializedName("text_profit_from_buy")
    private String totalOff;
    @SerializedName("text_total_order_off")
    private String totalOrder;


    public int getNumInBasket() {
        return numInBasket;
    }

    public void setNumInBasket(int numInBasket) {
        this.numInBasket = numInBasket;
    }

    public String getTotalProduct() {
        return totalProduct;
    }

    public void setTotalProduct(String totalProduct) {
        this.totalProduct = totalProduct;
    }

    public String getTotalOff() {
        return totalOff;
    }

    public void setTotalOff(String totalOff) {
        this.totalOff = totalOff;
    }

    public String getTotalOrder() {
        return totalOrder;
    }

    public void setTotalOrder(String totalOrder) {
        this.totalOrder = totalOrder;
    }
}
