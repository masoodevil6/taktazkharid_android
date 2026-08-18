package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionTwo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentSteppersNavigationTwoModel extends BaseModel {

    OnSubmitDataCommentProduct onSubmitDataCommentProduct;

    ApiProductService apiProductService;

    Context context;
    public FragmentSteppersNavigationTwoModel(Context context) {
        super(context);
        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }



    public void setOnSubmitDataCommentProduct(
            ModelListDataComment modelListDataComment ,
            OnSubmitDataCommentProduct onSubmitDataCommentProduct){

        this.onSubmitDataCommentProduct = onSubmitDataCommentProduct;
        String[] dataLogin = getDataLastLogin();
        apiProductService.submitDataComment(modelListDataComment , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultGetDataCommentProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultGetDataCommentProduct> call, Response<ModelResultGetDataCommentProduct> response) {
                        onSubmitDataCommentProduct.onSendData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultGetDataCommentProduct> call, Throwable t) {
                        onSubmitDataCommentProduct.onGetError();
                    }
                });
    }

    public interface OnSubmitDataCommentProduct{
        void onSendData(ModelResultGetDataCommentProduct data);
        void onGetError();
    }



}
