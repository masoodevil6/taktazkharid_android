package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepTwo;

import android.content.Context;
import android.view.View;

import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepTwo;
import com.gogcompany.taktazkharid.models.Product.ModelListSliderProducts;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategory;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithChild;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentCategoryStepTwoPresenter implements FragmentCategoryStepTwoContract.FragmentCategoryStepTwoPresenter {

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    FragmentCategoryStepTwoContract.FragmentCategoryStepTwoView view;
    FragmentCategoryStepTwoModel fragmentCategoryStepTwoModel;

    Context context;
    int categoryId;
    View viewListNav;
    View layoutCheckExistNet;
    public FragmentCategoryStepTwoPresenter(Context context , int categoryId , View viewListNav  ,  View layoutCheckExistNet){
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        this.context = context;
        this.categoryId = categoryId;
        this.viewListNav = viewListNav;
        this.layoutCheckExistNet = layoutCheckExistNet;
    }

    @Override
    public void onAttach(FragmentCategoryStepTwoContract.FragmentCategoryStepTwoView view) {
        this.view = view;
        fragmentCategoryStepTwoModel = new FragmentCategoryStepTwoModel();

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataCategoryStepTwo();
            }
        });


    }

    private void getDataCategoryStepTwo() {
        fragmentCategoryStepTwoModel.setOnGetDataCategoryStepTwo(categoryId, new FragmentCategoryStepTwoModel.OnGetDataCategoryStepTwo() {
            @Override
            public void onGetData(ModelResultCategory data) {
                new LayoutListNav(context , viewListNav , data.getListNav());

                RecyclerViewParentCategoryStepTwo recyclerViewParentCategoryStepTwo =
                        getRecyclerViewParentCategoryStepTwo(data.getCategories());

                RecyclerViewListSliderProduct recyclerViewListSliderProduct =
                        getRecyclerViewListSliderProduct(data.getSliderProduct());

                view.setOnGetAdapterCategory(recyclerViewParentCategoryStepTwo , recyclerViewListSliderProduct);
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }

    private RecyclerViewParentCategoryStepTwo getRecyclerViewParentCategoryStepTwo(List<ModelResultCategoryWithChild> categories) {

        RecyclerViewParentCategoryStepTwo recyclerViewParentCategoryStepTwo =
                new RecyclerViewParentCategoryStepTwo(context, categories, new RecyclerViewParentCategoryStepTwo.OnClickItemChildCategory() {
                    @Override
                    public void onCategoryClick(int categoryId, String type) {
                        if (type.equals("category")){
                            intentBetweenActivity.goSearchProductActivity(3 , categoryId);
                        }
                        else if (type.equals("brand")){
                            intentBetweenActivity.goSearchProductActivity(4 , categoryId);
                        }

                    }
                });

        return recyclerViewParentCategoryStepTwo;
    }

    private RecyclerViewListSliderProduct getRecyclerViewListSliderProduct(List<ModelListSliderProducts> sliderShowProducts) {

        RecyclerViewListSliderProduct recyclerViewListSliderProduct = new RecyclerViewListSliderProduct(
                context, sliderShowProducts, new RecyclerViewListSliderProduct.OnClickProductInSlider() {
            @Override
            public void onClickItem(String productNum) {
                intentBetweenActivity.goProductActivity(productNum);
            }
        });

        return recyclerViewListSliderProduct;
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
