package com.gogcompany.taktazkharid.models.Login.DataPaymentClient;

import java.util.List;

public class ModelResultDataPaymentClient {

    private List<ModelResultListPaymentClient> payments;
    private int userPrice;

    public List<ModelResultListPaymentClient> getPayments() {
        return payments;
    }

    public void setPayments(List<ModelResultListPaymentClient> payments) {
        this.payments = payments;
    }

    public int getUserPrice() {
        return userPrice;
    }

    public void setUserPrice(int userPrice) {
        this.userPrice = userPrice;
    }
}
