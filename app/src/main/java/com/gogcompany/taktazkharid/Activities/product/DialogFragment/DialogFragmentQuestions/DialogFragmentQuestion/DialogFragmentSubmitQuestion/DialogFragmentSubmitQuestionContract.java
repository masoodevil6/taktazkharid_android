package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitQuestion;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentSubmitQuestionContract {
    interface DialogFragmentSubmitQuestionView extends BaseView{
        void completeSubmitQuestionProduct();
    }
    interface DialogFragmentSubmitQuestionPresenter extends BasePresenter<DialogFragmentSubmitQuestionView>{
        void submitQuestionProduct(String questionText);
    }
}
