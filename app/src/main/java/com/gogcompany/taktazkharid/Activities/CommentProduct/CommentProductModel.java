package com.gogcompany.taktazkharid.Activities.CommentProduct;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class CommentProductModel extends BaseModel {

    OnGetDataCommentProduct onGetDataCommentProduct;

    ApiProductService apiProductService;
    String productNum;
    public CommentProductModel(Context context , String productNum) {
        super(context);
        this.productNum = productNum;
        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void setOnGetDataCommentProduct(OnGetDataCommentProduct onGetDataCommentProduct){
        this.onGetDataCommentProduct = onGetDataCommentProduct;
        String[] dataLogin = getDataLastLogin();
        apiProductService.getDataCommentProduct(productNum , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultGetDataCommentProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultGetDataCommentProduct> call, Response<ModelResultGetDataCommentProduct> response) {
                        onGetDataCommentProduct.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultGetDataCommentProduct> call, Throwable t) {
                        onGetDataCommentProduct.onGetError();
                    }
                });
    }


    public interface OnGetDataCommentProduct{
        void onGetData(ModelResultGetDataCommentProduct data);
        void onGetError();
    }


}
