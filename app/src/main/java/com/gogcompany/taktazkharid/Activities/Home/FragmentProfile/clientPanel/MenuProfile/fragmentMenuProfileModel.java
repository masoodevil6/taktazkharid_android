package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class fragmentMenuProfileModel extends BaseModel {

    OnGetInfoClientProfile onGetInfoClientProfile;

    ApiLoginService apiLoginService;
    public fragmentMenuProfileModel(Context context) {
        super(context);
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    ///////=====================================================
    public void setOnGetInfoClientProfile(OnGetInfoClientProfile onGetInfoClientProfile){
        this.onGetInfoClientProfile = onGetInfoClientProfile;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getInfoClientProfile(dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultInfoProfileClient>() {
                    @Override
                    public void onResponse(Call<ModelResultInfoProfileClient> call, Response<ModelResultInfoProfileClient> response) {
                        onGetInfoClientProfile.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultInfoProfileClient> call, Throwable t) {
                        onGetInfoClientProfile.onGetError();
                    }
                });
    }

    public interface OnGetInfoClientProfile{
        void onGetData(ModelResultInfoProfileClient data);
        void onGetError();
    }



    ///////=====================================================




    ///////=====================================================
    public void existPanel(){
        existFromPanelClient();
    }


}
