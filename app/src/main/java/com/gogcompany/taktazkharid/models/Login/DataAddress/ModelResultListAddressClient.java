package com.gogcompany.taktazkharid.models.Login.DataAddress;

import com.google.gson.annotations.SerializedName;

public class ModelResultListAddressClient {

    @SerializedName("user_address_id")
    private int userAddressId = 0;
    @SerializedName("user_address_family")
    private String userAddressFamily;
    @SerializedName("user_address_phone")
    private String userAddressPhone;
    @SerializedName("user_code_post")
    private String userAddressCodePost;
    @SerializedName("user_address")
    private String userAddress;

    @SerializedName("city_id")
    private int cityId;
    @SerializedName("city_name")
    private String cityName;
    @SerializedName("city_active_post")
    private int cityActivePost;
    @SerializedName("city_code_phone")
    private String cityCodePhone;
    @SerializedName("latitude")
    private float cityLatitude;
    @SerializedName("longitude")
    private float cityLongitude;

    @SerializedName("city_part_id")
    private int clityPartId;
    @SerializedName("city_part_name")
    private String clityPartName;


    public int getUserAddressId() {
        return userAddressId;
    }

    public void setUserAddressId(int userAddressId) {
        this.userAddressId = userAddressId;
    }

    public String getUserAddressFamily() {
        return userAddressFamily;
    }

    public void setUserAddressFamily(String userAddressFamily) {
        this.userAddressFamily = userAddressFamily;
    }

    public String getUserAddressPhone() {
        return userAddressPhone;
    }

    public void setUserAddressPhone(String userAddressPhone) {
        this.userAddressPhone = userAddressPhone;
    }

    public String getUserAddressCodePost() {
        return userAddressCodePost;
    }

    public void setUserAddressCodePost(String userAddressCodePost) {
        this.userAddressCodePost = userAddressCodePost;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getCityActivePost() {
        return cityActivePost;
    }

    public void setCityActivePost(int cityActivePost) {
        this.cityActivePost = cityActivePost;
    }

    public String getCityCodePhone() {
        return cityCodePhone;
    }

    public void setCityCodePhone(String cityCodePhone) {
        this.cityCodePhone = cityCodePhone;
    }

    public float getCityLatitude() {
        return cityLatitude;
    }

    public void setCityLatitude(float cityLatitude) {
        this.cityLatitude = cityLatitude;
    }

    public float getCityLongitude() {
        return cityLongitude;
    }

    public void setCityLongitude(float cityLongitude) {
        this.cityLongitude = cityLongitude;
    }

    public int getClityPartId() {
        return clityPartId;
    }

    public void setClityPartId(int clityPartId) {
        this.clityPartId = clityPartId;
    }

    public String getClityPartName() {
        return clityPartName;
    }

    public void setClityPartName(String clityPartName) {
        this.clityPartName = clityPartName;
    }
}
