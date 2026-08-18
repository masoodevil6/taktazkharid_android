package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultMainGaleryInfoProduct {

    @SerializedName("galery_id")
    private int galeryId;
    @SerializedName("galery_iconGalery")
    private String srcIconGalery;
    @SerializedName("galery_srcGalery")
    private String srcMainGalery;
    @SerializedName("galery_icon_title")
    private String iconTitle;
    @SerializedName("galery_icon_alt")
    private String iconAlt;
    @SerializedName("galery_title")
    private String srcTitle;
    @SerializedName("galery_alt")
    private String srcAlt;
    @SerializedName("galery_isPic")
    private int itemIsPic;

    public int getGaleryId() {
        return galeryId;
    }

    public void setGaleryId(int galeryId) {
        this.galeryId = galeryId;
    }

    public String getSrcIconGalery() {
        return srcIconGalery;
    }

    public void setSrcIconGalery(String srcIconGalery) {
        this.srcIconGalery = srcIconGalery;
    }

    public String getSrcMainGalery() {
        return srcMainGalery;
    }

    public void setSrcMainGalery(String srcMainGalery) {
        this.srcMainGalery = srcMainGalery;
    }

    public String getIconTitle() {
        return iconTitle;
    }

    public void setIconTitle(String iconTitle) {
        this.iconTitle = iconTitle;
    }

    public String getIconAlt() {
        return iconAlt;
    }

    public void setIconAlt(String iconAlt) {
        this.iconAlt = iconAlt;
    }

    public String getSrcTitle() {
        return srcTitle;
    }

    public void setSrcTitle(String srcTitle) {
        this.srcTitle = srcTitle;
    }

    public String getSrcAlt() {
        return srcAlt;
    }

    public void setSrcAlt(String srcAlt) {
        this.srcAlt = srcAlt;
    }

    public int getItemIsPic() {
        return itemIsPic;
    }

    public void setItemIsPic(int itemIsPic) {
        this.itemIsPic = itemIsPic;
    }
}
