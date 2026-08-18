package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepOne;

import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepOne;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentCategoryStepOneContract {
    interface FragmentCategoryStepOneView extends BaseView{
        void setOnGetAdapterCategory(RecyclerViewParentCategoryStepOne adapterCategory);
        void setOnClickItemChildCategory(int categoryId);
    }
    interface FragmentCategoryStepOnePresenter extends BasePresenter<FragmentCategoryStepOneView>{

    }
}
