package com.gogcompany.taktazkharid.models.Product;

import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelListSliderProducts {

    @SerializedName("slider_show_id")
    private int sliderShowId;
    @SerializedName("slider_show_title")
    private String sliderShowTitle;

    List<ModelResultProductSearch> products;

    public int getSliderShowId() {
        return sliderShowId;
    }

    public void setSliderShowId(int sliderShowId) {
        this.sliderShowId = sliderShowId;
    }

    public String getSliderShowTitle() {
        return sliderShowTitle;
    }

    public void setSliderShowTitle(String sliderShowTitle) {
        this.sliderShowTitle = sliderShowTitle;
    }

    public List<ModelResultProductSearch> getProducts() {
        return products;
    }

    public void setProducts(List<ModelResultProductSearch> products) {
        this.products = products;
    }
}
