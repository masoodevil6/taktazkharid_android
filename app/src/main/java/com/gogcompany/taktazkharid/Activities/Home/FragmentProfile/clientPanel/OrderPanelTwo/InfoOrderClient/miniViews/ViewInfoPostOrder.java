package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultAddressInDataOrderClient;

public class ViewInfoPostOrder {

    TextView typePostInfoPostOrder , titleClientPostInfoPostOrder ,  clientPostInfoPostOrder , phonePostInfoPostOrder ,
            cityPostInfoPostOrder , codePostPostInfoPostOrder , addressPostInfoPostOrder;

    Context context;
    public ViewInfoPostOrder(Context context , View view){
        this.context = context;
        typePostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_typePostInfoPostOrder);
        titleClientPostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_titleClientPostInfoPostOrder);
        clientPostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_clientPostInfoPostOrder);
        phonePostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_phonePostInfoPostOrder);
        cityPostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_cityPostInfoPostOrder);
        codePostPostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_codePostPostInfoPostOrder);
        addressPostInfoPostOrder = (TextView) view.findViewById(R.id.textView_layoutStatusOrderClient_addressPostInfoPostOrder);
    }

    public void setValuePostOrder(ModelResultAddressInDataOrderClient dataAddress){
        typePostInfoPostOrder.setText(dataAddress.getOrderAddressTypeTitle());
        if (dataAddress.getOrderAddressType() == 1){
            titleClientPostInfoPostOrder.setText(context.getString(R.string.fragmentInfoOrderClient_textView_titlePersonClientInfoPostOrder));
        }
        else {
            titleClientPostInfoPostOrder.setText(context.getString(R.string.fragmentInfoOrderClient_textView_titleStoreClientInfoPostOrder));
        }
        clientPostInfoPostOrder.setText(dataAddress.getOrderAddressFamily());
        phonePostInfoPostOrder.setText(dataAddress.getOrderAddressPhone());
        cityPostInfoPostOrder.setText(dataAddress.getCityName() + " / " + dataAddress.getCityPartName());
        codePostPostInfoPostOrder.setText(dataAddress.getCityCodePost());
        addressPostInfoPostOrder.setText(dataAddress.getOrderAddress());
    }

}
