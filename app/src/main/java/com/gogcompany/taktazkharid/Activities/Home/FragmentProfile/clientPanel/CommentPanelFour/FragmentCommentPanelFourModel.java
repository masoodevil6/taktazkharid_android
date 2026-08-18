package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CommentPanelFour;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultListCommentProductClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentCommentPanelFourModel extends BaseModel {

    OnGetListCommentProductClient onGetListCommentProductClient;

    ApiLoginService apiLoginService;

    public FragmentCommentPanelFourModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }



    //// ============================
    public void setOnGetListCommentProductClient(int pageComment , OnGetListCommentProductClient onGetListCommentProductClient){
        this.onGetListCommentProductClient = onGetListCommentProductClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListCommentProductClient(pageComment , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultListCommentProductClient>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListCommentProductClient>> call, Response<List<ModelResultListCommentProductClient>> response) {
                        onGetListCommentProductClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListCommentProductClient>> call, Throwable t) {
                        onGetListCommentProductClient.onGetError();
                    }
                });

    }

    public interface OnGetListCommentProductClient{
        void onGetData(List<ModelResultListCommentProductClient> data);
        void onGetError();
    }


}
