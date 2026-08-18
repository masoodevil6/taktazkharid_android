package com.gogcompany.taktazkharid.models.Category;

import com.gogcompany.taktazkharid.publicCode.NavLayout.ModelItemNavs;
import com.gogcompany.taktazkharid.models.Product.ModelListSliderProducts;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultCategory {

    private List<ModelResultCategoryWithChild> categories;
    @SerializedName("nav")
    private List<ModelItemNavs> listNav;

    private List<ModelListSliderProducts> sliderProduct;

    public List<ModelResultCategoryWithChild> getCategories() {
        return categories;
    }

    public void setCategories(List<ModelResultCategoryWithChild> categories) {
        this.categories = categories;
    }

    public List<ModelItemNavs> getListNav() {
        return listNav;
    }

    public void setListNav(List<ModelItemNavs> listNav) {
        this.listNav = listNav;
    }

    public List<ModelListSliderProducts> getSliderProduct() {
        return sliderProduct;
    }

    public void setSliderProduct(List<ModelListSliderProducts> sliderProduct) {
        this.sliderProduct = sliderProduct;
    }
}
