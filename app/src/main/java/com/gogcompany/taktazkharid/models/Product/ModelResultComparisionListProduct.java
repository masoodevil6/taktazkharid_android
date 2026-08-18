package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultComparisionListProduct {

    @SerializedName("brands")
    List<ModelResultBrandCategory> listBrands;

    @SerializedName("products")
    List<ModelResultProductSearch> listProducts;

    public List<ModelResultBrandCategory> getListBrands() {
        return listBrands;
    }

    public void setListBrands(List<ModelResultBrandCategory> listBrands) {
        this.listBrands = listBrands;
    }

    public List<ModelResultProductSearch> getListProducts() {
        return listProducts;
    }

    public void setListProducts(List<ModelResultProductSearch> listProducts) {
        this.listProducts = listProducts;
    }
}
