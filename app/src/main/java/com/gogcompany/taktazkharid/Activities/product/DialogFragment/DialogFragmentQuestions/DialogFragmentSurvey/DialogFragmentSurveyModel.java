package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentSurvey;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelItemSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListQuestionSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultSurveyProduct;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentSurveyModel extends BaseModel {

    OnGetListSurveyCategory onGetListSurveyCategory;
    OnSubmitSurveyCategory onSubmitSurveyCategory;

    ApiProductService apiProductService;
    int categoryId;
    public DialogFragmentSurveyModel(Context context , int categoryId) {
        super(context);
        this.categoryId = categoryId;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }




    public void setOnGetListSurveyCategory(OnGetListSurveyCategory onGetListSurveyCategory){
        this.onGetListSurveyCategory = onGetListSurveyCategory;
        String[] dataLogin = getDataLastLogin();

        apiProductService.getListSurveyProduct(categoryId , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultSurveyProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultSurveyProduct> call, Response<ModelResultSurveyProduct> response) {
                        onGetListSurveyCategory.getData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultSurveyProduct> call, Throwable t) {
                        onGetListSurveyCategory.getError();
                    }
                });
    }

    public interface OnGetListSurveyCategory{
        void getData(ModelResultSurveyProduct data);
        void getError();
    }





    public void setOnSubmitSurveyCategory(List<ModelItemSurveyProduct> dataAnswer , OnSubmitSurveyCategory onSubmitSurveyCategory){
        this.onSubmitSurveyCategory = onSubmitSurveyCategory;
        String[] dataLogin = getDataLastLogin();

        apiProductService.submitAnswerListSurveyProduct(dataAnswer , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        onSubmitSurveyCategory.getData();
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubmitSurveyCategory.getError();
                    }
                });
    }

    public interface OnSubmitSurveyCategory{
        void getData();
        void getError();
    }


}
