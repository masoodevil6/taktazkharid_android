package com.gogcompany.taktazkharid.models.Login.DataOrderClient.PakageOrderClient;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultPackageInDataOrderClient {

    @SerializedName("order_package_id")
    private int orderPackageId;
    @SerializedName("order_package_name")
    private String orderPackageName;

    @SerializedName("order_package_day_post")
    private int orderPackageDayPost;
    @SerializedName("text_order_package_day_post")
    private String orderPackageDayPostText;

    @SerializedName("order_package_total_product")
    private int orderPackageTotalProduct;
    @SerializedName("text_order_package_total_product")
    private String orderPackageTotalProductText;

    @SerializedName("order_package_total_product_off")
    private int orderPackageTotalProductOff;
    @SerializedName("text_order_package_total_product_off")
    private String orderPackageTotalProductOffText;

    @SerializedName("order_package_total_post")
    private int orderPackageTotalPost;
    @SerializedName("text_order_package_total_post")
    private String orderPackageTotalPostText;

    @SerializedName("order_total_package")
    private int orderPackageTotal;
    @SerializedName("text_order_total_package")
    private String orderPackageTotalText;

    @SerializedName("time_post_id")
    private int timePostId;
    @SerializedName("time_post")
    private String timePost;

    private List<ModelResultBasketInPackageOrderClient> basket;

    public int getOrderPackageId() {
        return orderPackageId;
    }

    public void setOrderPackageId(int orderPackageId) {
        this.orderPackageId = orderPackageId;
    }

    public String getOrderPackageName() {
        return orderPackageName;
    }

    public void setOrderPackageName(String orderPackageName) {
        this.orderPackageName = orderPackageName;
    }

    public int getOrderPackageDayPost() {
        return orderPackageDayPost;
    }

    public void setOrderPackageDayPost(int orderPackageDayPost) {
        this.orderPackageDayPost = orderPackageDayPost;
    }

    public String getOrderPackageDayPostText() {
        return orderPackageDayPostText;
    }

    public void setOrderPackageDayPostText(String orderPackageDayPostText) {
        this.orderPackageDayPostText = orderPackageDayPostText;
    }

    public int getOrderPackageTotalProduct() {
        return orderPackageTotalProduct;
    }

    public void setOrderPackageTotalProduct(int orderPackageTotalProduct) {
        this.orderPackageTotalProduct = orderPackageTotalProduct;
    }

    public String getOrderPackageTotalProductText() {
        return orderPackageTotalProductText;
    }

    public void setOrderPackageTotalProductText(String orderPackageTotalProductText) {
        this.orderPackageTotalProductText = orderPackageTotalProductText;
    }

    public int getOrderPackageTotalProductOff() {
        return orderPackageTotalProductOff;
    }

    public void setOrderPackageTotalProductOff(int orderPackageTotalProductOff) {
        this.orderPackageTotalProductOff = orderPackageTotalProductOff;
    }

    public String getOrderPackageTotalProductOffText() {
        return orderPackageTotalProductOffText;
    }

    public void setOrderPackageTotalProductOffText(String orderPackageTotalProductOffText) {
        this.orderPackageTotalProductOffText = orderPackageTotalProductOffText;
    }

    public int getOrderPackageTotalPost() {
        return orderPackageTotalPost;
    }

    public void setOrderPackageTotalPost(int orderPackageTotalPost) {
        this.orderPackageTotalPost = orderPackageTotalPost;
    }

    public String getOrderPackageTotalPostText() {
        return orderPackageTotalPostText;
    }

    public void setOrderPackageTotalPostText(String orderPackageTotalPostText) {
        this.orderPackageTotalPostText = orderPackageTotalPostText;
    }

    public int getOrderPackageTotal() {
        return orderPackageTotal;
    }

    public void setOrderPackageTotal(int orderPackageTotal) {
        this.orderPackageTotal = orderPackageTotal;
    }

    public String getOrderPackageTotalText() {
        return orderPackageTotalText;
    }

    public void setOrderPackageTotalText(String orderPackageTotalText) {
        this.orderPackageTotalText = orderPackageTotalText;
    }

    public int getTimePostId() {
        return timePostId;
    }

    public void setTimePostId(int timePostId) {
        this.timePostId = timePostId;
    }

    public String getTimePost() {
        return timePost;
    }

    public void setTimePost(String timePost) {
        this.timePost = timePost;
    }

    public List<ModelResultBasketInPackageOrderClient> getBasket() {
        return basket;
    }

    public void setBasket(List<ModelResultBasketInPackageOrderClient> basket) {
        this.basket = basket;
    }
}
