package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews.ViewInfoPaymentOrder;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews.ViewInfoPostOrder;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews.ViewStatusOrder;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.miniViews.ViewTransactionOrder;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPackageBasket;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;

public class FragmentInfoOrderClientPresenter implements FragmentInfoOrderClientContract.FragmentInfoOrderClientPresenter{

    FragmentInfoOrderClientContract.FragmentInfoOrderClientView view;
    FragmentInfoOrderClientModel fragmentInfoOrderClientModel;

    IntentBetweenActivity intentBetweenActivity;

    Context context;
    ModelResultDataOrderClient orderClient;
    View layoutStatusOrderClient , layoutInfoPaymentOrderClient , layoutInfoTransactionOrderClient , layoutInfoPostOrderClient;
    public FragmentInfoOrderClientPresenter(Context context , ModelResultDataOrderClient orderClient ,
                                            View layoutStatusOrderClient ,
                                            View layoutInfoPaymentOrderClient , View layoutInfoTransactionOrderClient , View layoutInfoPostOrderClient){
        this.context = context;
        this.orderClient = orderClient;
        this.layoutStatusOrderClient = layoutStatusOrderClient;
        this.layoutInfoPaymentOrderClient = layoutInfoPaymentOrderClient;
        this.layoutInfoTransactionOrderClient = layoutInfoTransactionOrderClient;
        this.layoutInfoPostOrderClient = layoutInfoPostOrderClient;

        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onAttach(FragmentInfoOrderClientContract.FragmentInfoOrderClientView view) {
        this.view = view;
        fragmentInfoOrderClientModel = new FragmentInfoOrderClientModel(context , orderClient.getOrder().getOrderResNum());

        //// order State
        ViewStatusOrder viewStatusOrder = new ViewStatusOrder(context , layoutStatusOrderClient);
        viewStatusOrder.setStatusOrderClient(orderClient.getOrderState().getOrderStateId());

        //// select status order
        boolean visibleCancelOrPayment = false;
        if (orderClient.getOrderState().getOrderStateId() == 1){
            visibleCancelOrPayment = true;
        }
        view.visibleFormCancelOrPaymentOrderClient(visibleCancelOrPayment);

        /// data payment order
        ViewInfoPaymentOrder viewInfoPaymentOrder = new ViewInfoPaymentOrder(context , layoutInfoPaymentOrderClient);
        viewInfoPaymentOrder.setValueInfoPaymentOrder(orderClient.getOrder().getOrderResNum() , orderClient.getDataPrice());

        //// data transaction order
        ViewTransactionOrder viewTransactionOrder = new ViewTransactionOrder(context , layoutInfoTransactionOrderClient);
        viewTransactionOrder.setValueTransactionOrder(orderClient.getInfoTrans());

        //// data post order
        ViewInfoPostOrder viewInfoPostOrder = new ViewInfoPostOrder(context , layoutInfoPostOrderClient);
        viewInfoPostOrder.setValuePostOrder(orderClient.getAddress());

        //// user comment order
        boolean visibleUserComment= false;
        if (orderClient.getOrderState().getOrderStateId() == 4){
            visibleUserComment = true;
        }
        view.visibleFormUserCimmentOrderClient( visibleUserComment , orderClient.getOrderComment());

        /// ready RecyclerViewListPackageBasket
        RecyclerViewListPackageBasket recyclerViewListPackageBasket = new RecyclerViewListPackageBasket(context , orderClient.getPackageOrder());
        view.readyRecyclerViewListPackageBasket(recyclerViewListPackageBasket);
    }

    @Override
    public void onClickCancelOrderClient() {
        fragmentInfoOrderClientModel.setOnClickCancelOrderClient(new FragmentInfoOrderClientModel.OnClickCancelOrderClient() {
            @Override
            public void onGetData(int result) {
                Toast.makeText(context , context.getString(R.string.succCancelStatusOrderClient) , Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onGetError() {
                Toast.makeText(context , context.getString(R.string.errorCancelStatusOrderClient) , Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onClickPaymentOrderClient() {
        intentBetweenActivity.goToOrderForPayment(orderClient.getOrder().getOrderResNum());
    }


    @Override
    public void onClickUserCommentOrderClient(String userComment) {
        fragmentInfoOrderClientModel.setOnSubmitUserCommentOrder(
                userComment,
                new FragmentInfoOrderClientModel.OnSubmitUserCommentOrder() {
                    @Override
                    public void onGetData(String data) {
                        Toast.makeText(context , context.getString(R.string.succSubmitUserCommentOrder) , Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorSubmitUserCommentOrder) , Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
