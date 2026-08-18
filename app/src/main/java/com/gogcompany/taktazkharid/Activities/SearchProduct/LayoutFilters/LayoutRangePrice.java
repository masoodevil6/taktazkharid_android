package com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.PublicCode;
import com.google.android.material.slider.LabelFormatter;
import com.google.android.material.slider.RangeSlider;

import java.util.List;

public class LayoutRangePrice {

    Boolean isOpenRangePriceFilter = false;
    CardView btnRangePriceFilter;
    ImageView iconRangePriceFilter;
    RelativeLayout layoutRangePrice;
    RangeSlider rangePrice;
    Drawable iconOpenFolder , iconCloseFolder;
    TextView valueFromPrice , valueToPrice , deleteFilterRangePrice;
    View btnSubmitRangePriceFilter;

    ButtonSubmitData buttonSubmitData;
    PublicCode publicCode;
    Boolean setRangePriceFilter = false;
    int minPrice =0;
    int maxPrice =0;
    int[] intArrayDefaultRangePrice;

    OnOpenFilterRangePrice onOpenFilterRangePrice;
    Context context;
    @RequiresApi(api = Build.VERSION_CODES.N)
    public LayoutRangePrice(Context context, View view, OnOpenFilterRangePrice onOpenFilterRangePrice){
        this.context = context;
        this.onOpenFilterRangePrice = onOpenFilterRangePrice;


        btnRangePriceFilter = (CardView) view.findViewById(R.id.cardView_searchProductActivity_btnRangePriceFilter);
        iconRangePriceFilter = (ImageView) view.findViewById(R.id.imageView_searchProductActivity_iconRangePriceFilter);
        layoutRangePrice = (RelativeLayout) view.findViewById(R.id.relativeLayout_searchProductActivity_layoutRangePrice);
        rangePrice = (RangeSlider) view.findViewById(R.id.rangeSlider_searchProductActivity_rangePrice);
        valueFromPrice = (TextView) view.findViewById(R.id.textView_searchProductActivity_valueFromPrice);
        valueToPrice = (TextView) view.findViewById(R.id.textView_searchProductActivity_valueToPrice);
        deleteFilterRangePrice = (TextView) view.findViewById(R.id.textView_searchProductActivity_deleteFilterRangePrice);
        btnSubmitRangePriceFilter = (View) view.findViewById(R.id.layout_searchProductActivity_btnSubmitRangePriceFilter);

        iconOpenFolder =  ContextCompat.getDrawable(context , R.drawable.icon_open_white);
        iconCloseFolder =  ContextCompat.getDrawable(context , R.drawable.icon_close_white);

        intArrayDefaultRangePrice = context.getResources().getIntArray(R.array.initialRangePriceSearchProduct);

        readyRangePriceSearchProduct();
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void readyRangePriceSearchProduct() {

        publicCode = PublicCode.getInstance();
        setTextValueRangePrice();

        buttonSubmitData = new ButtonSubmitData(
                btnSubmitRangePriceFilter,
                context.getString(R.string.searchProductActivity_textView_btnSubmitRangePriceFilter),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        setRangePriceFilter = true;
                        setTextValueRangePrice();
                        buttonSubmitData.showProgress();
                        onOpenFilterRangePrice.onSubmit();
                    }
                });

        btnRangePriceFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isOpenRangePriceFilter){
                    onOpenFilterRangePrice.onOpenTab();
                }
                else {
                    closeRangePriceFilter();
                }
            }
        });

        deleteFilterRangePrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFilterRangePriceSearchProduct(true);
            }
        });



        rangePrice.setLabelFormatter(new LabelFormatter() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @NonNull
            @Override
            public String getFormattedValue(float value) {
                int realPrice = (int) (value*1000);
                String textPrice = publicCode.numberFormat(realPrice);
                return textPrice + " تومان";
            }
        });

    }




    public void getListRangePrice(){
        List<Float> listPrice = rangePrice.getValues();
        minPrice = (int) (listPrice.get(0)*1000);
        maxPrice = (int) (listPrice.get(1)*1000);
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void setTextValueRangePrice(){
        getListRangePrice();
        valueFromPrice.setText(publicCode.numberFormat(minPrice) + " تومان");
        valueToPrice.setText(publicCode.numberFormat(maxPrice) + " تومان");
    }



    public void openRangePriceFilter(){
        layoutRangePrice.setVisibility(View.VISIBLE);
        iconRangePriceFilter.setImageDrawable(iconCloseFolder);
        isOpenRangePriceFilter = true;
    }

    public void closeRangePriceFilter(){
        layoutRangePrice.setVisibility(View.GONE);
        iconRangePriceFilter.setImageDrawable(iconOpenFolder);
        isOpenRangePriceFilter = false;
    }


    public interface OnOpenFilterRangePrice{
        void onOpenTab();
        void onSubmit();
    }


    public void showBtnSubmitFilterRangePrice(){
        buttonSubmitData.showButton();
    }

    public int getMinPrice(){
        if (setRangePriceFilter){
            return minPrice;
        }
        return 0;
    }
    public int getMaxPrice(){
        if (setRangePriceFilter){
            return maxPrice;
        }
        return 0;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public void clearFilterRangePriceSearchProduct(Boolean submit){
        rangePrice.setValues((float) intArrayDefaultRangePrice[0] , (float) intArrayDefaultRangePrice[1]);
        minPrice = intArrayDefaultRangePrice[0];
        maxPrice = intArrayDefaultRangePrice[1];
        setTextValueRangePrice();
        setRangePriceFilter = false;
        if (submit){
            onOpenFilterRangePrice.onSubmit();
        }
    }


}
