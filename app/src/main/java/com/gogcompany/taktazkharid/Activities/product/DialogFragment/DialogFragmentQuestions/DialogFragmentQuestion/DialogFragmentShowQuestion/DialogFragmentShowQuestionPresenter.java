package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentShowQuestion;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitAnswer.DialogFragmentSubmitAnswerView;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitQuestion.DialogFragmentSubmitQuestionView;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultQuestionProduct;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class DialogFragmentShowQuestionPresenter implements DialogFragmentShowQuestionContract.DialogFragmentShowQuestionPresenter {

    public final String BACK_STACK_SUBMIT_QUESTION_DIALOG_FRAGMENT = "SUBMIT_QUESTION_PRODUCT";
    public final String BACK_STACK_SUBMIT_ANSWER_QUESTION_DIALOG_FRAGMENT = "SUBMIT_ANSWER_QUESTION_PRODUCT";

    DialogFragmentShowQuestionContract.DialogFragmentShowQuestionView view;
    DialogFragmentShowQuestionModel dialogFragmentShowQuestionModel;

    int pageSearch = 1;
    int filterSearch = 0;

    LoadingDataLayout loadingDataLayout;
    List<ModelResultQuestionProduct> listQuestion;
    RecyclerViewListQuestionProduct recyclerViewListQuestionProduct;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;

    Context context;
    String productNum;
    String productTitle;
    View checkNet;
    FragmentManager fragmentManager;
    public DialogFragmentShowQuestionPresenter(Context context , String productNum ,String productTitle, View checkNet , FragmentManager fragmentManager){
        this.context = context;
        this.productNum = productNum;
        this.productTitle = productTitle;
        this.checkNet = checkNet;
        this.fragmentManager = fragmentManager;
        handler = new Handler();
    }


    @Override
    public void onAttach(DialogFragmentShowQuestionContract.DialogFragmentShowQuestionView view) {
        this.view = view;
        dialogFragmentShowQuestionModel = new DialogFragmentShowQuestionModel(context , productNum);

        loadingDataLayout = new LoadingDataLayout(context, checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getNewDataQuestionProductProduct( true , false);
            }
        });
    }

    private void getNewDataQuestionProductProduct(boolean isForStart, boolean existLoading) {
        dialogFragmentShowQuestionModel.setOnGetListQuestionProduct(pageSearch, filterSearch, new DialogFragmentShowQuestionModel.OnGetListQuestionProduct() {
            @Override
            public void getData(List<ModelResultQuestionProduct> data) {

                if (isForStart){
                    listQuestion = data;
                    readyRecyclerViewListQuestionProduct(data);
                }
                else {
                    if (existLoading){
                        onGetMoreQuestionProduct(data);
                    }
                    else {
                        completeGetData(data);
                    }

                }

                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void getError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }





    @Override
    public void onClickItemSortQuestion(int itemNum) {
        if (filterSearch != itemNum){
            filterSearch = itemNum;
            pageSearch = 1;
            completeLoadingMoreData = false;
            this.listQuestion.clear();
            if (handler != null){
                handler.removeCallbacksAndMessages(null);
            }
            recyclerViewListQuestionProduct.notifyDataSetChanged();
            loadingMoreData = true;
            getNewDataQuestionProductProduct(false , false);
        }
    }




    private void readyRecyclerViewListQuestionProduct(List<ModelResultQuestionProduct> data) {
        recyclerViewListQuestionProduct =
                new RecyclerViewListQuestionProduct(context, data, new RecyclerViewListQuestionProduct.OnClickItemQuestion() {
                    @Override
                    public void onClick(int questionId, String questionText) {
                        gotoDialogSubmitAnswerQuestion(questionId, questionText);
                    }
                });
        view.readyRecyclerViewListQuestionProduct(recyclerViewListQuestionProduct);
    }


    @Override
    public void startGetMoreQuestionProduct(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listQuestion.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreCommentProduct();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreCommentProduct() {
        listQuestion.add(null);
        recyclerViewListQuestionProduct.notifyItemInserted(listQuestion.size() - 1);

        ////
        pageSearch ++;
        getNewDataQuestionProductProduct(false , true);
    }


    private void onGetMoreQuestionProduct(List<ModelResultQuestionProduct> data) {

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listQuestion.remove(listQuestion.size() - 1);
                int scrollPosition = listQuestion.size();
                recyclerViewListQuestionProduct.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);
    }

    private void completeGetData(List<ModelResultQuestionProduct> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listQuestion.addAll(listQuestion.size() , data);
            recyclerViewListQuestionProduct.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }






    @Override
    public void gotoDialogSubmitQuestion() {
        DialogFragmentSubmitQuestionView dialogFragmentSubmitQuestionView =
                new DialogFragmentSubmitQuestionView(productNum , productTitle);
        dialogFragmentSubmitQuestionView.show(fragmentManager , BACK_STACK_SUBMIT_QUESTION_DIALOG_FRAGMENT);
    }


    private void gotoDialogSubmitAnswerQuestion(int questionId, String questionText) {

        DialogFragmentSubmitAnswerView dialogFragmentSubmitAnswerView = new DialogFragmentSubmitAnswerView(questionId , productTitle , questionText);
        dialogFragmentSubmitAnswerView.show(fragmentManager , BACK_STACK_SUBMIT_ANSWER_QUESTION_DIALOG_FRAGMENT);

    }


    @Override
    public void onDetach() {
        view = null;
    }


}
