package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataPriceInDataOrderClient;

public class ViewInfoPaymentOrder {

    TextView resNumInfoPaymentOrder , codeOffPaymentOrder , priceTotalProductPaymentOrder ,
            priceTotalPostPaymentOrder , priceTotalPaymentOrder , userPricePaymentOrder ,
            totalPaymentOrder;

    Context context;
    public ViewInfoPaymentOrder(Context context, View view){
        this.context = context;

        resNumInfoPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_resNumInfoPaymentOrder);
        codeOffPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_codeOffPaymentOrder);
        priceTotalProductPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_priceTotalProductPaymentOrder);
        priceTotalPostPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_priceTotalPostPaymentOrder);
        priceTotalPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_priceTotalPaymentOrder);
        userPricePaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_userPricePaymentOrder);
        totalPaymentOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_totalPaymentOrder);

    }

    public void setValueInfoPaymentOrder(String resNum , ModelResultDataPriceInDataOrderClient dataPrice){
        resNumInfoPaymentOrder.setText(resNum);
        codeOffPaymentOrder.setText(dataPrice.getPercentOff() + context.getString(R.string.fragmentInfoOrderClient_textView_passValueCodeOffInfoPaymentOrder));
        priceTotalProductPaymentOrder.setText(dataPrice.getTotalProductOffText() + context.getString(R.string.fragmentInfoOrderClient_textView_passPriceInfoPaymentOrder));
        priceTotalPostPaymentOrder.setText(dataPrice.getTotalPostText() + context.getString(R.string.fragmentInfoOrderClient_textView_passPriceInfoPaymentOrder));
        priceTotalPaymentOrder.setText(dataPrice.getTotalOrderOffText() + context.getString(R.string.fragmentInfoOrderClient_textView_passPriceInfoPaymentOrder));
        userPricePaymentOrder.setText(dataPrice.getUserPriceUsedText() + context.getString(R.string.fragmentInfoOrderClient_textView_passPriceInfoPaymentOrder));
        totalPaymentOrder.setText(dataPrice.getTotalPaymentText() + context.getString(R.string.fragmentInfoOrderClient_textView_passPriceInfoPaymentOrder));
    }

}
