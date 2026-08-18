package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesArticlePanelSeven;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListArticleFavorites;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultListCodeOffPanel;
import com.gogcompany.taktazkharid.models.Login.ModelResultArticleFavorites;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentFavoritesArticlePanelPresenter implements FragmentFavoritesArticlePanelContract.FragmentFavoritesArticlePanelPresenter {

    FragmentFavoritesArticlePanelContract.FragmentFavoritesArticlePanelView view;
    FragmentFavoritesArticlePanelModel fragmentFavoritesArticlePanelModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    RecyclerViewListArticleFavorites recyclerViewListArticleFavorites;
    List<ModelResultArticleFavorites> listArticles;
    int pageSearch = 1;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;

    Context context;
    View layoutCheckExistNet;
    public FragmentFavoritesArticlePanelPresenter(Context context , View layoutCheckExistNet){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        handler = new Handler();
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }


    @Override
    public void onAttach(FragmentFavoritesArticlePanelContract.FragmentFavoritesArticlePanelView view) {
        this.view = view;
        fragmentFavoritesArticlePanelModel = new FragmentFavoritesArticlePanelModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetListArticleFavoritesClient(0 , true , false);
            }
        });
    }

    private void setOnGetListArticleFavoritesClient(int articleFavoriteIdForDelete , boolean isForStart , boolean existLoading) {

        fragmentFavoritesArticlePanelModel.setActionListFavoritesArticle(
                articleFavoriteIdForDelete, pageSearch,
                new FragmentFavoritesArticlePanelModel.OnGetListArticleFavorites() {
                    @Override
                    public void onGetData(List<ModelResultArticleFavorites> data) {
                        if (isForStart){
                            prepareGetDataRecyclerViewListArticleFavoritesClientPanel(data);
                        }
                        else {
                            if (existLoading){
                                onGetMoreArticleFavorite(data);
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


    private void prepareGetDataRecyclerViewListArticleFavoritesClientPanel(List<ModelResultArticleFavorites> data) {
        listArticles = data;
        readyRecyclerViewListArticleFavorites(data);
    }

    private void readyRecyclerViewListArticleFavorites(List<ModelResultArticleFavorites> data){
        recyclerViewListArticleFavorites = new RecyclerViewListArticleFavorites(
                context, data,
                new RecyclerViewListArticleFavorites.OnClickItemArticleFavorites() {
                    @Override
                    public void onClickItem(String urlArticle) {
                        intentBetweenActivity.goToUrl(urlArticle);
                    }

                    @Override
                    public void onDeleteItem(int ArticleFavoriteId) {
                       setOnGetListArticleFavoritesClient(ArticleFavoriteId , true , false);
                    }
                }
        );

        boolean existArticleFavorites = false;
        if (data.size() > 0){
            existArticleFavorites = true;
        }

        view.readyRecyclerViewListArticleFavorites(existArticleFavorites , recyclerViewListArticleFavorites);
    }

    @Override
    public void startGetMoreListArticleFavoritesPanel(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listArticles.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreArticleFavorite();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreArticleFavorite() {
        listArticles.add(null);
        recyclerViewListArticleFavorites.notifyItemInserted(listArticles.size() - 1);

        ////
        pageSearch ++;
        setOnGetListArticleFavoritesClient(0 , false , true);
    }


    private void onGetMoreArticleFavorite(List<ModelResultArticleFavorites> data) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listArticles.remove(listArticles.size() - 1);
                int scrollPosition = listArticles.size();
                recyclerViewListArticleFavorites.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);
    }

    private void completeGetData(List<ModelResultArticleFavorites> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listArticles.addAll(listArticles.size() , data);
            recyclerViewListArticleFavorites.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }





    @Override
    public void onDetach() {
        view = null;
    }
}
