package com.gogcompany.taktazkharid.models.Login.DataOrderClient;

import com.gogcompany.taktazkharid.models.Login.DataOrderClient.PakageOrderClient.ModelResultPackageInDataOrderClient;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultDataOrderClient {

    private ModelResultOrderInDataOrderClient order;
    @SerializedName("order_state")
    private ModelResultOrderStateInDataOrderClient orderState;
    @SerializedName("type_pay")
    private ModelResultTypePayInDataOrderClient typePay;
    private ModelResultBankInDataOrderClient bank;
    private ModelResultAddressInDataOrderClient address;
    private ModelResultBankTransInDataOrderClient infoTrans;
    private ModelResultDataPriceInDataOrderClient dataPrice;
    @SerializedName("package")
    private List<ModelResultPackageInDataOrderClient> packageOrder;
    @SerializedName("order_comment")
    private String orderComment;

    public ModelResultOrderInDataOrderClient getOrder() {
        return order;
    }

    public void setOrder(ModelResultOrderInDataOrderClient order) {
        this.order = order;
    }

    public ModelResultOrderStateInDataOrderClient getOrderState() {
        return orderState;
    }

    public void setOrderState(ModelResultOrderStateInDataOrderClient orderState) {
        this.orderState = orderState;
    }

    public ModelResultTypePayInDataOrderClient getTypePay() {
        return typePay;
    }

    public void setTypePay(ModelResultTypePayInDataOrderClient typePay) {
        this.typePay = typePay;
    }

    public ModelResultBankInDataOrderClient getBank() {
        return bank;
    }

    public void setBank(ModelResultBankInDataOrderClient bank) {
        this.bank = bank;
    }

    public ModelResultAddressInDataOrderClient getAddress() {
        return address;
    }

    public void setAddress(ModelResultAddressInDataOrderClient address) {
        this.address = address;
    }

    public ModelResultBankTransInDataOrderClient getInfoTrans() {
        return infoTrans;
    }

    public void setInfoTrans(ModelResultBankTransInDataOrderClient infoTrans) {
        this.infoTrans = infoTrans;
    }

    public ModelResultDataPriceInDataOrderClient getDataPrice() {
        return dataPrice;
    }

    public void setDataPrice(ModelResultDataPriceInDataOrderClient dataPrice) {
        this.dataPrice = dataPrice;
    }

    public List<ModelResultPackageInDataOrderClient> getPackageOrder() {
        return packageOrder;
    }

    public void setPackageOrder(List<ModelResultPackageInDataOrderClient> packageOrder) {
        this.packageOrder = packageOrder;
    }

    public String getOrderComment() {
        return orderComment;
    }

    public void setOrderComment(String orderComment) {
        this.orderComment = orderComment;
    }
}
