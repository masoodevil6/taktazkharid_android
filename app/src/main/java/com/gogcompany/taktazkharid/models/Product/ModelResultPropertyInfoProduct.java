package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultPropertyInfoProduct {

    @SerializedName("product_properties_id")
    private int propertyId;
    @SerializedName("product_properties")
    private String propertyTitle;

    public int getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    public String getPropertyTitle() {
        return propertyTitle;
    }

    public void setPropertyTitle(String propertyTitle) {
        this.propertyTitle = propertyTitle;
    }
}
