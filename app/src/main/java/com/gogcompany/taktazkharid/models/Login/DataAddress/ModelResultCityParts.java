package com.gogcompany.taktazkharid.models.Login.DataAddress;

import com.google.gson.annotations.SerializedName;

public class ModelResultCityParts {

    @SerializedName("city_part_id")
    private int cityPartId;
    @SerializedName("city_part_name")
    private String cityPartName;
    @SerializedName("city_id")
    private int cityId;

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

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }
}
