package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitQuestion;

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

public class DialogFragmentSubmitQuestionView extends DialogFragment
        implements DialogFragmentSubmitQuestionContract.DialogFragmentSubmitQuestionView {

    View view;
    DialogFragmentSubmitQuestionPresenter dialogFragmentSubmitQuestionPresenter;

    ImageView btnBack;
    TextView titleProduct;
    EditText questionProduct;
    CardView btnSubmitQuestionProduct;

    String productNum;
    String productTitle;
    public DialogFragmentSubmitQuestionView(String productNum , String productTitle){
        this.productNum = productNum;
        this.productTitle = productTitle;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_submit_question , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_dialogFragmentSubmitQuestion_btnBack);
        titleProduct = (TextView) view.findViewById(R.id.textView_dialogFragmentSubmitQuestion_titleProduct);
        questionProduct = (EditText) view.findViewById(R.id.editView_dialogFragmentSubmitQuestion_questionProduct);
        btnSubmitQuestionProduct = (CardView) view.findViewById(R.id.cardView_dialogFragmentSubmitQuestion_btnSubmitQuestionProduct);
    }

    private void preparationMVP() {
        dialogFragmentSubmitQuestionPresenter = new DialogFragmentSubmitQuestionPresenter(getContext() , productNum );
        dialogFragmentSubmitQuestionPresenter.onAttach(this);
    }

    private void actionPage() {
        titleProduct.setText(productTitle);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        btnSubmitQuestionProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogFragmentSubmitQuestionPresenter.submitQuestionProduct(questionProduct.getText().toString());
            }
        });
    }

    @Override
    public void completeSubmitQuestionProduct() {
        dismiss();
    }

    @Override
    public void onDestroy() {
        dialogFragmentSubmitQuestionPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

}
