package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultInfoProduct {

    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_create_time")
    private int productCreateTime;
    @SerializedName("product_name_fa")
    private String productNameFa;
    @SerializedName("product_name_en")
    private String productNameEn;
    @SerializedName("product_wight")
    private int productWight;
    @SerializedName("product_post_express")
    private int productPostExpress;
    @SerializedName("product_pay_location")
    private int productPayLocation;
    @SerializedName("category_id")
    private int categoryId;
    @SerializedName("category_title")
    private String categoryTitle;
    @SerializedName("category_parent")
    private int categoryParent;
    @SerializedName("slider_product_liker_id")
    private int sliderProductLikerId;
    @SerializedName("product_video_src")
    private String productVideoSrc;
    @SerializedName("product_pic_title")
    private String productPicTitle;
    @SerializedName("product_pic_alt")
    private String productPicAlt;
    @SerializedName("product_description")
    private String productDescription;
    @SerializedName("LastDatePrice")
    private String LastDatePrice;
    @SerializedName("countCommentStar")
    private int countScore;
    @SerializedName("ResCommentStar")
    private int score;
    @SerializedName("num_exist")
    private int numExist;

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

    public int getProductCreateTime() {
        return productCreateTime;
    }

    public void setProductCreateTime(int productCreateTime) {
        this.productCreateTime = productCreateTime;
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

    public int getProductWight() {
        return productWight;
    }

    public void setProductWight(int productWight) {
        this.productWight = productWight;
    }

    public int getProductPostExpress() {
        return productPostExpress;
    }

    public void setProductPostExpress(int productPostExpress) {
        this.productPostExpress = productPostExpress;
    }

    public int getProductPayLocation() {
        return productPayLocation;
    }

    public void setProductPayLocation(int productPayLocation) {
        this.productPayLocation = productPayLocation;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryTitle() {
        return categoryTitle;
    }

    public void setCategoryTitle(String categoryTitle) {
        this.categoryTitle = categoryTitle;
    }

    public int getCategoryParent() {
        return categoryParent;
    }

    public void setCategoryParent(int categoryParent) {
        this.categoryParent = categoryParent;
    }

    public int getSliderProductLikerId() {
        return sliderProductLikerId;
    }

    public void setSliderProductLikerId(int sliderProductLikerId) {
        this.sliderProductLikerId = sliderProductLikerId;
    }

    public String getProductVideoSrc() {
        return productVideoSrc;
    }

    public void setProductVideoSrc(String productVideoSrc) {
        this.productVideoSrc = productVideoSrc;
    }

    public String getProductPicTitle() {
        return productPicTitle;
    }

    public void setProductPicTitle(String productPicTitle) {
        this.productPicTitle = productPicTitle;
    }

    public String getProductPicAlt() {
        return productPicAlt;
    }

    public void setProductPicAlt(String productPicAlt) {
        this.productPicAlt = productPicAlt;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getLastDatePrice() {
        return LastDatePrice;
    }

    public void setLastDatePrice(String lastDatePrice) {
        LastDatePrice = lastDatePrice;
    }

    public int getCountScore() {
        return countScore;
    }

    public void setCountScore(int countScore) {
        this.countScore = countScore;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getNumExist() {
        return numExist;
    }

    public void setNumExist(int numExist) {
        this.numExist = numExist;
    }
}
