package com.gogcompany.taktazkharid.models.Basket;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultGetDataBasket {

    private ModelResultGetInfoPriceBasket infoPrice;
    private List<ModelResultGetFactorBasket> factor;

    public ModelResultGetInfoPriceBasket getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(ModelResultGetInfoPriceBasket infoPrice) {
        this.infoPrice = infoPrice;
    }

    public List<ModelResultGetFactorBasket> getFactor() {
        return factor;
    }

    public void setFactor(List<ModelResultGetFactorBasket> factor) {
        this.factor = factor;
    }
}
