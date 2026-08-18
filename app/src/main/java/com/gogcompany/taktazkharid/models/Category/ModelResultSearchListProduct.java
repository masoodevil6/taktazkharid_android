package com.gogcompany.taktazkharid.models.Category;

import java.util.List;

public class ModelResultSearchListProduct {

    private List<ModelResultListProduct> products;
    private int numProducts;

    public List<ModelResultListProduct> getProducts() {
        return products;
    }

    public void setProducts(List<ModelResultListProduct> products) {
        this.products = products;
    }

    public int getNumProducts() {
        return numProducts;
    }

    public void setNumProducts(int numProducts) {
        this.numProducts = numProducts;
    }
}
