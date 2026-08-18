package com.gogcompany.taktazkharid.Activities.SearchProduct;

import android.util.Log;

import com.gogcompany.taktazkharid.Retrofit.ApiCategoryService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.models.Category.ModelFilterSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultDataSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearchListProduct;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class SearchProductModel {

    OnGetDataFirstLoad onGetDataFirstLoad;
    ApiCategoryService apiCategoryService;
    OnGetMoreProductLoading onGetMoreProductLoading;

    public SearchProductModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiCategoryService = retrofit.create(ApiCategoryService.class);
    }


    public void setOnGetDataFirstLoad(int categoryId , OnGetDataFirstLoad onGetDataFirstLoad){
        this.onGetDataFirstLoad = onGetDataFirstLoad;
        apiCategoryService.getParamsSearchProduct(categoryId).enqueue(new Callback<ModelResultDataSearchProduct>() {
            @Override
            public void onResponse(Call<ModelResultDataSearchProduct> call, Response<ModelResultDataSearchProduct> response) {
                onGetDataFirstLoad.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultDataSearchProduct> call, Throwable t) {
                onGetDataFirstLoad.onGetError();
            }
        });
    }

    public interface OnGetDataFirstLoad{
        void onGetData(ModelResultDataSearchProduct data);
        void onGetError();
    }


    public void setOnGetMoreProductLoading(int categoryId , int categoryStep, ModelFilterSearchProduct dataFilter, OnGetMoreProductLoading onGetMoreProductLoading){
        this.onGetMoreProductLoading = onGetMoreProductLoading;
        apiCategoryService.getMoreProductLoading(categoryId , categoryStep , dataFilter).enqueue(new Callback<ModelResultSearchListProduct>() {
            @Override
            public void onResponse(Call<ModelResultSearchListProduct> call, Response<ModelResultSearchListProduct> response) {
                Log.d("log", "onResponse: "+response.body());
                onGetMoreProductLoading.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultSearchListProduct> call, Throwable t) {
                Log.d("log", "err: "+t);
                onGetMoreProductLoading.onGetError();
            }
        });

    }

    public interface OnGetMoreProductLoading{
        void onGetData(ModelResultSearchListProduct data);
        void onGetError();
    }

}
