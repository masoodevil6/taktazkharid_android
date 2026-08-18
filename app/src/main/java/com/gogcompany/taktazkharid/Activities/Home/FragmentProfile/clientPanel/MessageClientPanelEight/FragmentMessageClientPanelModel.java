package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MessageClientPanelEight;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultListMessageClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentMessageClientPanelModel extends BaseModel {
    OnGetListMessageClient onGetListMessageClient;

    ApiLoginService apiLoginService;

    public FragmentMessageClientPanelModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    public void setOnGetListMessageClient(int pageMassage , OnGetListMessageClient onGetListMessageClient){
        this.onGetListMessageClient = onGetListMessageClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListMessageClient(pageMassage , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultListMessageClient>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListMessageClient>> call, Response<List<ModelResultListMessageClient>> response) {
                        onGetListMessageClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListMessageClient>> call, Throwable t) {
                        onGetListMessageClient.onGetError();
                    }
                });
    }


    public interface OnGetListMessageClient{
        void onGetData(List<ModelResultListMessageClient> data);
        void onGetError();
    }
}
