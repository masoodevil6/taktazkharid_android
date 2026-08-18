package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.uesrPaymentTabTwo;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Retrofit;

public class FragmentUserPaymentPanelTabTwoModel extends BaseModel {

    ApiLoginService apiLoginService;

    public FragmentUserPaymentPanelTabTwoModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }

}
