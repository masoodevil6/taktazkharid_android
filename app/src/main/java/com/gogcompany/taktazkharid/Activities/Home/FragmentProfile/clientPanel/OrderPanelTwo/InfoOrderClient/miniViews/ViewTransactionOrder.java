package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultBankTransInDataOrderClient;

public class ViewTransactionOrder {

    TextView numTransInfoTransactionOrder , paymentInfoTransactionOrder , dateInfoTransactionOrder ,
            resultInfoTransactionOrder , titleMsgInfoTransactionOrder , resultMsgInfoTransactionOrder;

    Context context;
    public ViewTransactionOrder(Context context , View view){
        this.context = context;

        numTransInfoTransactionOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_numTransInfoTransactionOrder);
        paymentInfoTransactionOrder = (TextView) view.findViewById(R.id.fragmentInfoOrderClient_textView_paymentInfoTransactionOrder);
        dateInfoTransactionOrder = (TextView) view.findViewById(R.id.fragmentInfoOrderClient_textView_dateInfoTransactionOrder);
        resultInfoTransactionOrder = (TextView) view.findViewById(R.id.fragmentInfoOrderClient_textView_resultInfoTransactionOrder);
        titleMsgInfoTransactionOrder = (TextView) view.findViewById(R.id.fragmentInfoOrderClient_textView_titleMsgInfoTransactionOrder);
        resultMsgInfoTransactionOrder = (TextView) view.findViewById(R.id.fragmentInfoOrderClient_textView_resultMsgInfoTransactionOrder);
    }

    public void setValueTransactionOrder(ModelResultBankTransInDataOrderClient infoTrans){
        numTransInfoTransactionOrder.setText(infoTrans.getBankTransText());
        paymentInfoTransactionOrder.setText(infoTrans.getBankTransAmount() + context.getString(R.string.fragmentInfoOrderClient_textView_passPaymentTransactionOrder));
        dateInfoTransactionOrder.setText(infoTrans.getBankTransTime());
        if (infoTrans.getBankTransResult() == 1){
            resultInfoTransactionOrder.setText(context.getString(R.string.fragmentInfoOrderClient_textView_valueEnablePaymentResultInfoTransactionOrder));
        }
        else {
            resultInfoTransactionOrder.setText(context.getString(R.string.fragmentInfoOrderClient_textView_valueDisablePaymentResultInfoTransactionOrder));
        }
        titleMsgInfoTransactionOrder.setText(infoTrans.getBankTransTitle());
        resultMsgInfoTransactionOrder.setText(infoTrans.getBankTransText());
    }
}
