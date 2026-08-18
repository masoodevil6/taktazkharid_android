package com.gogcompany.taktazkharid.models.Product;

import com.gogcompany.taktazkharid.publicCode.NavLayout.ModelItemNavs;

import java.util.List;

public class ModelResultGetDataCommentProduct {

    private ModelResultDataProductForComment productInfo;
    private List<ModelItemNavs> nav;
    private List<ModelResultCommentParams> params;
    private ModelResultCommentSubmittedForProduct dataComment;
    private List<ModelResultOfferComment> offerComment;

    public ModelResultDataProductForComment getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(ModelResultDataProductForComment productInfo) {
        this.productInfo = productInfo;
    }

    public List<ModelItemNavs> getNav() {
        return nav;
    }

    public void setNav(List<ModelItemNavs> nav) {
        this.nav = nav;
    }

    public List<ModelResultCommentParams> getParams() {
        return params;
    }

    public void setParams(List<ModelResultCommentParams> params) {
        this.params = params;
    }

    public ModelResultCommentSubmittedForProduct getDataComment() {
        return dataComment;
    }

    public void setDataComment(ModelResultCommentSubmittedForProduct dataComment) {
        this.dataComment = dataComment;
    }

    public List<ModelResultOfferComment> getOfferComment() {
        return offerComment;
    }

    public void setOfferComment(List<ModelResultOfferComment> offerComment) {
        this.offerComment = offerComment;
    }
}
