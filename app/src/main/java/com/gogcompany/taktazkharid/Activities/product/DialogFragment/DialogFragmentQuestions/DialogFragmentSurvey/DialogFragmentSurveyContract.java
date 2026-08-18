package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentSurvey;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionSurveyProduct;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentSurveyContract {
    interface DialogFragmentSurveyView extends BaseView{
        void readyRecyclerViewListQuestionSurveyProduct(
                RecyclerViewListQuestionSurveyProduct recyclerViewListQuestionSurveyProduct ,
                String categoryTitle,
                int isDisableSurvey);
        void resetDialogFragmentSurveyProduct();
    }
    interface DialogFragmentSurveyPresenter extends BasePresenter<DialogFragmentSurveyView>{
        void submitSurveyProduct();
    }
}
