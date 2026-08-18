package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentComents;

import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsComments;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentCommentsContract {
    interface DialogFragmentCommentsView extends BaseView{
        void readyRecyclerViewListParamsComments(RecyclerViewListParamsComments recyclerViewListParamsComments);
        void readyRecyclerViewListCommentProduct(RecyclerViewListCommentProduct recyclerViewListCommentProduct);
    }
    interface DialogFragmentCommentsPresenter extends BasePresenter<DialogFragmentCommentsView>{
        void onClickItemSortComment(int itemNum);
        void startGetMoreCommentProduct(NestedScrollView v, int scrollY, int oldScrollY);
    }
}
