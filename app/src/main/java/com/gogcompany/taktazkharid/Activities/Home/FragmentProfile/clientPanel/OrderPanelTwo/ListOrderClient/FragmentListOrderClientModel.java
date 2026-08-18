package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.ListOrderClient;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultSearchListOrderClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentListOrderClientModel extends BaseModel {

    OnSearchOrderClient onSearchOrderClient;
    OnGetListOrderClient onGetListOrderClient;

    ApiLoginService apiLoginService;

    public FragmentListOrderClientModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }



    /////===============================================
    public void setOnSearchOrderClient(String resOrder , OnSearchOrderClient onSearchOrderClient){
        this.onSearchOrderClient = onSearchOrderClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.searchOrderClient(resOrder , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultDataOrderClient>() {
                    @Override
                    public void onResponse(Call<ModelResultDataOrderClient> call, Response<ModelResultDataOrderClient> response) {
                        onSearchOrderClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultDataOrderClient> call, Throwable t) {
                        onSearchOrderClient.onGetError();
                    }
                });


    }

    public interface OnSearchOrderClient{
        void onGetData(ModelResultDataOrderClient data);
        void onGetError();
    }






    /////===============================================
    public void setOnGetListOrderClient(int pageOrder , OnGetListOrderClient onGetListOrderClient){
        this.onGetListOrderClient = onGetListOrderClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListOrderClient(pageOrder , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultSearchListOrderClient>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultSearchListOrderClient>> call, Response<List<ModelResultSearchListOrderClient>> response) {
                        onGetListOrderClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultSearchListOrderClient>> call, Throwable t) {
                        onGetListOrderClient.onGetError();
                    }
                });
    }

    public interface OnGetListOrderClient{
        void onGetData(List<ModelResultSearchListOrderClient> data);
        void onGetError();
    }



}
