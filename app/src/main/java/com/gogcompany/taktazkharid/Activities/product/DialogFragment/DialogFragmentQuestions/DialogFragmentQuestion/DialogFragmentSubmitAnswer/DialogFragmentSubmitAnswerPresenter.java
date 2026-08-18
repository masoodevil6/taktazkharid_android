package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitAnswer;

import android.content.Context;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;

public class DialogFragmentSubmitAnswerPresenter implements DialogFragmentSubmitAnswerContract.DialogFragmentSubmitAnswerPresenter {

    DialogFragmentSubmitAnswerContract.DialogFragmentSubmitAnswerView view;
    DialogFragmentSubmitAnswerModel dialogFragmentSubmitAnswerModel;

    Context context;
    int questionId;
    public DialogFragmentSubmitAnswerPresenter(Context context , int questionId){
        this.context = context;
        this.questionId = questionId;
    }

    @Override
    public void onAttach(DialogFragmentSubmitAnswerContract.DialogFragmentSubmitAnswerView view) {
        this.view = view;
        dialogFragmentSubmitAnswerModel = new DialogFragmentSubmitAnswerModel(context , questionId);
    }

    @Override
    public void submitAnswerQuestionProduct(String answerText) {

        if (answerText.equals("")){
            Toast.makeText(context , context.getString(R.string.errorSubmitAnswerOrQuestionProduct) , Toast.LENGTH_SHORT).show();
        }
        else {
            dialogFragmentSubmitAnswerModel.setOnSubmitNewAnswerQuestionProduct(answerText, new DialogFragmentSubmitAnswerModel.OnSubmitNewAnswerQuestionProduct() {
                @Override
                public void getData(int data) {
                    Toast.makeText(context , context.getString(R.string.succSubmitAnswerQuestionProduct) , Toast.LENGTH_SHORT).show();
                    view.completeSubmitAnswerQuestionProduct();
                }

                @Override
                public void getError() {
                    Toast.makeText(context , context.getString(R.string.errorSubmitAnswerQuestionProduct) , Toast.LENGTH_SHORT).show();
                }
            });
        }

    }

    @Override
    public void onDetach() {
        view = null;
    }
}
