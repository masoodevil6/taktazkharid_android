package com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct;

import java.util.List;

public class ModelResultListProductInListFavoriteProduct {

    private int categoryId;
    private List<ModelResultProductsInListFavoriteProduct> products;

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public List<ModelResultProductsInListFavoriteProduct> getProducts() {
        return products;
    }

    public void setProducts(List<ModelResultProductsInListFavoriteProduct> products) {
        this.products = products;
    }
}
