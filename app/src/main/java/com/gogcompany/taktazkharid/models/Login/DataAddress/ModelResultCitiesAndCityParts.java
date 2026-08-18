package com.gogcompany.taktazkharid.models.Login.DataAddress;

import java.util.List;

public class ModelResultCitiesAndCityParts {

    private List<ModelResultCities> cities;
    private List<ModelResultCityParts> cityParts;

    public List<ModelResultCities> getCities() {
        return cities;
    }

    public void setCities(List<ModelResultCities> cities) {
        this.cities = cities;
    }

    public List<ModelResultCityParts> getCityParts() {
        return cityParts;
    }

    public void setCityParts(List<ModelResultCityParts> cityParts) {
        this.cityParts = cityParts;
    }
}
