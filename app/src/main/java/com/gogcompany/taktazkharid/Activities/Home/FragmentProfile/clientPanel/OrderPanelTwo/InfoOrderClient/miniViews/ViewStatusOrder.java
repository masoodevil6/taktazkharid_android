package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;

import com.gogcompany.taktazkharid.R;

public class ViewStatusOrder {

    Context context;

    LinearLayout statusOrderDisable , statusOrderEnable;
    View lineHorizontalBottomNewOrder ,
            lineHorizontalTopProcess , lineHorizontalBottomProcess , lineHorizontalProcess ,
            lineHorizontalTopPost , lineHorizontalBottomPost , lineHorizontalPost ,
            lineHorizontalTopEndPost , lineHorizontalEndPost;
    CardView formIconProcess , formIconPost , formIconEndPost;
    TextView titleProcess , titlePost , titleEndPost;

    public ViewStatusOrder(Context context , View view){
        this.context = context;

        statusOrderDisable = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_statusOrderDisable);
        statusOrderEnable = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_statusOrderEnable);

        lineHorizontalBottomNewOrder = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalBottomNewOrder);

        lineHorizontalTopProcess = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalTopProcess);
        lineHorizontalBottomProcess = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalBottomProcess);
        lineHorizontalProcess = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalProcess);
        formIconProcess = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_formIconProcess);
        titleProcess = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_titleProcess);

        lineHorizontalTopPost = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalTopPost);
        lineHorizontalBottomPost = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalBottomPost);
        lineHorizontalPost = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalPost);
        formIconPost = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_formIconPost);
        titlePost = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_titlePost);

        lineHorizontalTopEndPost = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalTopEndPost);
        lineHorizontalEndPost = (View) view.findViewById(R.id.view_layoutStatusOrderClient_lineHorizontalEndPost);
        formIconEndPost = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_formIconEndPost);
        titleEndPost = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_titleEndPost);
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    public void setStatusOrderClient(int statusOrder){

        if (statusOrder >= 1 && statusOrder <=4){
            statusOrderDisable.setVisibility(View.GONE);
            statusOrderEnable.setVisibility(View.VISIBLE);

            int colorBlueLight300 = context.getColor(R.color.lightBlue_300);
            int colorBlueLight500 = context.getColor(R.color.lightBlue_500);

            if (statusOrder > 1){
                lineHorizontalBottomNewOrder.setBackgroundColor(colorBlueLight500);
                lineHorizontalTopProcess.setBackgroundColor(colorBlueLight500);
                lineHorizontalProcess.setBackgroundColor(colorBlueLight500);
                titleProcess.setTextColor(colorBlueLight500);
                formIconProcess.setCardBackgroundColor(colorBlueLight300);
            }
            if (statusOrder > 2){
                lineHorizontalBottomProcess.setBackgroundColor(colorBlueLight500);
                lineHorizontalTopPost.setBackgroundColor(colorBlueLight500);
                lineHorizontalPost.setBackgroundColor(colorBlueLight500);
                titlePost.setTextColor(colorBlueLight500);
                formIconPost.setCardBackgroundColor(colorBlueLight300);
            }
            if (statusOrder > 3){
                lineHorizontalBottomPost.setBackgroundColor(colorBlueLight500);
                lineHorizontalTopEndPost.setBackgroundColor(colorBlueLight500);
                lineHorizontalEndPost.setBackgroundColor(colorBlueLight500);
                titleEndPost.setTextColor(colorBlueLight500);
                formIconEndPost.setCardBackgroundColor(colorBlueLight300);
            }
        }
        else if (statusOrder == 5){
            statusOrderDisable.setVisibility(View.VISIBLE);
            statusOrderEnable.setVisibility(View.GONE);
        }

    }
}
