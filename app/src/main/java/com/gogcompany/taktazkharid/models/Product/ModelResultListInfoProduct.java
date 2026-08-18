package com.gogcompany.taktazkharid.models.Product;

import com.gogcompany.taktazkharid.models.Public.ModelResultAttrParentProduct;
import com.gogcompany.taktazkharid.publicCode.NavLayout.ModelItemNavs;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultListInfoProduct {

    @SerializedName("product_info")
    private ModelResultInfoProduct productInfo;

    @SerializedName("attrSelected")
    private List<ModelResultParentAttrInfoProduct> attr;

    @SerializedName("property_product")
    private List<ModelResultPropertyInfoProduct> properties;

    @SerializedName("like_product")
    private int userProductLiked;

    @SerializedName("product_color")
    private List<ModelResultColorInfoProduct> colors;

    @SerializedName("product_galery")
    private List<ModelResultMainGaleryInfoProduct> mainGalery;

    @SerializedName("comment_galery")
    private List<ModelResultMainGaleryInfoProduct> commentGalery;

    @SerializedName("commentSelected")
    private List<ModelResultCommentSelectedInfoProduct> commentSelected;

    @SerializedName("product_info_price")
    private ModelResultPriceInfoProduct infoPrice;

    private List<ModelItemNavs> nav;

    private List<ModelResultSlideLikerProduct> sliderLikerProduct;

    private List<ModelResultAttrParentProduct> attrProduct;

    private ModelResultDataComment dataComments;


    public ModelResultInfoProduct getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(ModelResultInfoProduct productInfo) {
        this.productInfo = productInfo;
    }

    public List<ModelResultParentAttrInfoProduct> getAttr() {
        return attr;
    }

    public void setAttr(List<ModelResultParentAttrInfoProduct> attr) {
        this.attr = attr;
    }

    public List<ModelResultPropertyInfoProduct> getProperties() {
        return properties;
    }

    public void setProperties(List<ModelResultPropertyInfoProduct> properties) {
        this.properties = properties;
    }

    public int getUserProductLiked() {
        return userProductLiked;
    }

    public void setUserProductLiked(int userProductLiked) {
        this.userProductLiked = userProductLiked;
    }

    public List<ModelResultColorInfoProduct> getColors() {
        return colors;
    }

    public void setColors(List<ModelResultColorInfoProduct> colors) {
        this.colors = colors;
    }

    public List<ModelResultMainGaleryInfoProduct> getMainGalery() {
        return mainGalery;
    }

    public void setMainGalery(List<ModelResultMainGaleryInfoProduct> mainGalery) {
        this.mainGalery = mainGalery;
    }

    public List<ModelResultMainGaleryInfoProduct> getCommentGalery() {
        return commentGalery;
    }

    public void setCommentGalery(List<ModelResultMainGaleryInfoProduct> commentGalery) {
        this.commentGalery = commentGalery;
    }

    public List<ModelResultCommentSelectedInfoProduct> getCommentSelected() {
        return commentSelected;
    }

    public void setCommentSelected(List<ModelResultCommentSelectedInfoProduct> commentSelected) {
        this.commentSelected = commentSelected;
    }

    public ModelResultPriceInfoProduct getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultPriceInfoProduct infoPrice) {
        this.infoPrice = infoPrice;
    }

    public List<ModelItemNavs> getNav() {
        return nav;
    }

    public void setNav(List<ModelItemNavs> nav) {
        this.nav = nav;
    }

    public List<ModelResultSlideLikerProduct> getSliderLikerProduct() {
        return sliderLikerProduct;
    }

    public void setSliderLikerProduct(List<ModelResultSlideLikerProduct> sliderLikerProduct) {
        this.sliderLikerProduct = sliderLikerProduct;
    }

    public List<ModelResultAttrParentProduct> getAttrProduct() {
        return attrProduct;
    }

    public void setAttrProduct(List<ModelResultAttrParentProduct> attrProduct) {
        this.attrProduct = attrProduct;
    }

    public ModelResultDataComment getDataComments() {
        return dataComments;
    }

    public void setDataComments(ModelResultDataComment dataComments) {
        this.dataComments = dataComments;
    }
}
