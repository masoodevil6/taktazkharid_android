package com.gogcompany.taktazkharid.Activities.ComparisionProduct;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParentProductComparision;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListProductForComparision;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface ComparisionProductContract {
    interface ComparisionProductView extends BaseView{
        void getErrorAndGotoLastActivity();
        void readyRecyclerViewListProductForComparision(RecyclerViewListProductForComparision recyclerViewListProductForComparision);
        void readyRecyclerViewListParentProductComparision(RecyclerViewListParentProductComparision recyclerViewListParentProductComparision);
    }
    interface ComparisionProductPresenter extends BasePresenter<ComparisionProductView>{
        void showDialogFragmentListProductComparision();
    }
}
