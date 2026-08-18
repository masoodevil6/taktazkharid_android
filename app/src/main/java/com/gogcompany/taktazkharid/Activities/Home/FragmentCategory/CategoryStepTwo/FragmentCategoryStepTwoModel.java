package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepTwo;

import com.gogcompany.taktazkharid.Retrofit.ApiCategoryService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategory;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentCategoryStepTwoModel {

    OnGetDataCategoryStepTwo onGetDataCategoryStepTwo;

    ApiCategoryService apiCategoryService;
    public FragmentCategoryStepTwoModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiCategoryService = retrofit.create(ApiCategoryService.class);
    }

    public void setOnGetDataCategoryStepTwo(int categoryId , OnGetDataCategoryStepTwo onGetDataCategoryStepTwo){
        this.onGetDataCategoryStepTwo = onGetDataCategoryStepTwo;
        apiCategoryService.getListCategoryStepTwo(categoryId).enqueue(new Callback<ModelResultCategory>() {
            @Override
            public void onResponse(Call<ModelResultCategory> call, Response<ModelResultCategory> response) {
                onGetDataCategoryStepTwo.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultCategory> call, Throwable t) {
                onGetDataCategoryStepTwo.onGetError();
            }
        });
    }


    public interface OnGetDataCategoryStepTwo{
        void onGetData(ModelResultCategory data);
        void onGetError();
    }

}
