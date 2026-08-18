package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultProductSearch {

    @SerializedName("product_num")
    private String productNum;

    @SerializedName("product_name_fa")
    private String productNameFa;

    @SerializedName("product_name_en")
    private String productNameEn;

    @SerializedName("text_real_price")
    private String realPrice;

    @SerializedName("text_off_price")
    private String offPrice;

    @SerializedName("text_total_price")
    private String totalPrice;


    @SerializedName("product_namecategory_en")
    private ModelResultDataCategoryProductSearch categoryData;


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

    public String getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(String realPrice) {
        this.realPrice = realPrice;
    }

    public String getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(String offPrice) {
        this.offPrice = offPrice;
    }

    public String getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(String totalPrice) {
        this.totalPrice = totalPrice;
    }

    public ModelResultDataCategoryProductSearch getCategoryData() {
        return categoryData;
    }

    public void setCategoryData(ModelResultDataCategoryProductSearch categoryData) {
        this.categoryData = categoryData;
    }


    public class ModelResultDataCategoryProductSearch{
        @SerializedName("parent")
        private String categoryProduct;

        @SerializedName("brand")
        private String brandProduct;

        public String getCategoryProduct() {
            return categoryProduct;
        }

        public void setCategoryProduct(String categoryProduct) {
            this.categoryProduct = categoryProduct;
        }

        public String getBrandProduct() {
            return brandProduct;
        }

        public void setBrandProduct(String brandProduct) {
            this.brandProduct = brandProduct;
        }
    }

}
