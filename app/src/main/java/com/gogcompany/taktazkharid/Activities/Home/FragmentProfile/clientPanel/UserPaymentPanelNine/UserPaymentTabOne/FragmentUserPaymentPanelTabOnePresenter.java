package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne;

import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPaymentActive;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultListPaymentClient;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.util.List;

public class FragmentUserPaymentPanelTabOnePresenter implements FragmentUserPaymentPanelTabOneContract.FragmentUserPaymentPanelTabOnePresenter {

    FragmentUserPaymentPanelTabOneContract.FragmentUserPaymentPanelTabOneView view;
    FragmentUserPaymentPanelTabOneModel fragmentUserPaymentPanelModel;

    PublicCode publicCode;
    ButtonSubmitData BtnUserPayment;
    LoadingDataLayout loadingDataLayout;

    String bank= "";
    int userPrice = 0;

    Context context;
    View checkNet;
    public FragmentUserPaymentPanelTabOnePresenter(Context context , View checkNet , View viewBtnUserPayment){
        this.context = context;
        this.checkNet = checkNet;
        publicCode = PublicCode.getInstance();

        BtnUserPayment = new ButtonSubmitData(
                viewBtnUserPayment,
                context.getString(R.string.fragmentUserPaymentPanel_textView_titleBtnPayment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        doUserPaymentFromBanks();
                    }
                });
    }


    @Override
    public void onAttach(FragmentUserPaymentPanelTabOneContract.FragmentUserPaymentPanelTabOneView view) {
        this.view = view;
        fragmentUserPaymentPanelModel = new FragmentUserPaymentPanelTabOneModel(context);

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getListPaymentActive();
            }
        });
    }

    private void getListPaymentActive() {
        fragmentUserPaymentPanelModel.setOnGetListPaymentActive(new FragmentUserPaymentPanelTabOneModel.OnGetListPaymentActive() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onGetData(List<ModelResultListPaymentClient> data ,  int valUserPrice) {
                userPrice = valUserPrice;
                readyRecyclerViewListPaymentActive(data);
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void readyRecyclerViewListPaymentActive(List<ModelResultListPaymentClient> data) {

        RecyclerViewListPaymentActive recyclerViewListPaymentActive =
                new RecyclerViewListPaymentActive(context, data,
                        new RecyclerViewListPaymentActive.OnClickItemPayment() {
                            @Override
                            public void onClickItemPayment(String bankIdName) {
                                bank = bankIdName;
                            }
                        });

        boolean existPaymentActive = false;
        if (data.size() > 0){
            existPaymentActive = true;
        }

        view.readyRecyclerViewListPaymentActive(existPaymentActive , recyclerViewListPaymentActive);

        onChangeRequestPriceClient(1000);
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onChangeRequestPriceClient(int requestPrice) {

        String valRequestPrice = "0";
        String valTotalPrice =  "0";
        if (requestPrice > 0){
            valRequestPrice = publicCode.numberFormat(requestPrice);
        }
        if ((userPrice+requestPrice) > 0){
            valTotalPrice =  publicCode.numberFormat(userPrice+requestPrice);
        }

        view.getChangeValRequestPaymentClient(valRequestPrice , valTotalPrice);
    }

    private void doUserPaymentFromBanks() {

    }

    @Override
    public void onDetach() {
        view = null;
    }
}
