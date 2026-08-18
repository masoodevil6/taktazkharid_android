package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.addressPanelSix;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentAddressPanelModel extends BaseModel {

    OnGetAllAddressClient onGetAllAddressClient;

    ApiLoginService apiLoginService;

    public FragmentAddressPanelModel(Context context) {
        super(context);
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }



    //// ===========================================
    public void setOnGetAllAddressClient(OnGetAllAddressClient onGetAllAddressClient){
        this.onGetAllAddressClient = onGetAllAddressClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getAllAddressClient(dataLogin[0] , dataLogin[1])
               .enqueue(new Callback<List<ModelResultListAddressClient>>() {
                   @Override
                   public void onResponse(Call<List<ModelResultListAddressClient>> call, Response<List<ModelResultListAddressClient>> response) {
                       onGetAllAddressClient.onGetData(response.body());
                   }

                   @Override
                   public void onFailure(Call<List<ModelResultListAddressClient>> call, Throwable t) {
                       onGetAllAddressClient.onGetError();
                   }
               });
    }





    //// ===========================================

    public void setOnDeleteAddressClient(int userAddressId , OnGetAllAddressClient onGetAllAddressClient){
        this.onGetAllAddressClient = onGetAllAddressClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.deleteAddressClient(userAddressId , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultListAddressClient>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListAddressClient>> call, Response<List<ModelResultListAddressClient>> response) {
                        onGetAllAddressClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListAddressClient>> call, Throwable t) {
                        onGetAllAddressClient.onGetError();
                    }
                });
    }





    public interface OnGetAllAddressClient{
        void onGetData(List<ModelResultListAddressClient> data);
        void onGetError();
    }

}
