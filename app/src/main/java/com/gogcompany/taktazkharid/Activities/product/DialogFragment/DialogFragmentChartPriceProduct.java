package com.gogcompany.taktazkharid.Activities.product.DialogFragment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.DialogFragment;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.gogcompany.taktazkharid.Activities.product.Other.MyMarkerView;
import com.gogcompany.taktazkharid.Activities.product.Other.YAxisValueFormatter;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelItemDateChart;
import com.gogcompany.taktazkharid.models.Product.ModelResultChartChangePriceProduct;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DialogFragmentChartPriceProduct extends DialogFragment {

    PublicCode publicCode;

    View view;
    ImageView btnBack;
    ProgressBar loadingGatData;
    //LineChartView chartChangePrice;
    LineChart chartChangePrice  ;

    Context context;
    public DialogFragmentChartPriceProduct(Context context){
        this.context = context;
        publicCode = PublicCode.getInstance();
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_chart_price_product , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        actionPage();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }



    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentDialogGallery_btnBack);
        loadingGatData = (ProgressBar) view.findViewById(R.id.progressBar_fragmentDialogChartPriceProduct_loadingGatData);
        chartChangePrice = (LineChart) view.findViewById(R.id.chartView_fragmentDialogChartPriceProduct_chartChangePrice);

        loadingGatData.setVisibility(View.VISIBLE);
        chartChangePrice.setVisibility(View.GONE);
    }


    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    public void setupChart(ModelResultChartChangePriceProduct data) {

        if (data.getPrice().size() > 0){
            loadingGatData.setVisibility(View.GONE);
            chartChangePrice.setVisibility(View.VISIBLE);

            readyChartChangePrice(data);

        }
        else {
            Toast.makeText(context , context.getString(R.string.errExistProductForGetListChartPrice) , Toast.LENGTH_SHORT).show();
            dismiss();
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void readyChartChangePrice(ModelResultChartChangePriceProduct data){
        int max = 0;

        List<Entry> entries = new ArrayList<>();
        List<ModelItemDateChart> listDate = new ArrayList<>();

        for (int i=0 ; i< data.getPrice().size() ; i++){

            //String priceProduct = publicCode.numberFormat(data.getPrice().get(i));
            if (data.getPrice().get(i) > max){
                max = data.getPrice().get(i);
            }

            ModelItemDateChart itemDate = new ModelItemDateChart();
            itemDate.setDateId(data.getDate().get(i));
            itemDate.setDateTitle(data.getDateText().get(i));
            listDate.add(itemDate);

            Entry itemVal = new Entry(data.getDate().get(i) , data.getPrice().get(i));
            entries.add(itemVal);

        }

        LineDataSet dataSet =new LineDataSet(
                entries , ""
        );
        //BarDataSet dataSet =new BarDataSet(entries, "Customized values");
        dataSet.setColor(context.getColor(R.color.lightBlue_500));
        dataSet.setValueTextColor(context.getColor(R.color.lightBlue_500));
        dataSet.setLineWidth(5);
        dataSet.setDrawFilled(false);
        dataSet.setValueTextSize(16f);
        dataSet.setDrawValues(false);
        dataSet.setFillColor(context.getColor(R.color.red_400));

        dataSet.setDrawHorizontalHighlightIndicator(false);
        dataSet.setHighLightColor(context.getColor(R.color.grey_shine_300));
        dataSet.setHighlightLineWidth(15);

        setStepYAxis(max , listDate);


        LineData lineData = new LineData(dataSet);
        chartChangePrice.setData(lineData);
        chartChangePrice.getDescription().setEnabled(false);

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void setStepYAxis(int max , List<ModelItemDateChart> listDate){

        chartChangePrice.getAxisLeft().setValueFormatter(new YAxisValueFormatter());


        XAxis xAxis = chartChangePrice.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setLabelRotationAngle(45);
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {

                String titleDate = "";
                for (int i=0 ; i<listDate.size() ; i++){
                    if (value == listDate.get(i).getDateId()){
                        titleDate = listDate.get(i).getDateTitle();
                    }
                }


                return titleDate;
            }
        });




        int stepY = (int) Math.floor(max/200)*100;

        chartChangePrice.getAxisRight().setGranularity((float) stepY);
        chartChangePrice.getAxisRight().setAxisMinimum(0);
        chartChangePrice.getAxisRight().setAxisMaximum((float) stepY*3);
        chartChangePrice.getAxisRight().setXOffset(20);
        chartChangePrice.getAxisRight().setTextColor(context.getColor(R.color.white));
        chartChangePrice.getAxisRight().setGridColor(context.getColor(R.color.grey_100));
        chartChangePrice.getAxisRight().setGridLineWidth(2);

        chartChangePrice.getAxisLeft().setGranularity((float) stepY);
        chartChangePrice.getAxisLeft().setAxisMinimum(0);
        chartChangePrice.getAxisLeft().setAxisMaximum((float) stepY*3);
        chartChangePrice.getAxisLeft().setDrawTopYLabelEntry(true);

        chartChangePrice.getAxisLeft().setGridColor(context.getColor(R.color.grey_200));
        chartChangePrice.getAxisLeft().setGridLineWidth(2);


        //chartChangePrice.getAxisRight().setEnabled(tr);

        chartChangePrice.getXAxis().setGridColor(context.getColor(R.color.white));
        chartChangePrice.getXAxis().setGridLineWidth(2);




        MyMarkerView mv = new MyMarkerView(context, R.layout.layout_marker_line_chart , listDate);
        mv.setChartView(chartChangePrice);
        chartChangePrice.setMarker(mv);

        chartChangePrice.animateY(300);



        chartChangePrice.getLegend().setEnabled(false);


    }




}

