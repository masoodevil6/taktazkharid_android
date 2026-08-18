package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultAttrValueProductComparision {

    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_name_fa")
    private String productTitleFa;
    @SerializedName("values")
    private String values;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductTitleFa() {
        return productTitleFa;
    }

    public void setProductTitleFa(String productTitleFa) {
        this.productTitleFa = productTitleFa;
    }

    public String getValues() {
        return values;
    }

    public void setValues(String values) {
        this.values = values;
    }
}
