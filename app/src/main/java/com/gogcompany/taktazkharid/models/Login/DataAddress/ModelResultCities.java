package com.gogcompany.taktazkharid.models.Login.DataAddress;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultCities {

    @SerializedName("city_id")
    private int cityId;
    @SerializedName("city_name")
    private String cityName;
    @SerializedName("city_code_phone")
    private String cityCodePhone;
    @SerializedName("city_active_post")
    private int cityActivePost;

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


    public String getCityCodePhone() {
        return cityCodePhone;
    }

    public void setCityCodePhone(String cityCodePhone) {
        this.cityCodePhone = cityCodePhone;
    }



    public int getCityActivePost() {
        return cityActivePost;
    }

    public void setCityActivePost(int cityActivePost) {
        this.cityActivePost = cityActivePost;
    }


}
