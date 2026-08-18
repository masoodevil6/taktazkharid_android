package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitQuestion;

import android.content.Context;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;

public class DialogFragmentSubmitQuestionPresenter implements DialogFragmentSubmitQuestionContract.DialogFragmentSubmitQuestionPresenter {

    DialogFragmentSubmitQuestionContract.DialogFragmentSubmitQuestionView view;
    DialogFragmentSubmitQuestionModel dialogFragmentSubmitQuestionModel;

    Context context;
    String productNum;
    public DialogFragmentSubmitQuestionPresenter(Context context , String productNum){
        this.context = context;
        this.productNum = productNum;
    }

    @Override
    public void onAttach(DialogFragmentSubmitQuestionContract.DialogFragmentSubmitQuestionView view) {
        this.view = view;
        dialogFragmentSubmitQuestionModel = new DialogFragmentSubmitQuestionModel(context , productNum);
    }

    @Override
    public void submitQuestionProduct(String questionText) {
        if (questionText.equals("")){
            Toast.makeText(context , context.getString(R.string.errorSubmitAnswerOrQuestionProduct) , Toast.LENGTH_SHORT).show();
        }
        else {
            dialogFragmentSubmitQuestionModel.setOnSubmitNewQuestionProduct(questionText, new DialogFragmentSubmitQuestionModel.OnSubmitNewQuestionProduct() {
                @Override
                public void getData(int data) {
                    Toast.makeText(context , context.getString(R.string.succSubmitQuestionProduct) , Toast.LENGTH_SHORT).show();
                    view.completeSubmitQuestionProduct();
                }

                @Override
                public void getError() {
                    Toast.makeText(context , context.getString(R.string.errorSubmitQuestionProduct) , Toast.LENGTH_SHORT).show();
                }
            });
        }

    }

    @Override
    public void onDetach() {
        view = null;
    }
}
