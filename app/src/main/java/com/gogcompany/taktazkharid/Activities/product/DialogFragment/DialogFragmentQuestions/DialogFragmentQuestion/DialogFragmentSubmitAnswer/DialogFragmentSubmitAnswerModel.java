package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentSubmitAnswer;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentSubmitAnswerModel extends BaseModel {

    OnSubmitNewAnswerQuestionProduct onSubmitNewAnswerQuestionProduct;

    ApiProductService apiProductService;

    Context context;
    int questionId;
    public DialogFragmentSubmitAnswerModel(Context context , int questionId) {
        super(context);
        this.context = context;
        this.questionId = questionId;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void setOnSubmitNewAnswerQuestionProduct(String answerText , OnSubmitNewAnswerQuestionProduct onSubmitNewAnswerQuestionProduct){
        this.onSubmitNewAnswerQuestionProduct = onSubmitNewAnswerQuestionProduct;
        String[] dataLogin = getDataLastLogin();

        apiProductService.submitNewAnswerQuestionProduct(questionId , answerText ,  dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        onSubmitNewAnswerQuestionProduct.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubmitNewAnswerQuestionProduct.getError();
                    }
                });
    }

    public interface OnSubmitNewAnswerQuestionProduct{
        void getData(int data);
        void getError();
    }

}
