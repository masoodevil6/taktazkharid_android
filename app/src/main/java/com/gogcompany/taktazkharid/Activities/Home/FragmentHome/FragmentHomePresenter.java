package com.gogcompany.taktazkharid.Activities.Home.FragmentHome;

import android.content.Context;
import android.view.View;

import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewLastArticle;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListNavStepSelection;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewListSocial;
import com.gogcompany.taktazkharid.models.Product.ModelListSliderProducts;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryInfo;
import com.gogcompany.taktazkharid.models.Public.ModelResultHomeActivity;
import com.gogcompany.taktazkharid.models.Public.ModelResultLastArticle;
import com.gogcompany.taktazkharid.models.Public.ModelSocial;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentHomePresenter implements FragmentHomeContract.FragmentHomePresenter {

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    FragmentHomeContract.FragmentHomeView view;
    FragmentHomeModel fragmentHomeModel;

    Context context;
    View layoutCheckExistNet;
    public FragmentHomePresenter(Context context , View layoutCheckExistNet){
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
    }

    @Override
    public void onAttach(FragmentHomeContract.FragmentHomeView view) {
        this.view = view;
        fragmentHomeModel = new FragmentHomeModel();

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getOnGetDataHomeFragment();
            }
        });
    }

    private void getOnGetDataHomeFragment() {
        fragmentHomeModel.getOnGetDataHomeFragment(new FragmentHomeModel.OnGetDataHomeFragment() {
            @Override
            public void onGetData(ModelResultHomeActivity data) {
                getRecyclerViewListNavStepThree(data.getSelectionNavigation().getStep_3());
                getRecyclerViewListNavStepTwo(data.getSelectionNavigation().getStep_2());
                getRecyclerViewListSliderProduct(data.getSliderShowProducts());
                getRecyclerViewListSocial(data.getSocials());
                getRecyclerViewLastArticle(data.getLastArticles());
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }



    private void getRecyclerViewListNavStepThree(List<ModelResultCategoryInfo> step_3) {

        RecyclerViewListNavStepSelection recyclerViewListNavStepSelection = new RecyclerViewListNavStepSelection(
                context, step_3, new RecyclerViewListNavStepSelection.OnClickItemNavStepThree() {
                    @Override
                    public void onClick(int categoryId) {
                        intentBetweenActivity.goSearchProductActivity(3 , categoryId);
                    }
                });

        view.setupRecyclerViewNavStepThree(recyclerViewListNavStepSelection);
    }

    private void getRecyclerViewListNavStepTwo(List<ModelResultCategoryInfo> step_2) {

        RecyclerViewListNavStepSelection recyclerViewListNavStepSelection = new RecyclerViewListNavStepSelection(
                context, step_2, new RecyclerViewListNavStepSelection.OnClickItemNavStepThree() {
                    @Override
                    public void onClick(int categoryId) {
                        intentBetweenActivity.goHomeActivity(2 , categoryId , false , false);
                    }
                });

        view.setupRecyclerViewNavStepTwo(recyclerViewListNavStepSelection);
    }

    private void getRecyclerViewListSliderProduct(List<ModelListSliderProducts> sliderShowProducts) {

        RecyclerViewListSliderProduct recyclerViewListSliderProduct = new RecyclerViewListSliderProduct(
                context, sliderShowProducts, new RecyclerViewListSliderProduct.OnClickProductInSlider() {
                    @Override
                    public void onClickItem(String productNum) {
                        intentBetweenActivity.goProductActivity(productNum);
                    }
                });

        view.setupRecyclerViewListProduct(recyclerViewListSliderProduct);
    }


    private void getRecyclerViewLastArticle(List<ModelResultLastArticle> lastArticles) {
        RecyclerViewLastArticle recyclerViewLastArticle = new RecyclerViewLastArticle(
                context, lastArticles, new RecyclerViewLastArticle.OnClickItemArticleListener() {
                    @Override
                    public void OnClick(String url) {
                        intentBetweenActivity.goToUrl(url);
                    }
                });
        view.setupRecyclerViewLastArticle(recyclerViewLastArticle);
    }

    private void getRecyclerViewListSocial(List<ModelSocial> socials) {
        RecyclerViewListSocial recyclerViewListSocial = new RecyclerViewListSocial(
                context, socials, new RecyclerViewListSocial.OnClickSocialListener() {
                    @Override
                    public void onClick(String url) {
                        intentBetweenActivity.goToUrl(url);
                    }
                });
        view.setupRecyclerViewListSocial(recyclerViewListSocial);
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
