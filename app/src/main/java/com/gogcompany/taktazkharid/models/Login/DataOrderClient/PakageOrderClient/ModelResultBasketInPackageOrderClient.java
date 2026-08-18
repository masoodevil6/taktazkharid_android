package com.gogcompany.taktazkharid.models.Login.DataOrderClient.PakageOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultBasketInPackageOrderClient {

    @SerializedName("order_basket_id")
    private int orderBasketId;
    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;
    @SerializedName("color_id")
    private String colorId;
    @SerializedName("color_name")
    private String colorName;
    @SerializedName("color_name_en")
    private String colorNameEn;
    @SerializedName("color_hex")
    private String colorNameHex;
    @SerializedName("basket_num")
    private int basketNum;

    @SerializedName("product_price")
    private int productPrice;
    @SerializedName("text_product_price")
    private String productPriceText;

    @SerializedName("product_off")
    private int productOff;
    @SerializedName("text_product_off")
    private String productOffText;

    @SerializedName("total_product_price")
    private int productTotalPrice;
    @SerializedName("text_total_product_price")
    private String productTotalPriceText;

    @SerializedName("total_product_off")
    private int productTotalOff;
    @SerializedName("text_total_product_off")
    private String productTotalOffText;

    @SerializedName("product_pay_location")
    private int productPayLocation;

    public int getOrderBasketId() {
        return orderBasketId;
    }

    public void setOrderBasketId(int orderBasketId) {
        this.orderBasketId = orderBasketId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductNameFa() {
        return productNameFa;
    }

    public void setProductNameFa(String productNameFa) {
        this.productNameFa = productNameFa;
    }

    public String getProductNameEn() {
        return productNameEn;
    }

    public void setProductNameEn(String productNameEn) {
        this.productNameEn = productNameEn;
    }

    public String getColorId() {
        return colorId;
    }

    public void setColorId(String colorId) {
        this.colorId = colorId;
    }

    public String getColorName() {
        return colorName;
    }

    public void setColorName(String colorName) {
        this.colorName = colorName;
    }

    public String getColorNameEn() {
        return colorNameEn;
    }

    public void setColorNameEn(String colorNameEn) {
        this.colorNameEn = colorNameEn;
    }

    public String getColorNameHex() {
        return colorNameHex;
    }

    public void setColorNameHex(String colorNameHex) {
        this.colorNameHex = colorNameHex;
    }

    public int getBasketNum() {
        return basketNum;
    }

    public void setBasketNum(int basketNum) {
        this.basketNum = basketNum;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductPriceText() {
        return productPriceText;
    }

    public void setProductPriceText(String productPriceText) {
        this.productPriceText = productPriceText;
    }

    public int getProductOff() {
        return productOff;
    }

    public void setProductOff(int productOff) {
        this.productOff = productOff;
    }

    public String getProductOffText() {
        return productOffText;
    }

    public void setProductOffText(String productOffText) {
        this.productOffText = productOffText;
    }

    public int getProductTotalPrice() {
        return productTotalPrice;
    }

    public void setProductTotalPrice(int productTotalPrice) {
        this.productTotalPrice = productTotalPrice;
    }

    public String getProductTotalPriceText() {
        return productTotalPriceText;
    }

    public void setProductTotalPriceText(String productTotalPriceText) {
        this.productTotalPriceText = productTotalPriceText;
    }

    public int getProductTotalOff() {
        return productTotalOff;
    }

    public void setProductTotalOff(int productTotalOff) {
        this.productTotalOff = productTotalOff;
    }

    public String getProductTotalOffText() {
        return productTotalOffText;
    }

    public void setProductTotalOffText(String productTotalOffText) {
        this.productTotalOffText = productTotalOffText;
    }

    public int getProductPayLocation() {
        return productPayLocation;
    }

    public void setProductPayLocation(int productPayLocation) {
        this.productPayLocation = productPayLocation;
    }
}
