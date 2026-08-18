package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionOne;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Retrofit;

public class FragmentSteppersNavigationOneModel extends BaseModel {

    ApiProductService apiProductService;
    public FragmentSteppersNavigationOneModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }
}
