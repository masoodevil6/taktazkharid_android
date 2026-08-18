package com.gogcompany.taktazkharid.Retrofit;

import com.gogcompany.taktazkharid.models.Category.ModelFilterSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategory;
import com.gogcompany.taktazkharid.models.Category.ModelResultDataSearchProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultHomeActivity;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearch;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearchListProduct;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiCategoryService {

    @GET("categoryMain_getNavChild/getListCategoryStepOne")
    Call<ModelResultCategory> getListCategoryStepOne();

    @GET("categorySearch_getCategoryChild/getListCategoryStepTwo")
    Call<ModelResultCategory> getListCategoryStepTwo(@Query("category_id") int categoryId);

    @GET("model_searchProduct/searchDataInStore")
    Call<ModelResultSearch> getListSearchWordInserted(@Query("searchWord") String searchWord);

    @GET("index_mainSlider/getSliderProducts")
    Call<ModelResultHomeActivity> getDataHomeActivity();

    @GET("categoryProduct_params/getDataParamsSearchProduct")
    Call<ModelResultDataSearchProduct> getParamsSearchProduct(@Query("categoryId") int categoryId);

    @POST("categoryProduct_getProducts/APIgetListProductFromFilter")
    Call<ModelResultSearchListProduct> getMoreProductLoading(@Query("categoryId") int categoryId , @Query("categoryStep") int categoryStep , @Body ModelFilterSearchProduct dataFilter);
}
