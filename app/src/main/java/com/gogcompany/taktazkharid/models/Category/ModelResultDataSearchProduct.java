package com.gogcompany.taktazkharid.models.Category;

import com.gogcompany.taktazkharid.publicCode.NavLayout.ModelItemNavs;

import java.util.List;

public class ModelResultDataSearchProduct {

    private List<ModelItemNavs> nav;
    private List<ModelResultBrandsSearchProducts> brands;
    private List<ModelResultColorsSearchProduct> colors;
    private List<ModelResultParentParamsSearchProduct> params;
    private ModelResultSearchListProduct listProduct;

    public List<ModelItemNavs> getNav() {
        return nav;
    }

    public void setNav(List<ModelItemNavs> nav) {
        this.nav = nav;
    }

    public List<ModelResultBrandsSearchProducts> getBrands() {
        return brands;
    }

    public void setBrands(List<ModelResultBrandsSearchProducts> brands) {
        this.brands = brands;
    }

    public List<ModelResultColorsSearchProduct> getColors() {
        return colors;
    }

    public void setColors(List<ModelResultColorsSearchProduct> colors) {
        this.colors = colors;
    }

    public List<ModelResultParentParamsSearchProduct> getParams() {
        return params;
    }

    public void setParams(List<ModelResultParentParamsSearchProduct> params) {
        this.params = params;
    }

    public ModelResultSearchListProduct getListProduct() {
        return listProduct;
    }

    public void setListProduct(ModelResultSearchListProduct listProduct) {
        this.listProduct = listProduct;
    }
}
