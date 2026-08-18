package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultDataPaymentClient;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultListPaymentClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentUserPaymentPanelTabOneModel extends BaseModel {

    OnGetListPaymentActive onGetListPaymentActive;

    ApiLoginService apiLoginService;

    public FragmentUserPaymentPanelTabOneModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }



    ///// ======================================================
    public void setOnGetListPaymentActive(OnGetListPaymentActive onGetListPaymentActive){
        this.onGetListPaymentActive = onGetListPaymentActive;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListPaymentActive(dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultDataPaymentClient>() {
                    @Override
                    public void onResponse(Call<ModelResultDataPaymentClient> call, Response<ModelResultDataPaymentClient> response) {
                        ModelResultDataPaymentClient result = response.body();
                        onGetListPaymentActive.onGetData(result.getPayments() , result.getUserPrice());
                    }

                    @Override
                    public void onFailure(Call<ModelResultDataPaymentClient> call, Throwable t) {
                        onGetListPaymentActive.onGetError();
                    }
                });
    }

    public interface OnGetListPaymentActive{
        void onGetData(List<ModelResultListPaymentClient> data , int userPrice);
        void onGetError();
    }
}
