package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertEmailFragment;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentInsertEmailModel {

    OnGetStateEmailSend onGetStateEmailSend;

    ApiLoginService apiLoginService;

    public FragmentInsertEmailModel(){
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }

    void submitStateEmailClient(String email , OnGetStateEmailSend onGetStateEmailSend){
        this.onGetStateEmailSend = onGetStateEmailSend;
        apiLoginService.submitEmailClient(email).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                onGetStateEmailSend.getState(response.body());
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

    public interface OnGetStateEmailSend{
        void getState(String state);
    }
}
