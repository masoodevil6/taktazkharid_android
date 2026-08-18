package com.gogcompany.taktazkharid.Activities.Home.FragmentHome;

import android.util.Log;

import com.gogcompany.taktazkharid.Retrofit.ApiCategoryService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.models.Public.ModelResultHomeActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentHomeModel {

    OnGetDataHomeFragment onGetDataHomeFragment;

    ApiCategoryService apiCategoryService;

    public FragmentHomeModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiCategoryService = retrofit.create(ApiCategoryService.class);
    }


    public void getOnGetDataHomeFragment(OnGetDataHomeFragment onGetDataHomeFragment){
        this.onGetDataHomeFragment = onGetDataHomeFragment;

        apiCategoryService.getDataHomeActivity().enqueue(new Callback<ModelResultHomeActivity>() {
            @Override
            public void onResponse(Call<ModelResultHomeActivity> call, Response<ModelResultHomeActivity> response) {
                onGetDataHomeFragment.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultHomeActivity> call, Throwable t) {
                Log.d("log", "onFailure: "+t);
                onGetDataHomeFragment.onGetError();
            }
        });
    }


    public interface OnGetDataHomeFragment{
        void onGetData(ModelResultHomeActivity data);
        void onGetError();
    }

}
