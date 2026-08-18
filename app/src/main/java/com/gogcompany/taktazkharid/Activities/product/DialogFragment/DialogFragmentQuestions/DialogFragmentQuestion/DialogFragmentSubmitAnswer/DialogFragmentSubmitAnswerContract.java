package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitAnswer;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentSubmitAnswerContract {
    interface DialogFragmentSubmitAnswerView extends BaseView{
        void completeSubmitAnswerQuestionProduct();
    }
    interface DialogFragmentSubmitAnswerPresenter extends BasePresenter<DialogFragmentSubmitAnswerView>{
        void submitAnswerQuestionProduct(String answerText);
    }
}
