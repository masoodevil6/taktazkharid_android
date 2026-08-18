package com.gogcompany.taktazkharid.Activities.product.Other;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

public class YAxisValueFormatter extends IndexAxisValueFormatter {

    PublicCode publicCode;
    public YAxisValueFormatter(){
        publicCode = PublicCode.getInstance();
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public String getFormattedValue(float value) {

        String price = publicCode.numberFormat((int) value);
        return price + " تـومـان";
    }

}
