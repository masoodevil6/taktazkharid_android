package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitQuestion;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentSubmitQuestionModel extends BaseModel {

    OnSubmitNewQuestionProduct onSubmitNewQuestionProduct;

    ApiProductService apiProductService;

    Context context;
    String productNum;
    public DialogFragmentSubmitQuestionModel(Context context , String productNum) {
        super(context);
        this.context = context;
        this.productNum = productNum;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void setOnSubmitNewQuestionProduct(String questionText , OnSubmitNewQuestionProduct onSubmitNewQuestionProduct){
        this.onSubmitNewQuestionProduct = onSubmitNewQuestionProduct;
        String[] dataLogin = getDataLastLogin();

        apiProductService.submitNewQuestionProduct(productNum , questionText , dataLogin[0] , dataLogin[1] )
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        onSubmitNewQuestionProduct.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubmitNewQuestionProduct.getError();
                    }
                });
    }

    public interface OnSubmitNewQuestionProduct{
        void getData(int data);
        void getError();
    }
}
