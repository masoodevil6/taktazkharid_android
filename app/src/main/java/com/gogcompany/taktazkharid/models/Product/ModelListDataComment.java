package com.gogcompany.taktazkharid.models.Product;

import java.util.List;

public class ModelListDataComment {

    private String productNum;
    private String titleComment;
    private String textComment;
    private List<ModelItemSubmitParamComment> listParams;
    private int offerId;
    private List<String> listPostive;
    private List<String> listNegative;
    private List<String> listImages;


    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getTitleComment() {
        return titleComment;
    }

    public void setTitleComment(String titleComment) {
        this.titleComment = titleComment;
    }

    public String getTextComment() {
        return textComment;
    }

    public void setTextComment(String textComment) {
        this.textComment = textComment;
    }

    public List<ModelItemSubmitParamComment> getListParams() {
        return listParams;
    }

    public void setListParams(List<ModelItemSubmitParamComment> listParams) {
        this.listParams = listParams;
    }

    public int getOfferId() {
        return offerId;
    }

    public void setOfferId(int offerId) {
        this.offerId = offerId;
    }

    public List<String> getListPostive() {
        return listPostive;
    }

    public void setListPostive(List<String> listPostive) {
        this.listPostive = listPostive;
    }

    public List<String> getListNegative() {
        return listNegative;
    }

    public void setListNegative(List<String> listNegative) {
        this.listNegative = listNegative;
    }

    public List<String> getListImages() {
        return listImages;
    }

    public void setListImages(List<String> listImages) {
        this.listImages = listImages;
    }
}
