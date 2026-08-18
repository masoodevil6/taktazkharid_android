package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepOne;

import com.gogcompany.taktazkharid.Retrofit.ApiCategoryService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategory;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentCategoryStepOneModel {

    OnGetDataCategoryStepOne onGetDataCategoryStepOne;
    ApiCategoryService apiCategoryService;

    public FragmentCategoryStepOneModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiCategoryService = retrofit.create(ApiCategoryService.class);
    }

    public void setOnGetDataCategoryStepOne(OnGetDataCategoryStepOne onGetDataCategoryStepOne){
        this.onGetDataCategoryStepOne = onGetDataCategoryStepOne;
        apiCategoryService.getListCategoryStepOne().enqueue(new Callback<ModelResultCategory>() {
            @Override
            public void onResponse(Call<ModelResultCategory> call, Response<ModelResultCategory> response) {
                onGetDataCategoryStepOne.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultCategory> call, Throwable t) {
                onGetDataCategoryStepOne.onGetError();
            }
        });
    }


    public interface OnGetDataCategoryStepOne{
        void onGetData(ModelResultCategory data);
        void onGetError();
    }
}
