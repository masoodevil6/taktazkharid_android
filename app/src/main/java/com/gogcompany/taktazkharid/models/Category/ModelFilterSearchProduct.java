package com.gogcompany.taktazkharid.models.Category;

import java.util.ArrayList;
import java.util.List;

public class ModelFilterSearchProduct {

    private List<ModelListBrandSelected> listBrandsSelected = new ArrayList<>();
    private List<ModelListColorSelected> listColorsSelected = new ArrayList<>();
    private List<ModelListOtherFilterSelected> listOtherFiltersSelected = new ArrayList<>();
    private int minPrice = 0;
    private int maxPrice = 0;
    private int sortFilter = 0;
    private Boolean existProduct = false;
    private String searchProduct = "";
    private int page = 1;

    public List<ModelListBrandSelected> getListBrandsSelected() {
        return listBrandsSelected;
    }

    public void setListBrandsSelected(List<ModelListBrandSelected> listBrandsSelected) {
        this.listBrandsSelected = listBrandsSelected;
    }

    public List<ModelListColorSelected> getListColorsSelected() {
        return listColorsSelected;
    }

    public void setListColorsSelected(List<ModelListColorSelected> listColorsSelected) {
        this.listColorsSelected = listColorsSelected;
    }

    public List<ModelListOtherFilterSelected> getListOtherFiltersSelected() {
        return listOtherFiltersSelected;
    }

    public void setListOtherFiltersSelected(List<ModelListOtherFilterSelected> listOtherFiltersSelected) {
        this.listOtherFiltersSelected = listOtherFiltersSelected;
    }

    public int getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(int minPrice) {
        this.minPrice = minPrice;
    }

    public int getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(int maxPrice) {
        this.maxPrice = maxPrice;
    }

    public int getSortFilter() {
        return sortFilter;
    }

    public void setSortFilter(int sortFilter) {
        this.sortFilter = sortFilter;
    }

    public Boolean getExistProduct() {
        return existProduct;
    }

    public void setExistProduct(Boolean existProduct) {
        this.existProduct = existProduct;
    }

    public String getSearchProduct() {
        return searchProduct;
    }

    public void setSearchProduct(String searchProduct) {
        this.searchProduct = searchProduct;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }
}
