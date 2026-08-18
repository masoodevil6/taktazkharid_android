package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.google.gson.annotations.SerializedName;

public class ModelResultAddressInDataOrderClient {

    @SerializedName("order_address_id")
    private int orderAddressId;
    @SerializedName("order_address_family")
    private String orderAddressFamily;
    @SerializedName("order_address_phone")
    private String orderAddressPhone;
    @SerializedName("city_id")
    private int cityId;
    @SerializedName("latitude")
    private float latitude;
    @SerializedName("longitude")
    private float longitude;
    @SerializedName("city_name")
    private String cityName;
    @SerializedName("city_part_id")
    private int cityPartId;
    @SerializedName("city_part_name")
    private String cityPartName;
    @SerializedName("order_code_post")
    private String cityCodePost;
    @SerializedName("order_address")
    private String orderAddress;
    @SerializedName("order_address_type")
    private int orderAddressType;
    @SerializedName("order_address_type_title")
    private String orderAddressTypeTitle;


    public int getOrderAddressId() {
        return orderAddressId;
    }

    public void setOrderAddressId(int orderAddressId) {
        this.orderAddressId = orderAddressId;
    }

    public String getOrderAddressFamily() {
        return orderAddressFamily;
    }

    public void setOrderAddressFamily(String orderAddressFamily) {
        this.orderAddressFamily = orderAddressFamily;
    }

    public String getOrderAddressPhone() {
        return orderAddressPhone;
    }

    public void setOrderAddressPhone(String orderAddressPhone) {
        this.orderAddressPhone = orderAddressPhone;
    }

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getCityPartId() {
        return cityPartId;
    }

    public void setCityPartId(int cityPartId) {
        this.cityPartId = cityPartId;
    }

    public String getCityPartName() {
        return cityPartName;
    }

    public void setCityPartName(String cityPartName) {
        this.cityPartName = cityPartName;
    }

    public String getCityCodePost() {
        return cityCodePost;
    }

    public void setCityCodePost(String cityCodePost) {
        this.cityCodePost = cityCodePost;
    }

    public String getOrderAddress() {
        return orderAddress;
    }

    public void setOrderAddress(String orderAddress) {
        this.orderAddress = orderAddress;
    }

    public int getOrderAddressType() {
        return orderAddressType;
    }

    public void setOrderAddressType(int orderAddressType) {
        this.orderAddressType = orderAddressType;
    }

    public String getOrderAddressTypeTitle() {
        return orderAddressTypeTitle;
    }

    public void setOrderAddressTypeTitle(String orderAddressTypeTitle) {
        this.orderAddressTypeTitle = orderAddressTypeTitle;
    }
}
