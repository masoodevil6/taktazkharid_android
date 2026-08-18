package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MessageClientPanelEight;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListMessageClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultListMessageClient;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.ArrayList;
import java.util.List;

public class FragmentMessageClientPanelPresenter implements FragmentMessageClientPanelContract.FragmentMessageClientPanelPresenter {

    FragmentMessageClientPanelContract.FragmentMessageClientPanelView view;
    FragmentMessageClientPanelModel fragmentMessageClientPanelModel;

    LoadingDataLayout loadingDataLayout;

    RecyclerViewListMessageClient recyclerViewListMessageClient;
    List<ModelResultListMessageClient> listMessages;
    int pageSearch = 1;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;



    Context context;
    View layoutCheckExistNet;
    public FragmentMessageClientPanelPresenter(Context context , View layoutCheckExistNet){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        listMessages = new ArrayList<>();
        handler = new Handler();
    }


    @Override
    public void onAttach(FragmentMessageClientPanelContract.FragmentMessageClientPanelView view) {
        this.view = view;
        fragmentMessageClientPanelModel = new FragmentMessageClientPanelModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetListMessageClient(true , false);
            }
        });
    }

    private void setOnGetListMessageClient(boolean isForStart, boolean existLoading) {

        fragmentMessageClientPanelModel.setOnGetListMessageClient(
                pageSearch,
                new FragmentMessageClientPanelModel.OnGetListMessageClient() {
                    @Override
                    public void onGetData(List<ModelResultListMessageClient> data) {
                        if (isForStart){
                            listMessages = data;
                            readyRecyclerViewListMessageClient(data);
                        }
                        else {
                            if (existLoading){
                                onGetMoreMessageClient(data);
                            }
                            else {
                                completeGetData(data);
                            }
                        }

                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                }
        );

    }

    private void readyRecyclerViewListMessageClient(List<ModelResultListMessageClient> data) {
        recyclerViewListMessageClient = new RecyclerViewListMessageClient(context , data);

        boolean existMessageClient = false;
        if (data.size() > 0){
            existMessageClient = true;
        }
        view.readyRecyclerViewListMessageClient(existMessageClient , recyclerViewListMessageClient);
    }

    @Override
    public void startGetMoreListMessageClient(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listMessages.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreMessageClient();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreMessageClient() {
        listMessages.add(null);
        recyclerViewListMessageClient.notifyItemInserted(listMessages.size() - 1);

        ////
        pageSearch ++;
        setOnGetListMessageClient(false , true);
    }

    private void onGetMoreMessageClient(List<ModelResultListMessageClient> data) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listMessages.remove(listMessages.size() - 1);
                int scrollPosition = listMessages.size();
                recyclerViewListMessageClient.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);
    }

    private void completeGetData(List<ModelResultListMessageClient> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listMessages.addAll(listMessages.size() , data);
            recyclerViewListMessageClient.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }





    @Override
    public void onDetach() {
        view = null;
    }
}
