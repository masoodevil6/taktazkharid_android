package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepOne;

import android.content.Context;
import android.view.View;

import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepOne;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategory;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;


public class FragmentCategoryStepOnePresenter implements FragmentCategoryStepOneContract.FragmentCategoryStepOnePresenter{

    LoadingDataLayout loadingDataLayout;

    FragmentCategoryStepOneContract.FragmentCategoryStepOneView view;
    FragmentCategoryStepOneModel fragmentCategoryStepOneModel;

    Context context;
    View viewListNav;
    View layoutCheckExistNet;
    public FragmentCategoryStepOnePresenter(Context context , View viewListNav ,  View layoutCheckExistNet){
        this.context = context;
        this.viewListNav = viewListNav;
        this.layoutCheckExistNet = layoutCheckExistNet;
    }

    @Override
    public void onAttach(FragmentCategoryStepOneContract.FragmentCategoryStepOneView view) {
        this.view = view;
        fragmentCategoryStepOneModel = new FragmentCategoryStepOneModel();

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataCategoruStepOne();
            }
        });
    }

    private void getDataCategoruStepOne() {
        fragmentCategoryStepOneModel.setOnGetDataCategoryStepOne(new FragmentCategoryStepOneModel.OnGetDataCategoryStepOne() {
            @Override
            public void onGetData(ModelResultCategory data) {
                new LayoutListNav(context , viewListNav , data.getListNav());

                RecyclerViewParentCategoryStepOne recyclerViewParentCategoryStepOne =
                        new RecyclerViewParentCategoryStepOne(context, data.getCategories(), new RecyclerViewParentCategoryStepOne.OnClickItemChildCategory() {
                            @Override
                            public void onCategoryClick(int categoryId) {
                                view.setOnClickItemChildCategory(categoryId);
                            }
                        });
                view.setOnGetAdapterCategory(recyclerViewParentCategoryStepOne);
                loadingDataLayout.finishLoadingData();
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
