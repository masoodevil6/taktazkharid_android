package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CodeOffPanelFive;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultListCodeOffPanel;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultStatusCodeOffPanel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentCodeOffClientPanelModel extends BaseModel {

    OnGetListCodeOffClient onGetListCodeOffClient;
    OnSearchCodeOff onSearchCodeOff;

    ApiLoginService apiLoginService;

    public FragmentCodeOffClientPanelModel(Context context) {
        super(context);

        Retrofit retrofit= ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    //// ==========================================
    public void setOnGetListCodeOffClient(int pageCodeOff, OnGetListCodeOffClient onGetListCodeOffClient){
        this.onGetListCodeOffClient = onGetListCodeOffClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListCodeOffClient(pageCodeOff , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultListCodeOffPanel>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListCodeOffPanel>> call, Response<List<ModelResultListCodeOffPanel>> response) {
                        onGetListCodeOffClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListCodeOffPanel>> call, Throwable t) {
                        onGetListCodeOffClient.onGetError();
                    }
                });
    }

    public interface OnGetListCodeOffClient{
        void onGetData(List<ModelResultListCodeOffPanel> data);
        void onGetError();
    }




    //// ==========================================
    public void setOnSearchCodeOff(String codeOff, OnSearchCodeOff onSearchCodeOff){
        this.onSearchCodeOff = onSearchCodeOff;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.searchCodeOff(codeOff, dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultStatusCodeOffPanel>() {
                    @Override
                    public void onResponse(Call<ModelResultStatusCodeOffPanel> call, Response<ModelResultStatusCodeOffPanel> response) {
                        onSearchCodeOff.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultStatusCodeOffPanel> call, Throwable t) {
                        onSearchCodeOff.onGetError();
                    }
                });
    }

    public interface OnSearchCodeOff{
        void onGetData(ModelResultStatusCodeOffPanel data);
        void onGetError();
    }

}
