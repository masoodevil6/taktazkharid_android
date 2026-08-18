package com.gogcompany.taktazkharid.Activities.SearchProduct;

import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListProductSearchProduct;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface SearchProductContract {
    interface SearchProductView extends BaseView{
        void onGetTitleClickItemPopupMenuSort(String itemTitle);
        void clearTextSearchProduct();
        void setNumProductGet(int num);
        void readyListProductOnGetServer(RecyclerViewListProductSearchProduct recyclerViewListProductSearchProduct);
        void completeLoadingMoreDataProduct();
        void getNumFilterForSearch(int countFilter);
    }
    interface SearchProductPresenter extends BasePresenter<SearchProductView>{
        void onClickBtnSort();
        void onClickDeleteAllFilter();
        void doSearchProduct(String searchProduct);
        void onClickOpenDialogListComparision(FragmentManager fragmentManager);
        void onGetMoreProductLoading();
    }
}
