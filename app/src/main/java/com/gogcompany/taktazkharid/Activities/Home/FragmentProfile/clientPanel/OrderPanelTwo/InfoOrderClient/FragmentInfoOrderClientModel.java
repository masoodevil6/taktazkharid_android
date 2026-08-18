package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentInfoOrderClientModel extends BaseModel {

    OnClickCancelOrderClient onClickCancelOrderClient;
    OnSubmitUserCommentOrder onSubmitUserCommentOrder;

    ApiLoginService apiLoginService;

    String resOrder;
    public FragmentInfoOrderClientModel(Context context , String resOrder) {
        super(context);
        this.resOrder = resOrder;
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }




    ///// =============================
    public void setOnClickCancelOrderClient(OnClickCancelOrderClient onClickCancelOrderClient){
        this.onClickCancelOrderClient = onClickCancelOrderClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.setCancelOrderClient(resOrder , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        onClickCancelOrderClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onClickCancelOrderClient.onGetError();
                    }
                });
    }

    public interface OnClickCancelOrderClient{
        void onGetData(int result);
        void onGetError();
    }




    ///// =============================
    public void setOnSubmitUserCommentOrder(String userComment , OnSubmitUserCommentOrder onSubmitUserCommentOrder){
        this.onSubmitUserCommentOrder = onSubmitUserCommentOrder;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.submitUserCommentOrder(userComment , resOrder  , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<String>() {
                    @Override
                    public void onResponse(Call<String> call, Response<String> response) {
                        onSubmitUserCommentOrder.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<String> call, Throwable t) {
                        onSubmitUserCommentOrder.onGetError();
                    }
                });
    }

    public interface OnSubmitUserCommentOrder{
        void onGetData(String data);
        void onGetError();
    }
}
