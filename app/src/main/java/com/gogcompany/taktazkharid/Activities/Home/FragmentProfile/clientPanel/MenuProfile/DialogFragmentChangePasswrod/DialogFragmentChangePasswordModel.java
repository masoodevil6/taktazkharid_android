package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentChangePasswrod;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentChangePasswordModel extends BaseModel {

    OnSubNewPasswordClient onSubNewPasswordClient;
    OnSubForgetLastPasswordClient onSubForgetLastPasswordClient;

    ApiLoginService apiLoginService;
    public DialogFragmentChangePasswordModel(Context context) {
        super(context);
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    //// ============================================================
    public void setOnSubNewPasswordClient(String lastPassword , String newPassword , OnSubNewPasswordClient onSubNewPasswordClient){
        this.onSubNewPasswordClient = onSubNewPasswordClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.subNewPasswordClient(lastPassword , newPassword , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        int result = 0;
                        if (response.body() != null){
                            result = response.body();
                        }
                        onSubNewPasswordClient.onGetData(result);
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubNewPasswordClient.onGetError();
                    }
                });
    }

    public interface OnSubNewPasswordClient{
        void onGetData(int data);
        void onGetError();
    }





    //// ============================================================
    public void setOnSubForgetLastPasswordClient(OnSubForgetLastPasswordClient onSubForgetLastPasswordClient){
        this.onSubForgetLastPasswordClient = onSubForgetLastPasswordClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.subForgetLastPasswordClient(dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        int result = 0;
                        if (response.body() != null){
                            result = response.body();
                        }
                        onSubForgetLastPasswordClient.onGetData(result);
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubForgetLastPasswordClient.onGetError();
                    }
                });
    }

    public interface OnSubForgetLastPasswordClient{
        void onGetData(int data);
        void onGetError();
    }

}
