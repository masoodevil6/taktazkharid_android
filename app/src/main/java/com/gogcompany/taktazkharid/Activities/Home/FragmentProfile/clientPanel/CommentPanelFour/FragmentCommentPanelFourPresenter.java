package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CommentPanelFour;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCommentProductClientPanel;
import com.gogcompany.taktazkharid.models.Login.ModelResultListCommentProductClient;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentCommentPanelFourPresenter implements FragmentCommentPanelFourContract.FragmentCommentPanelFourPresenter {

    FragmentCommentPanelFourContract.FragmentCommentPanelFourView view;
    FragmentCommentPanelFourModel fragmentCommentPanelFourModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    RecyclerViewListCommentProductClientPanel recyclerViewListCommentProductClientPanel;
    int pageSearch = 1;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;
    List<ModelResultListCommentProductClient> listComments;

    Context context;
    View layoutCheckExistNet;
    public FragmentCommentPanelFourPresenter(Context context , View layoutCheckExistNet){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        handler = new Handler();
    }

    @Override
    public void onAttach(FragmentCommentPanelFourContract.FragmentCommentPanelFourView view) {
       this.view = view;
        fragmentCommentPanelFourModel = new FragmentCommentPanelFourModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetListCommentProductClient(true , false);
            }
        });
    }

    private void setOnGetListCommentProductClient(boolean isForStart , boolean existLoading) {
        fragmentCommentPanelFourModel.setOnGetListCommentProductClient(
                pageSearch,
                new FragmentCommentPanelFourModel.OnGetListCommentProductClient() {
                    @Override
                    public void onGetData(List<ModelResultListCommentProductClient> data) {

                        if (isForStart){
                            listComments = data;
                            readyRecyclerViewListCommentProductClientPanel(data);
                        }
                        else {
                            if (existLoading){
                                onGetMoreCommentProduct(data);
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
                });
    }

    private void readyRecyclerViewListCommentProductClientPanel(List<ModelResultListCommentProductClient> data) {
        recyclerViewListCommentProductClientPanel =
                new RecyclerViewListCommentProductClientPanel(context, listComments,
                        new RecyclerViewListCommentProductClientPanel.OnCLickItemCommentProduct() {
                            @Override
                            public void onClickItem(String productNum) {
                                intentBetweenActivity.goSubmitNewCommentProduct(productNum);
                            }
                        });

        boolean existComment = true;
        if (data.size() == 0){
            existComment = false;
        }
        view.readyRecyclerViewListCommentProductClientPanel(existComment , recyclerViewListCommentProductClientPanel);
    }

    @Override
    public void startGetMoreCommentPanel(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listComments.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreCommentProduct();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreCommentProduct() {
        listComments.add(null);
        recyclerViewListCommentProductClientPanel.notifyItemInserted(listComments.size() - 1);

        ////
        pageSearch ++;
        setOnGetListCommentProductClient(false , true);
    }

    private void onGetMoreCommentProduct(List<ModelResultListCommentProductClient> data) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listComments.remove(listComments.size() - 1);
                int scrollPosition = listComments.size();
                recyclerViewListCommentProductClientPanel.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);
    }

    private void completeGetData(List<ModelResultListCommentProductClient> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listComments.addAll(listComments.size() , data);
            recyclerViewListCommentProductClientPanel.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }


    @Override
    public void onDetach() {
        view = null;
    }
}
