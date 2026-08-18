package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentSurvey;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelItemSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListQuestionSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultSurveyProduct;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.ArrayList;
import java.util.List;

public class DialogFragmentSurveyPresenter implements DialogFragmentSurveyContract.DialogFragmentSurveyPresenter {

    DialogFragmentSurveyContract.DialogFragmentSurveyView view;
    DialogFragmentSurveyModel dialogFragmentSurveyModel;

    LoadingDataLayout loadingDataLayout;
    List<ModelItemSurveyProduct> requestSurvey;

    Context context;
    int categoryId;
    View checkNet;
    public DialogFragmentSurveyPresenter(Context context , int categoryId , View checkNet){
        this.context = context;
        this.categoryId = categoryId;
        this.checkNet = checkNet;
        requestSurvey = new ArrayList<>();
    }


    @Override
    public void onAttach(DialogFragmentSurveyContract.DialogFragmentSurveyView view) {
        this.view = view;
        dialogFragmentSurveyModel = new DialogFragmentSurveyModel(context , categoryId);

        loadingDataLayout = new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getListSurveyProduct();
            }
        });
    }

    private void getListSurveyProduct() {
        dialogFragmentSurveyModel.setOnGetListSurveyCategory(new DialogFragmentSurveyModel.OnGetListSurveyCategory() {
            @Override
            public void getData(ModelResultSurveyProduct data) {

                List<ModelResultListQuestionSurveyProduct> listQuestionAndAnswer = data.getListQuestionAndAnswer();
                int isDisableSurvey = data.getIsDisableSurvey();
                String titleParentCategory = data.getTitleParentCategory();

                for (int i=0 ; i<listQuestionAndAnswer.size() ; i++){
                    ModelItemSurveyProduct itemRequest = new ModelItemSurveyProduct();
                    itemRequest.setId_question(listQuestionAndAnswer.get(i).getSurveyQuestionId());
                    requestSurvey.add(itemRequest);
                }

                readyRecyclerViewListQuestionSurveyProduct(listQuestionAndAnswer , titleParentCategory , isDisableSurvey);
                loadingDataLayout.finishLoadingData();

            }

            @Override
            public void getError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }


    private void readyRecyclerViewListQuestionSurveyProduct(List<ModelResultListQuestionSurveyProduct> data , String titleParentCategory , int isDisableSurvey) {

        RecyclerViewListQuestionSurveyProduct recyclerViewListQuestionSurveyProduct =
                new RecyclerViewListQuestionSurveyProduct(context, data, isDisableSurvey,
                        new RecyclerViewListQuestionSurveyProduct.OnClickItemAnswerSurvey() {
                            @Override
                            public void onClickItem(int questionSurveyId, int answerSurveyId) {
                                setItemSurveySelectedInListRequest(questionSurveyId , answerSurveyId);
                            }
                        });

        view.readyRecyclerViewListQuestionSurveyProduct(recyclerViewListQuestionSurveyProduct , titleParentCategory ,  isDisableSurvey);
    }

    private void setItemSurveySelectedInListRequest(int questionSurveyId, int answerSurveyId){
        for (int i=0 ; i< requestSurvey.size() ; i++){
            if (requestSurvey.get(i).getId_question() == questionSurveyId){
                requestSurvey.get(i).setId_answer(answerSurveyId);
                break;
            }
        }
    }

    @Override
    public void submitSurveyProduct() {
        dialogFragmentSurveyModel.setOnSubmitSurveyCategory(requestSurvey,
                new DialogFragmentSurveyModel.OnSubmitSurveyCategory() {
            @Override
            public void getData() {
                Toast.makeText(context , context.getString(R.string.succSubmitSurveyProduct) , Toast.LENGTH_SHORT).show();
                view.resetDialogFragmentSurveyProduct();
            }

            @Override
            public void getError() {
                Toast.makeText(context , context.getString(R.string.errorSubmitSurveyProduct) , Toast.LENGTH_SHORT).show();
            }
        });
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
