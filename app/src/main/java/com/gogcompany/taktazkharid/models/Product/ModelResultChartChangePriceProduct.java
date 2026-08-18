package com.gogcompany.taktazkharid.models.Product;

import java.util.List;

public class ModelResultChartChangePriceProduct {

    private List<Integer> date;
    private List<String> dateText;
    private List<Integer> price;
    private int exist;

    public List<Integer> getDate() {
        return date;
    }

    public void setDate(List<Integer> date) {
        this.date = date;
    }

    public List<String> getDateText() {
        return dateText;
    }

    public void setDateText(List<String> dateText) {
        this.dateText = dateText;
    }

    public List<Integer> getPrice() {
        return price;
    }

    public void setPrice(List<Integer> price) {
        this.price = price;
    }

    public int getExist() {
        return exist;
    }

    public void setExist(int exist) {
        this.exist = exist;
    }
}
