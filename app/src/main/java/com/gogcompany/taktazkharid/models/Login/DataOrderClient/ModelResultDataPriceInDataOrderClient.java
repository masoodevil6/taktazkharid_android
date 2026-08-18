package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultDataPriceInDataOrderClient {

    @SerializedName("num_in_basket")
    private int numInBasket;

    @SerializedName("total_product")
    private int totalProduct;
    @SerializedName("text_total_product")
    private String totalProductText;

    @SerializedName("total_product_off")
    private int totalProductOff;
    @SerializedName("text_total_product_off")
    private String totalProductOffText;

    @SerializedName("profit_from_buy")
    private int profitFormBuy;
    @SerializedName("text_profit_from_buy")
    private String profitFormBuyText;

    @SerializedName("total_post")
    private int totalPost;
    @SerializedName("text_total_post")
    private String totalPostText;

    @SerializedName("total_order")
    private int totalOrder;
    @SerializedName("text_total_order")
    private String totalOrderText;

    @SerializedName("total_order_off")
    private int totalOrderOff;
    @SerializedName("text_total_order_off")
    private String totalOrderOffText;

    @SerializedName("percent_off")
    private int percentOff;

    @SerializedName("user_price")
    private int userPrice;
    @SerializedName("text_user_price")
    private String userPriceText;

    @SerializedName("user_price_used")
    private int userPriceUsed;
    @SerializedName("text_user_price_used")
    private String userPriceUsedText;

    @SerializedName("totalPayment")
    private int totalPayment;
    @SerializedName("text_totalPayment")
    private String totalPaymentText;


    public int getNumInBasket() {
        return numInBasket;
    }

    public void setNumInBasket(int numInBasket) {
        this.numInBasket = numInBasket;
    }

    public int getTotalProduct() {
        return totalProduct;
    }

    public void setTotalProduct(int totalProduct) {
        this.totalProduct = totalProduct;
    }

    public String getTotalProductText() {
        return totalProductText;
    }

    public void setTotalProductText(String totalProductText) {
        this.totalProductText = totalProductText;
    }

    public int getTotalProductOff() {
        return totalProductOff;
    }

    public void setTotalProductOff(int totalProductOff) {
        this.totalProductOff = totalProductOff;
    }

    public String getTotalProductOffText() {
        return totalProductOffText;
    }

    public void setTotalProductOffText(String totalProductOffText) {
        this.totalProductOffText = totalProductOffText;
    }

    public int getProfitFormBuy() {
        return profitFormBuy;
    }

    public void setProfitFormBuy(int profitFormBuy) {
        this.profitFormBuy = profitFormBuy;
    }

    public String getProfitFormBuyText() {
        return profitFormBuyText;
    }

    public void setProfitFormBuyText(String profitFormBuyText) {
        this.profitFormBuyText = profitFormBuyText;
    }

    public int getTotalPost() {
        return totalPost;
    }

    public void setTotalPost(int totalPost) {
        this.totalPost = totalPost;
    }

    public String getTotalPostText() {
        return totalPostText;
    }

    public void setTotalPostText(String totalPostText) {
        this.totalPostText = totalPostText;
    }

    public int getTotalOrder() {
        return totalOrder;
    }

    public void setTotalOrder(int totalOrder) {
        this.totalOrder = totalOrder;
    }

    public String getTotalOrderText() {
        return totalOrderText;
    }

    public void setTotalOrderText(String totalOrderText) {
        this.totalOrderText = totalOrderText;
    }

    public int getTotalOrderOff() {
        return totalOrderOff;
    }

    public void setTotalOrderOff(int totalOrderOff) {
        this.totalOrderOff = totalOrderOff;
    }

    public String getTotalOrderOffText() {
        return totalOrderOffText;
    }

    public void setTotalOrderOffText(String totalOrderOffText) {
        this.totalOrderOffText = totalOrderOffText;
    }

    public int getPercentOff() {
        return percentOff;
    }

    public void setPercentOff(int percentOff) {
        this.percentOff = percentOff;
    }

    public int getUserPrice() {
        return userPrice;
    }

    public void setUserPrice(int userPrice) {
        this.userPrice = userPrice;
    }

    public String getUserPriceText() {
        return userPriceText;
    }

    public void setUserPriceText(String userPriceText) {
        this.userPriceText = userPriceText;
    }

    public int getUserPriceUsed() {
        return userPriceUsed;
    }

    public void setUserPriceUsed(int userPriceUsed) {
        this.userPriceUsed = userPriceUsed;
    }

    public String getUserPriceUsedText() {
        return userPriceUsedText;
    }

    public void setUserPriceUsedText(String userPriceUsedText) {
        this.userPriceUsedText = userPriceUsedText;
    }

    public int getTotalPayment() {
        return totalPayment;
    }

    public void setTotalPayment(int totalPayment) {
        this.totalPayment = totalPayment;
    }

    public String getTotalPaymentText() {
        return totalPaymentText;
    }

    public void setTotalPaymentText(String totalPaymentText) {
        this.totalPaymentText = totalPaymentText;
    }
}
