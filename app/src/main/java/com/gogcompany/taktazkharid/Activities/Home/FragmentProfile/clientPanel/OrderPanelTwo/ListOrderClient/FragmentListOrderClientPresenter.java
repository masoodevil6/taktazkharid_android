package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.ListOrderClient;

import android.content.Context;
import android.graphics.Paint;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListOrderClient;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultSearchListOrderClient;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.ArrayList;
import java.util.List;

public class FragmentListOrderClientPresenter implements FragmentListOrderClientContract.FragmentListOrderClientPresenter {

    FragmentListOrderClientModel fragmentListOrderClientModel;
    FragmentListOrderClientContract.FragmentListOrderClientView view;

    ButtonSubmitData buttonSearchResOrderClient;
    LoadingDataLayout loadingDataLayout;

    int pageOrder = 1;
    List<ModelResultSearchListOrderClient> listOrders;
    Handler handler;
    RecyclerViewListOrderClient recyclerViewListOrderClient;
    boolean loadingMoreData = true;
    boolean completeLoadingMoreData = false;

    Context context;
    View checkNet;
    String resNumOrder;
    public FragmentListOrderClientPresenter(Context context , String resNumOrder, View checkNet, View btnSearchResOrder){
        this.context = context;
        this.resNumOrder = resNumOrder;
        this.checkNet = checkNet;
        listOrders = new ArrayList<>();
        handler = new Handler();

        buttonSearchResOrderClient = new ButtonSubmitData(
                btnSearchResOrder,
                context.getString(R.string.fragmentListOrderClient_textView_titleBtnSearchOrder),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        searchResOrderClient();
                    }
                });
    }


    @Override
    public void onAttach(FragmentListOrderClientContract.FragmentListOrderClientView view) {
        this.view = view;
        fragmentListOrderClientModel = new FragmentListOrderClientModel(context);

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                searchStateResInput();
            }
        });
    }

    private void searchStateResInput(){
        if (resNumOrder.equals("")){
            getNewListOrderClient(true , false);
        }
        else {
            doSearchResOrderClient(resNumOrder , true);
        }
    }



    private void  getNewListOrderClient(boolean isForStart , boolean existLoading){
        fragmentListOrderClientModel.setOnGetListOrderClient(
                pageOrder,
                new FragmentListOrderClientModel.OnGetListOrderClient() {
                    @Override
                    public void onGetData(List<ModelResultSearchListOrderClient> data) {

                        if (isForStart){
                            listOrders = data;
                            readyRecyclerViewListOrderClient(data);
                        }
                        else {
                            if (existLoading){
                                onGetMoreOrderClient(data);
                            }
                            else {
                                completeGetData(data);
                            }
                        }


                        readyRecyclerViewListOrderClient(data);

                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                }
        );
    }

    private void readyRecyclerViewListOrderClient(List<ModelResultSearchListOrderClient> data) {
        recyclerViewListOrderClient = new RecyclerViewListOrderClient(context, data,
                new RecyclerViewListOrderClient.OnClickItemOrder() {
                    @Override
                    public void onClickOrder(String resOrder) {
                        gotoSearchResOrderClient(resOrder);
                    }
                });
        view.readyRecyclerViewListOrderClient(data.size() , recyclerViewListOrderClient);
    }


    @Override
    public void startGetMoreOrderClient(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listOrders.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreOrderClient();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreOrderClient() {
        listOrders.add(null);
        recyclerViewListOrderClient.notifyItemInserted(listOrders.size() - 1);

        ////
        pageOrder ++;
        getNewListOrderClient(false , true);
    }

    private void onGetMoreOrderClient(List<ModelResultSearchListOrderClient> data) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listOrders.remove(listOrders.size() - 1);
                int scrollPosition = listOrders.size();
                recyclerViewListOrderClient.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);

    }

    private void completeGetData(List<ModelResultSearchListOrderClient> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listOrders.addAll(listOrders.size() , data);
            recyclerViewListOrderClient.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }








    private void searchResOrderClient() {
        String resOrder = view.getInputResOrderSearched();
        gotoSearchResOrderClient(resOrder);
    }

    private void gotoSearchResOrderClient(String resOrder){

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                doSearchResOrderClient(resOrder , false);
            }
        });

    }

    private void doSearchResOrderClient(String resOrder , boolean returnToSearchList){

        fragmentListOrderClientModel.setOnSearchOrderClient(
                resOrder,
                new FragmentListOrderClientModel.OnSearchOrderClient() {
                    @Override
                    public void onGetData(ModelResultDataOrderClient data) {

                        if ( data.getOrder() == null){
                            Toast.makeText(context , context.getString(R.string.errNotExistResOrderClient) , Toast.LENGTH_SHORT).show();
                            loadingDataLayout.finishLoadingData();
                            if (returnToSearchList){
                                getNewListOrderClient(true , false);
                            }
                        }
                        else {
                            view.onGetOrderSelected(data);
                            loadingDataLayout.finishLoadingData();
                        }

                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }


    @Override
    public void onDetach() {
        view = null;
    }
}
