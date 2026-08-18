package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentComents;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelResultCheckLickCommentProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListComments;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentCommentsModel extends BaseModel {

    OnGetListComment onGetListComment;
    OnLickOrDisLickCommentProduct onLickOrDisLickCommentProduct;

    ApiProductService apiProductService;

    String productNum;
    public DialogFragmentCommentsModel(Context context , String productNum) {
        super(context);
        this.productNum = productNum;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void setOnGetListComment( int pageSearch , int filterSearch , OnGetListComment onGetListComment){
        this.onGetListComment = onGetListComment;
        String[] dataLogin = getDataLastLogin();
        apiProductService.getListDataComment(productNum , pageSearch , filterSearch , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultListComments>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListComments>> call, Response<List<ModelResultListComments>> response) {
                        onGetListComment.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListComments>> call, Throwable t) {
                        onGetListComment.getError();
                    }
                });
    }

    public interface OnGetListComment{
        void getData(List<ModelResultListComments> data);
        void getError();
    }





    public void setOnLickOrDisLickCommentProduct(int commentId ,boolean isLocking, OnLickOrDisLickCommentProduct onLickOrDisLickCommentProduct){
        this.onLickOrDisLickCommentProduct = onLickOrDisLickCommentProduct;
        int lickedOrDisLick = -1;
        if (isLocking){
            lickedOrDisLick = 1;
        }
        String[] dataLogin = getDataLastLogin();
        apiProductService.setLickOrDisLickCommentProduct(commentId , lickedOrDisLick, dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultCheckLickCommentProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultCheckLickCommentProduct> call, Response<ModelResultCheckLickCommentProduct> response) {
                        onLickOrDisLickCommentProduct.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultCheckLickCommentProduct> call, Throwable t) {
                        onLickOrDisLickCommentProduct.getError();
                    }
                });

    }

    public interface OnLickOrDisLickCommentProduct{
        void getData(ModelResultCheckLickCommentProduct data);
        void getError();
    }
}
