package com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct;

import java.util.List;

public class ModelResultListFavoriteProduct {

    private List<ModelResultCategoriesInListFavoriteProduct> categories;
    private List<ModelResultListProductInListFavoriteProduct> listProducts;

    public List<ModelResultCategoriesInListFavoriteProduct> getCategories() {
        return categories;
    }

    public void setCategories(List<ModelResultCategoriesInListFavoriteProduct> categories) {
        this.categories = categories;
    }

    public List<ModelResultListProductInListFavoriteProduct> getListProducts() {
        return listProducts;
    }

    public void setListProducts(List<ModelResultListProductInListFavoriteProduct> listProducts) {
        this.listProducts = listProducts;
    }
}
