package com.gogcompany.taktazkharid.Activities.product.Other;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.view.Gravity;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Utils;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelItemDateChart;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.util.List;

public class MyMarkerView extends MarkerView {

    PublicCode publicCode;

    int midVal;

    private TextView markerTextPrice , markerTextDate;

    Context context;
    List<ModelItemDateChart> listDate;
    public MyMarkerView(Context context, int layoutResource , List<ModelItemDateChart> listDate) {
        super(context, layoutResource);
        this.context = context;
        this.listDate = listDate;

        publicCode = PublicCode.getInstance(context);
        markerTextPrice = findViewById(R.id.textView_markerChart_markerTextPrice);
        markerTextDate = findViewById(R.id.textView_markerChart_markerTextDate);
    }



    // runs every time the MarkerView is redrawn, can be used to update the
    // content (user-interface)
    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void refreshContent(Entry e, Highlight highlight) {

        String titleDate = "";
        for (int i=0 ; i<listDate.size() ; i++){
            if (e.getX() == listDate.get(i).getDateId()){
                titleDate = listDate.get(i).getDateTitle();
            }
        }
        markerTextDate.setText(titleDate);


        String price = publicCode.numberFormat((int) e.getY()) + " تومان";
        markerTextPrice.setText(price);

        super.refreshContent(e, highlight);
    }

    @Override
    public MPPointF getOffset() {
        return new MPPointF(-(getWidth() / 2) - 45, 15);
    }





    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void draw(Canvas canvas, float posX, float posY) {
        super.draw(canvas, posX, 0);
        //super.draw(canvas, posX, posY);

        drawMark(canvas , (int) posX , (int) getHeight()   , 25 , 25);

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void drawMark(Canvas canvas, int x, int y, int width , int widthBorder) {

        int halfWidth = width / 2;


        Paint paintBorder= new Paint();
        paintBorder.setColor(context.getColor(R.color.black));
        int finalX = x;
        int finalY = y + halfWidth + ((int) widthBorder/2);
        publicCode.drawTriangleBottom(canvas , paintBorder , finalX , finalY , width );


        Paint paint = new Paint();
        paint.setColor(context.getColor(R.color.white));
        finalX = x;
        finalY = y + halfWidth;
        publicCode.drawTriangleBottom(canvas , paint , finalX , finalY , width );

    }


}
