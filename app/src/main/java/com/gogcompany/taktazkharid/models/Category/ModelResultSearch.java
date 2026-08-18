package com.gogcompany.taktazkharid.models.Category;

import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultSearch {

    @SerializedName("product")
    List<ModelResultProductSearch> listProduct;

    @SerializedName("brand")
    List<ModelResultBrandSearchProduct> listBrand;

    @SerializedName("category")
    List<ModelResultCategorySearch> ListCategory;

    public List<ModelResultProductSearch> getListProduct() {
        return listProduct;
    }

    public void setListProduct(List<ModelResultProductSearch> listProduct) {
        this.listProduct = listProduct;
    }

    public List<ModelResultBrandSearchProduct> getListBrand() {
        return listBrand;
    }

    public void setListBrand(List<ModelResultBrandSearchProduct> listBrand) {
        this.listBrand = listBrand;
    }

    public List<ModelResultCategorySearch> getListCategory() {
        return ListCategory;
    }
    public void setListCategory(List<ModelResultCategorySearch> listCategory) {
        ListCategory = listCategory;
    }
}
