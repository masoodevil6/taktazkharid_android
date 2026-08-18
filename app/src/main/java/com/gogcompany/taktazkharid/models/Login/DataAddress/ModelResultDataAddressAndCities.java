package com.gogcompany.taktazkharid.models.Login.DataAddress;

public class ModelResultDataAddressAndCities {

    private ModelResultCitiesAndCityParts dataCities;
    private ModelResultListAddressClient dataAddress;

    public ModelResultCitiesAndCityParts getDataCities() {
        return dataCities;
    }

    public void setDataCities(ModelResultCitiesAndCityParts dataCities) {
        this.dataCities = dataCities;
    }

    public ModelResultListAddressClient getDataAddress() {
        return dataAddress;
    }

    public void setDataAddress(ModelResultListAddressClient dataAddress) {
        this.dataAddress = dataAddress;
    }
}
