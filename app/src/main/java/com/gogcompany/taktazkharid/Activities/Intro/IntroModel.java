package com.gogcompany.taktazkharid.Activities.Intro;

import android.content.Context;
import android.content.SharedPreferences;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.gogcompany.taktazkharid.core.G.clientIsLogin;

public class IntroModel {
    ApiLoginService apiLoginService;

    Context context;
    public IntroModel(Context context){
        this.context = context;
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService =retrofit.create(ApiLoginService.class);
    }

    OnGetStateConnectedClient onGetStateConnectedClient;
    public void getStateConnectedClient(OnGetStateConnectedClient onGetStateConnectedClient){
        this.onGetStateConnectedClient = onGetStateConnectedClient;

        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
        String email = sharedPreferences.getString("clientEmail" , "");
        String token = sharedPreferences.getString("clientToken" , "");

        apiLoginService.submitDataLoginClient(email , token).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                String TokenGet = response.body();
                if (!TokenGet.equals("") && TokenGet.equals(token)){
                    clientIsLogin = true;
                }
                onGetStateConnectedClient.onCheckedFinish();
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                onGetStateConnectedClient.onGetError();
            }
        });

    }

    public interface OnGetStateConnectedClient{
        void onCheckedFinish();
        void onGetError();
    }

}
