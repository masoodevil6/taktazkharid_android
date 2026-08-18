package com.gogcompany.taktazkharid.models.Product;

import android.view.View;

public class ModelItemsGallery {

    private View selectionImgView;
    private int position;

    public View getSelectionImgView() {
        return selectionImgView;
    }

    public void setSelectionImgView(View selectionImgView) {
        this.selectionImgView = selectionImgView;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
