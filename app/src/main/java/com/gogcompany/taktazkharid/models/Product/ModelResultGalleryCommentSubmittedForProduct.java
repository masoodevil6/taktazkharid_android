package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultGalleryCommentSubmittedForProduct {

    @SerializedName("galery_id")
    private int galleryCommentId;
    @SerializedName("galery_iconGalery")
    private String galleryCommentIcon;
    @SerializedName("galery_srcGalery")
    private String galleryCommentImg;
    @SerializedName("galery_isPic")
    private int galleryIsPic;

    public int getGalleryCommentId() {
        return galleryCommentId;
    }

    public void setGalleryCommentId(int galleryCommentId) {
        this.galleryCommentId = galleryCommentId;
    }

    public String getGalleryCommentIcon() {
        return galleryCommentIcon;
    }

    public void setGalleryCommentIcon(String galleryCommentIcon) {
        this.galleryCommentIcon = galleryCommentIcon;
    }

    public String getGalleryCommentImg() {
        return galleryCommentImg;
    }

    public void setGalleryCommentImg(String galleryCommentImg) {
        this.galleryCommentImg = galleryCommentImg;
    }

    public int getGalleryIsPic() {
        return galleryIsPic;
    }

    public void setGalleryIsPic(int galleryIsPic) {
        this.galleryIsPic = galleryIsPic;
    }
}
