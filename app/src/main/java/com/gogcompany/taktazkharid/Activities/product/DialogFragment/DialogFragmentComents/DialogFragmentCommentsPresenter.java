package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentComents;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsComments;
import com.gogcompany.taktazkharid.models.Product.ModelResultCheckLickCommentProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListComments;
import com.gogcompany.taktazkharid.models.Product.ModelResultListParamsComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class DialogFragmentCommentsPresenter implements DialogFragmentCommentsContract.DialogFragmentCommentsPresenter {

    DialogFragmentCommentsContract.DialogFragmentCommentsView view;
    DialogFragmentCommentsModel dialogFragmentCommentsModel;

    LoadingDataLayout loadingDataLayout;

    int pageSearch = 1;
    int filterSearch = 0;

    RecyclerViewListCommentProduct recyclerViewListCommentProduct;
    List<ModelResultListComments> listComments;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;

    Context context;
    String productNum;
    List<ModelResultListParamsComment> commentParams;
    View checkNet;
    public DialogFragmentCommentsPresenter(Context context , String productNum , List<ModelResultListParamsComment> commentParams , View checkNet){
        this.context = context;
        this.productNum = productNum;
        this.commentParams = commentParams;
        this.checkNet = checkNet;
        handler = new Handler();
    }

    @Override
    public void onAttach(DialogFragmentCommentsContract.DialogFragmentCommentsView view) {

        this.view = view;
        dialogFragmentCommentsModel = new DialogFragmentCommentsModel(context , productNum);
        loadingDataLayout = new LoadingDataLayout(context , checkNet);

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getNewDataCommentProduct( true , false);
            }
        });

    }


    private void getNewDataCommentProduct(boolean isForStart , boolean existLoading) {

        dialogFragmentCommentsModel.setOnGetListComment(pageSearch, filterSearch, new DialogFragmentCommentsModel.OnGetListComment() {
            @Override
            public void getData(List<ModelResultListComments> data) {

                if (isForStart){
                    listComments = data;
                    readyRecyclerViewListParamsComments();
                    readyRecyclerViewListCommentProduct(data);
                }
                else {
                    if (existLoading){
                        onGetMoreCommentProduct(data);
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



    private void readyRecyclerViewListParamsComments() {
        RecyclerViewListParamsComments recyclerViewListParamsComments =
                new RecyclerViewListParamsComments(context , commentParams);
        view.readyRecyclerViewListParamsComments(recyclerViewListParamsComments);
    }




    private void readyRecyclerViewListCommentProduct(List<ModelResultListComments> data){
        recyclerViewListCommentProduct = new RecyclerViewListCommentProduct(context, data,
                new RecyclerViewListCommentProduct.OnClickLickedOrDisLickComment() {
                    @Override
                    public void onClickComment(int commentId, boolean isLocking) {
                        checkLickOrDisLickCommentProduct(commentId , isLocking);
                    }
                });
        view.readyRecyclerViewListCommentProduct(recyclerViewListCommentProduct);
    }

    private void checkLickOrDisLickCommentProduct(int commentId, boolean isLocking){
        dialogFragmentCommentsModel.setOnLickOrDisLickCommentProduct(
                commentId,
                isLocking,
                new DialogFragmentCommentsModel.OnLickOrDisLickCommentProduct() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void getData(ModelResultCheckLickCommentProduct data) {

                        if (data.getLogin() == 1){
                            recyclerViewListCommentProduct.submitLickAndDisLickComment(commentId , isLocking ,  data.getCountPostive() , data.getCountNegative() , data.getStateCheck());


                        }
                        else {
                            Toast.makeText(context , context.getString(R.string.errorNotLoginForSendLickOrDisLickCommentProduct) , Toast.LENGTH_SHORT).show();
                            IntentBetweenActivity intentBetweenActivity = IntentBetweenActivity.getInstance(context);
                            intentBetweenActivity.goHomeActivity(0 , 0 , false , true);
                        }

                    }

                    @Override
                    public void getError() {
                        Toast.makeText(context , context.getString(R.string.errorSendLickOrDisLickCommentProduct) , Toast.LENGTH_SHORT).show();
                    }
                });
    }




    @Override
    public void onClickItemSortComment(int itemNum) {
        if (filterSearch != itemNum){
            filterSearch = itemNum;
            pageSearch = 1;
            completeLoadingMoreData = false;
            this.listComments.clear();
            if (handler != null){
                handler.removeCallbacksAndMessages(null);
            }
            recyclerViewListCommentProduct.notifyDataSetChanged();
            loadingMoreData = true;
            getNewDataCommentProduct(false , false);
        }
    }



    @Override
    public void startGetMoreCommentProduct(NestedScrollView v, int scrollY, int oldScrollY) {
        if (!loadingMoreData) {

            if (v.getChildAt(v.getChildCount() - 1) != null &&
                    (scrollY > oldScrollY ) &&
                    (scrollY >= (v.getChildAt(v.getChildCount() - 1).getMeasuredHeight() - v.getMeasuredHeight()))) {

                if (!completeLoadingMoreData){
                    loadingMoreData = true;
                    getMoreCommentProduct();
                }

            }

        }

    }

    private void getMoreCommentProduct() {
        listComments.add(null);
        recyclerViewListCommentProduct.notifyItemInserted(listComments.size() - 1);

        ////
        pageSearch ++;
        getNewDataCommentProduct(false , true);
    }


    private void onGetMoreCommentProduct(List<ModelResultListComments> data) {


        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listComments.remove(listComments.size() - 1);
                int scrollPosition = listComments.size();
                recyclerViewListCommentProduct.notifyItemRemoved(scrollPosition);


                completeGetData(data);

            }
        }, 2000);


    }


    private void completeGetData(List<ModelResultListComments> data){
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listComments.addAll(listComments.size() , data);
            recyclerViewListCommentProduct.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }


    @Override
    public void onDetach() {
        view = null;
    }
}
