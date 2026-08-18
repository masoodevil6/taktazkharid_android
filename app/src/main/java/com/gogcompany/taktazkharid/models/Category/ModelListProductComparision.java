package com.gogcompany.taktazkharid.models.Category;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.TextView;

import com.google.gson.annotations.SerializedName;

public class ModelListProductComparision implements Parcelable {

    @SerializedName("productNum")
    private String productNum;
    @SerializedName("productTitle")
    private String productTitle;
    @SerializedName("productTextView")
    private TextView productTextView;

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public TextView getProductTextView() {
        return productTextView;
    }

    public void setProductTextView(TextView productTextView) {
        this.productTextView = productTextView;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.productNum);
        dest.writeString(this.productTitle);
    }

    public void readFromParcel(Parcel source) {
        this.productNum = source.readString();
        this.productTitle = source.readString();
    }

    public ModelListProductComparision() {
    }

    protected ModelListProductComparision(Parcel in) {
        this.productNum = in.readString();
        this.productTitle = in.readString();
    }

    public static final Parcelable.Creator<ModelListProductComparision> CREATOR = new Parcelable.Creator<ModelListProductComparision>() {
        @Override
        public ModelListProductComparision createFromParcel(Parcel source) {
            return new ModelListProductComparision(source);
        }

        @Override
        public ModelListProductComparision[] newArray(int size) {
            return new ModelListProductComparision[size];
        }
    };
}
