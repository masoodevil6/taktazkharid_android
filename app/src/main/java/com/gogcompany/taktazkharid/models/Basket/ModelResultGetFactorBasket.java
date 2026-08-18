package com.gogcompany.taktazkharid.models.Basket;

import android.icu.text.NumberFormat;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.publicCode.PublicCode;
import com.google.gson.annotations.SerializedName;

import java.util.Locale;

public class ModelResultGetFactorBasket {

    @SerializedName("basket_id")
    private int basketId;
    @SerializedName("product_id")
    private int productId;
    @SerializedName("product_num")
    private String productNum;
    @SerializedName("product_name_fa")
    private String productTitleFa;
    @SerializedName("product_name_en")
    private String productTitleEn;
    @SerializedName("product_off_price")
    private int productPercentOffNormal;

    @SerializedName("product_spical")
    private int productIsSpical;
    @SerializedName("product_spical_start_date")
    private long productSpicalStartDate;
    @SerializedName("product_spical_off")
    private int productSpicalPercentOff;
    @SerializedName("product_spical_duriation")
    private int productSpicalDuration;
    @SerializedName("thisDate")
    private long thisDate;

    @SerializedName("color_id")
    private int colorId;
    @SerializedName("color_name")
    private String colorTitle;
    @SerializedName("color_hex")
    private String colorHex;
    @SerializedName("product_color_exist")
    private int colorExist;
    @SerializedName("product_max_select")
    private int colorMaxSelect;

    @SerializedName("total_real_price")
    private long realPrice;
    @SerializedName("text_real_price")
    private String textRealPrice;
    @SerializedName("total_off_price")
    private long offPrice;
    @SerializedName("text_off_price")
    private String textOffPrice;

    @SerializedName("num")
    private int numSelected;




    public int getBasketId() {
        return basketId;
    }

    public void setBasketId(int basketId) {
        this.basketId = basketId;
    }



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


    public String getProductTitleFa() {
        return productTitleFa;
    }

    public void setProductTitleFa(String productTitleFa) {
        this.productTitleFa = productTitleFa;
    }



    public String getProductTitleEn() {
        return productTitleEn;
    }

    public void setProductTitleEn(String productTitleEn) {
        this.productTitleEn = productTitleEn;
    }


    public int getTotalPercentOffPriceProduct(){
        int offExp = productPercentOffNormal;
        if (productIsSpical == 1 && (thisDate < productSpicalStartDate + productSpicalDuration*24*60*60)){
            offExp = productSpicalPercentOff;
        }
        return offExp;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public String getTotalOffPriceProduct(){
        long  totalOff = realPrice - offPrice;
        return NumberFormat.getNumberInstance(Locale.US).format(totalOff);
    }



    public int getColorId() {
        return colorId;
    }

    public void setColorId(int colorId) {
        this.colorId = colorId;
    }

    public String getColorTitle() {
        return colorTitle;
    }

    public void setColorTitle(String colorTitle) {
        this.colorTitle = colorTitle;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public int getColorExist() {
        return colorExist;
    }

    public void setColorExist(int colorExist) {
        this.colorExist = colorExist;
    }

    public int getColorMaxSelect() {
        return colorMaxSelect;
    }

    public void setColorMaxSelect(int colorMaxSelect) {
        this.colorMaxSelect = colorMaxSelect;
    }


    public long getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(long realPrice) {
        this.realPrice = realPrice;
    }

    public String getTextRealPrice() {
        return textRealPrice;
    }

    public void setTextRealPrice(String textRealPrice) {
        this.textRealPrice = textRealPrice;
    }

    public long getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(long offPrice) {
        this.offPrice = offPrice;
    }

    public String getTextOffPrice() {
        return textOffPrice;
    }

    public void setTextOffPrice(String textOffPrice) {
        this.textOffPrice = textOffPrice;
    }

    public int getNumSelected() {
        return numSelected;
    }

    public void setNumSelected(int numSelected) {
        this.numSelected = numSelected;
    }
}
