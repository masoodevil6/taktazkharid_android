package com.gogcompany.taktazkharid.models.Category;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultListProduct {

    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;
    private String score;
    private String count;
    @SerializedName("num_exist")
    private int numExist;
    private List<ModelResultColorListProduct> colors;
    @SerializedName("info_price")
    private ModelResultInfoPriceListProduct infoPrice;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductNameFa() {
        return productNameFa;
    }

    public void setProductNameFa(String productNameFa) {
        this.productNameFa = productNameFa;
    }

    public String getProductNameEn() {
        return productNameEn;
    }

    public void setProductNameEn(String productNameEn) {
        this.productNameEn = productNameEn;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public int getNumExist() {
        return numExist;
    }

    public void setNumExist(int numExist) {
        this.numExist = numExist;
    }

    public List<ModelResultColorListProduct> getColors() {
        return colors;
    }

    public void setColors(List<ModelResultColorListProduct> colors) {
        this.colors = colors;
    }

    public ModelResultInfoPriceListProduct getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultInfoPriceListProduct infoPrice) {
        this.infoPrice = infoPrice;
    }
}
