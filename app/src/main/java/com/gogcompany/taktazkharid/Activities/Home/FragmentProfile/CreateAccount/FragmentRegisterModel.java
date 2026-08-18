package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.CreateAccount;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentRegisterModel {

    ApiLoginService apiLoginService;
    public FragmentRegisterModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }

    OnSendDataRegister onSendDataRegister;
    public void sendDataRegisterForClient(String email , String password , OnSendDataRegister onSendDataRegister){
        this.onSendDataRegister = onSendDataRegister;
        apiLoginService.submitDataNewClient(email , password).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                onSendDataRegister.onSend(response.body());
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

    interface OnSendDataRegister{
        void onSend(String status);
    }


}
