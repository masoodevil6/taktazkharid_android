package com.gogcompany.taktazkharid.models.Product;

import com.gogcompany.taktazkharid.publicCode.NavLayout.ModelItemNavs;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultAttrProductComparision {

    private List<ModelItemNavs> nav;
    @SerializedName("products")
    private List<ModelListProductComparisonSelected> listProducts;
    @SerializedName("property")
    private List<ModelResultAttrParentProductComparision> listParentAttr;

    public List<ModelItemNavs> getNav() {
        return nav;
    }

    public void setNav(List<ModelItemNavs> nav) {
        this.nav = nav;
    }

    public List<ModelListProductComparisonSelected> getListProducts() {
        return listProducts;
    }

    public void setListProducts(List<ModelListProductComparisonSelected> listProducts) {
        this.listProducts = listProducts;
    }

    public List<ModelResultAttrParentProductComparision> getListParentAttr() {
        return listParentAttr;
    }

    public void setListParentAttr(List<ModelResultAttrParentProductComparision> listParentAttr) {
        this.listParentAttr = listParentAttr;
    }
}
