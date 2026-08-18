package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepTwo;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepTwo;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentCategoryStepTwoContract {
    interface FragmentCategoryStepTwoView extends BaseView{
        void setOnGetAdapterCategory(RecyclerViewParentCategoryStepTwo adapterCategory , RecyclerViewListSliderProduct adapterListSliderProduct);
    }
    interface FragmentCategoryStepTwoPresenter extends BasePresenter<FragmentCategoryStepTwoView>{

    }
}
