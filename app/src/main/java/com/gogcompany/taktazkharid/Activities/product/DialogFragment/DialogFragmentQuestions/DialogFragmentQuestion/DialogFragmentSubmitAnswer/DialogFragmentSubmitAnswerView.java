package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitAnswer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import com.gogcompany.taktazkharid.R;

public class DialogFragmentSubmitAnswerView extends DialogFragment
        implements DialogFragmentSubmitAnswerContract.DialogFragmentSubmitAnswerView {

    View view;
    DialogFragmentSubmitAnswerPresenter dialogFragmentSubmitAnswerPresenter;

    ImageView btnBack;
    TextView titleProduct , textQuestion;
    EditText answerQuestionProduct;
    CardView btnSubmitAnswerQuestionProduct;

    int questionId;
    String productTitle;
    String questionText;
    public DialogFragmentSubmitAnswerView(int questionId ,String productTitle, String questionText){
        this.questionId = questionId;
        this.productTitle = productTitle;
        this.questionText = questionText;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_submit_answer_question , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_dialogFragmentSubmitAnswerQuestion_btnBack);
        titleProduct = (TextView) view.findViewById(R.id.textView_dialogFragmentSubmitAnswerQuestion_titleProduct);
        textQuestion = (TextView) view.findViewById(R.id.textView_dialogFragmentSubmitAnswerQuestion_textQuestion);
        answerQuestionProduct = (EditText) view.findViewById(R.id.editView_dialogFragmentSubmitAnswerQuestion_answerQuestionProduct);
        btnSubmitAnswerQuestionProduct = (CardView) view.findViewById(R.id.cardView_dialogFragmentSubmitAnswerQuestion_btnSubmitAnswerQuestionProduct);
    }

    private void preparationMVP() {
        dialogFragmentSubmitAnswerPresenter = new DialogFragmentSubmitAnswerPresenter(getContext() , questionId);
        dialogFragmentSubmitAnswerPresenter.onAttach(this);
    }

    private void actionPage() {
        titleProduct.setText(productTitle);
        textQuestion.setText(questionText);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        btnSubmitAnswerQuestionProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogFragmentSubmitAnswerPresenter.submitAnswerQuestionProduct(answerQuestionProduct.getText().toString());
            }
        });
    }

    @Override
    public void completeSubmitAnswerQuestionProduct() {
        dismiss();
    }

    @Override
    public void onDestroy() {
        dialogFragmentSubmitAnswerPresenter.onDetach();
        super.onDestroy();
    }


    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }
}
