package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentShowQuestion;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelResultQuestionProduct;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentShowQuestionModel extends BaseModel {

    OnGetListQuestionProduct onGetListQuestionProduct;

    ApiProductService apiProductService;

    Context context;
    String productNum;
    public DialogFragmentShowQuestionModel(Context context , String productNum) {
        super(context);
        this.context = context;
        this.productNum = productNum;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }




    public void setOnGetListQuestionProduct(int pageSearch , int filterSearch , OnGetListQuestionProduct onGetListQuestionProduct){
        this.onGetListQuestionProduct = onGetListQuestionProduct;
        String[] dataLogin = getDataLastLogin();

        apiProductService.getListDataQuestions(productNum , pageSearch , filterSearch , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultQuestionProduct>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultQuestionProduct>> call, Response<List<ModelResultQuestionProduct>> response) {
                        onGetListQuestionProduct.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultQuestionProduct>> call, Throwable t) {
                        onGetListQuestionProduct.getError();
                    }
                });
    }

    public interface OnGetListQuestionProduct{
        void getData(List<ModelResultQuestionProduct> data);
        void getError();
    }








}
