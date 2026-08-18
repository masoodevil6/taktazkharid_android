package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultSlideLikerProduct {

    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;
    @SerializedName("data_price")
    private ModelResultPriceSlideLikerProduct infoPrice;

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

    public ModelResultPriceSlideLikerProduct getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultPriceSlideLikerProduct infoPrice) {
        this.infoPrice = infoPrice;
    }



    public class ModelResultPriceSlideLikerProduct{
        @SerializedName("text_real_price")
        private String stringRealPrice;
        @SerializedName("text_off_price")
        private String stringOffPrice;
        @SerializedName("text_total_price")
        private String stringTotalPrice;

        public String getStringRealPrice() {
            return stringRealPrice;
        }

        public void setStringRealPrice(String stringRealPrice) {
            this.stringRealPrice = stringRealPrice;
        }

        public String getStringOffPrice() {
            return stringOffPrice;
        }

        public void setStringOffPrice(String stringOffPrice) {
            this.stringOffPrice = stringOffPrice;
        }

        public String getStringTotalPrice() {
            return stringTotalPrice;
        }

        public void setStringTotalPrice(String stringTotalPrice) {
            this.stringTotalPrice = stringTotalPrice;
        }
    }



}
