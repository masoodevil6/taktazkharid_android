package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentAvartar;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentAvatarModel extends BaseModel {

    OnSelectItemAvatarClient onSelectItemAvatarClient;

    ApiLoginService apiLoginService;

    public DialogFragmentAvatarModel(Context context) {
        super(context);
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    public void setOnSelectItemAvatarClient(int faceId , OnSelectItemAvatarClient onSelectItemAvatarClient){
        this.onSelectItemAvatarClient = onSelectItemAvatarClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.chooseAvatarPanelClient(faceId , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {
                        onSelectItemAvatarClient.onSuccSelect();
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {
                        onSelectItemAvatarClient.onGetError();
                    }
                });
    }

    public interface OnSelectItemAvatarClient{
        void onSuccSelect();
        void onGetError();
    }
}
