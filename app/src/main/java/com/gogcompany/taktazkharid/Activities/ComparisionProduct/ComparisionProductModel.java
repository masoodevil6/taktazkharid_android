package com.gogcompany.taktazkharid.Activities.ComparisionProduct;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrProductComparision;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ComparisionProductModel extends BaseModel {

    OnGetDataAttrProductComparision onGetDataAttrProductComparision;

    ApiProductService apiProductService;
    List<ModelListProductComparision> listProductComparision;
    public ComparisionProductModel(Context context , List<ModelListProductComparision> listProductComparision) {
        super(context);
        this.listProductComparision = listProductComparision;
        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void setOnGetDataAttrProductComparision(
            List<ModelListProductComparision> listProductComparision ,
            OnGetDataAttrProductComparision onGetDataAttrProductComparision){

        this.onGetDataAttrProductComparision = onGetDataAttrProductComparision;

        String productId="";
        for (int i=0; i<listProductComparision.size() ; i++ ){
            productId += listProductComparision.get(i).getProductNum();
            if (i < listProductComparision.size() - 1){
                productId+="|";
            }
        }

        apiProductService.getListAttrProductComparision(productId)
                .enqueue(new Callback<ModelResultAttrProductComparision>() {
                    @Override
                    public void onResponse(Call<ModelResultAttrProductComparision> call, Response<ModelResultAttrProductComparision> response) {
                        onGetDataAttrProductComparision.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultAttrProductComparision> call, Throwable t) {
                        onGetDataAttrProductComparision.onGetError();
                    }
                });
    }

    public interface OnGetDataAttrProductComparision{
        void onGetData(ModelResultAttrProductComparision data);
        void onGetError();
    }

}
