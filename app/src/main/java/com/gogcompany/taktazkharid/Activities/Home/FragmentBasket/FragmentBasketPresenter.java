package com.gogcompany.taktazkharid.Activities.Home.FragmentBasket;


import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Basket.RecyclerViewListBasketInFirstPage;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetDataBasket;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetFactorBasket;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetInfoPriceBasket;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentBasketPresenter implements FragmentBasketContract.FragmentBasketPresenter {

    FragmentBasketContract.FragmentBasketView view;
    FragmentBasketModel fragmentBasketModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    Context context;
    View checkNet;
    public FragmentBasketPresenter(Context context , View checkNet){
        this.context = context;
        this.checkNet = checkNet;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }


    @Override
    public void onAttach(FragmentBasketContract.FragmentBasketView view) {
        this.view = view;
        fragmentBasketModel = new FragmentBasketModel(context);
        loadingDataLayout=new LoadingDataLayout(context , checkNet);

    }

    @Override
    public void refreshGetDataComment() {
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getOnListBasketClient();
            }
        });
    }

    private void getOnListBasketClient() {
        fragmentBasketModel.setOnGetDataBasketClient(new FragmentBasketModel.OnGetDataBasketClient() {
            @Override
            public void onGetData(ModelResultGetDataBasket data) {
                getDataBasketClient(data);
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }



    private void deleteFromBasket(String productNum , int colorId ){
        fragmentBasketModel.setOnDeleteFromBasket(productNum, colorId,
                new FragmentBasketModel.OnDeleteFromBasket() {
                    @Override
                    public void onGetData(ModelResultGetDataBasket data) {
                        getDataBasketClient(data);
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errDeleteFromBasket) , Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateNumBasket(String productNum , int colorId ,int numBasket ){
        fragmentBasketModel.setOnUpdateNumBasket(productNum, colorId, numBasket,
                new FragmentBasketModel.OnUpdateNumBasket() {
                    @Override
                    public void onGetData(ModelResultGetDataBasket data) {
                        getDataBasketClient(data);
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errUpdateNumBasket) , Toast.LENGTH_SHORT).show();
                    }
                });
    }




    private void getDataBasketClient(ModelResultGetDataBasket data){
        readyRecyclerViewListBasketInFirstPage(data.getFactor());
        view.calculateTotalPriceBasket(data.getInfoPrice());
    }

    private void readyRecyclerViewListBasketInFirstPage(List<ModelResultGetFactorBasket> factor) {

        RecyclerViewListBasketInFirstPage recyclerViewListBasketInFirstPage =
                new RecyclerViewListBasketInFirstPage(context, factor,
                        new RecyclerViewListBasketInFirstPage.OnClickItemBasket() {
                            @Override
                            public void onClickItemBasket(String productNum) {
                                intentBetweenActivity.goProductActivity(productNum);
                            }

                            @Override
                            public void onClickDeleteFromBasket(String productNum , int colorId) {
                                deleteFromBasket(productNum , colorId);
                            }

                            @Override
                            public void onSelectNumProductInBasket(String productNum , int colorId ,int numBasket) {
                                updateNumBasket(productNum , colorId , numBasket);
                            }
                        }
                );

        view.readyRecyclerViewListBasketInFirstPage(factor , recyclerViewListBasketInFirstPage);
    }


    @Override
    public void gotoOrderActivity() {
        intentBetweenActivity.goToOrderActivity();
    }

    @Override
    public void onDetach() {
        this.view = null;
    }
}
