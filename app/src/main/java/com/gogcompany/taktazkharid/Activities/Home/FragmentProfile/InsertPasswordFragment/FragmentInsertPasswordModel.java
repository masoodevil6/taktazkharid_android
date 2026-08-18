package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertPasswordFragment;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultEmailAndPassword;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.gogcompany.taktazkharid.core.G.clientIsLogin;

public class FragmentInsertPasswordModel extends BaseModel {

    ApiLoginService apiLoginService;
    Context context;
    public FragmentInsertPasswordModel(Context context){
        super(context);
        this.context = context;
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }

    OnFinishSubmitLoginClient onFinishSubmitLoginClient;
    public void submitPasswordClient(String email , String password , OnFinishSubmitLoginClient onFinishSubmitLoginClient){
        this.onFinishSubmitLoginClient = onFinishSubmitLoginClient;

        apiLoginService.submitPasswordClient(email , password).enqueue(new Callback<ModelResultEmailAndPassword>() {
            @Override
            public void onResponse(Call<ModelResultEmailAndPassword> call, Response<ModelResultEmailAndPassword> response) {
                ModelResultEmailAndPassword result = response.body();
                if (result != null){
                    if (result.getMsg().equals("loginInAccount")){
                        setupDataLogin(email , result.getToken());
                        clientIsLogin = true;
                    }
                    onFinishSubmitLoginClient.onFinish(result.getMsg());
                }
            }

            @Override
            public void onFailure(Call<ModelResultEmailAndPassword> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

    public interface OnFinishSubmitLoginClient{
        void onFinish(String exp);
    }

}
