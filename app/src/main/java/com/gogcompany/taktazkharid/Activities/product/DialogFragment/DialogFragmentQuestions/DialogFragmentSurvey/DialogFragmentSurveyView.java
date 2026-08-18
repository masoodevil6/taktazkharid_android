package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentSurvey;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionSurveyProduct;


public class DialogFragmentSurveyView extends DialogFragment
        implements DialogFragmentSurveyContract.DialogFragmentSurveyView {

    View view;
    DialogFragmentSurveyPresenter dialogFragmentSurveyPresenter;

    ImageView btnBack;
    TextView titleCategorySurvey;
    RecyclerView listQuestionSurvey;
    View checkNet;
    CardView btnSubmitSurvey;


    int categoryId;
    OnResetDialogFragmentSurveyProduct onResetDialogFragmentSurveyProduct;
    public DialogFragmentSurveyView(int categoryId , OnResetDialogFragmentSurveyProduct onResetDialogFragmentSurveyProduct){
        this.categoryId = categoryId;
        this.onResetDialogFragmentSurveyProduct = onResetDialogFragmentSurveyProduct;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_survey_product , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentDialogSurveyProduct_btnBack);
        titleCategorySurvey = (TextView) view.findViewById(R.id.textView_fragmentDialogSurveyProduct_titleCategorySurvey);
        listQuestionSurvey = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentDialogSurveyProduct_listQuestionSurvey);
        checkNet = (View) view.findViewById(R.id.layout_fragmentDialogSurveyProduct_checkNet);
        btnSubmitSurvey = (CardView) view.findViewById(R.id.cardView_fragmentDialogSurveyProduct_btnSubmitSurvey);
    }

    private void preparationMVP() {
        dialogFragmentSurveyPresenter = new DialogFragmentSurveyPresenter(getContext() , categoryId , checkNet);
        dialogFragmentSurveyPresenter.onAttach(this);
    }

    private void actionPage() {


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        btnSubmitSurvey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogFragmentSurveyPresenter.submitSurveyProduct();
            }
        });
    }


    @Override
    public void readyRecyclerViewListQuestionSurveyProduct(
            RecyclerViewListQuestionSurveyProduct recyclerViewListQuestionSurveyProduct,
            String categoryTitle,
            int isDisableSurvey) {

        titleCategorySurvey.setText(categoryTitle);

        if (isDisableSurvey == 1){
            btnSubmitSurvey.setVisibility(View.GONE);
        }

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listQuestionSurvey.setLayoutManager(linearLayoutManager);
        listQuestionSurvey.setAdapter(recyclerViewListQuestionSurveyProduct);
    }

    @Override
    public void resetDialogFragmentSurveyProduct() {
        dismiss();
        onResetDialogFragmentSurveyProduct.onResetDialog();
    }

    public interface OnResetDialogFragmentSurveyProduct{
        void onResetDialog();
    }

    @Override
    public void onDestroy() {
        dialogFragmentSurveyPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

}
