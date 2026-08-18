package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentShowQuestion;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionProduct;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentShowQuestionContract {
    interface DialogFragmentShowQuestionView extends BaseView{
        void readyRecyclerViewListQuestionProduct(RecyclerViewListQuestionProduct recyclerViewListQuestionProduct);
    }
    interface DialogFragmentShowQuestionPresenter extends BasePresenter<DialogFragmentShowQuestionView>{
        void gotoDialogSubmitQuestion();
        void onClickItemSortQuestion(int itemNum);
        void startGetMoreQuestionProduct(LinearLayoutManager linearLayoutManager);
    }
}
