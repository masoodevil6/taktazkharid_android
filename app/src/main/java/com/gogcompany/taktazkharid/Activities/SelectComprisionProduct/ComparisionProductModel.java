package com.gogcompany.taktazkharid.Activities.SelectComprisionProduct;

import android.content.Context;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelResultBrandCategory;
import com.gogcompany.taktazkharid.models.Product.ModelResultComparisionListProduct;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ComparisionProductModel extends BaseModel {

    OnDataComparisionListProduct onDataComparisionListProduct;

    ApiProductService apiProductService;

    Context context;
    int CategoryId;
    public ComparisionProductModel(Context context , int categoryId) {
        super(context);
        this.context = context;
        this.CategoryId = categoryId;

        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }


    public void getOnDataComparisionListProduct(
            String titleSearch, int BrandId , int pageSearch , int getListBrands , String productSelected ,
            OnDataComparisionListProduct onDataComparisionListProduct){

        this.onDataComparisionListProduct = onDataComparisionListProduct;
        apiProductService.getComparisionListProduct(CategoryId, titleSearch , BrandId , getListBrands , pageSearch, productSelected)
                .enqueue(new Callback<ModelResultComparisionListProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultComparisionListProduct> call, Response<ModelResultComparisionListProduct> response) {

                        ModelResultComparisionListProduct result = response.body();
                        if (result.getListBrands().size() > 0){

                            List<ModelResultBrandCategory> allBrands = new ArrayList<>();
                            ModelResultBrandCategory baseBrand = new ModelResultBrandCategory();
                            baseBrand.setBrandID(0);
                            baseBrand.setBrandTitle(context.getString(R.string.fragmentAddComparisionProduct_textView_allBrand));
                            baseBrand.setBrandTitleEn("");
                            allBrands.add(baseBrand);
                            allBrands.addAll(1 , result.getListBrands());
                            result.setListBrands(allBrands);
                        }

                        onDataComparisionListProduct.onGetData(result);
                    }

                    @Override
                    public void onFailure(Call<ModelResultComparisionListProduct> call, Throwable t) {
                        onDataComparisionListProduct.onGetError();
                    }
                });
    }

    public interface OnDataComparisionListProduct{
        void onGetData(ModelResultComparisionListProduct data);
        void onGetError();
    }

}
