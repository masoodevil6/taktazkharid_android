package com.gogcompany.taktazkharid.Retrofit;

import com.gogcompany.taktazkharid.models.Product.ModelItemSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultAddToBasket;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultChartChangePriceProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultCheckLickCommentProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultComparisionListProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListComments;
import com.gogcompany.taktazkharid.models.Product.ModelResultListInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultQuestionProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultSurveyProduct;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiProductService {

    @FormUrlEncoded
    @POST("model_products/APIGetProductInfo")
    Call<ModelResultListInfoProduct> getProductInfo(
            @Field("productNum") String productNum ,
            @Field("myCookie") long myCookie ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );







    @FormUrlEncoded
    @POST("productInfo_addToBasket/APIaddToBasket")
    Call<ModelResultAddToBasket> addToBasketProduct(
            @Field("productNum") String productNum ,
            @Field("colorId") int colorId ,
            @Field("myCookie") long myCookie ,
            @Field("addToBasket") int addToBasket
    );








    @FormUrlEncoded
    @POST("productInfo_favoritesProduct/APISetFavoritesProductUser")
    Call<Integer> setFavoritesProductUser(
            @Field("productNum") String productNum ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @GET("productInfo_listChangePrice/APIgetListChartChangePriceProduct")
    Call<ModelResultChartChangePriceProduct> getListChartPriceProduct(
            @Query("productNum") String productNum
    );








    @FormUrlEncoded
    @POST("productInfo_tabComment/APIgetDataComment")
    Call<List<ModelResultListComments>> getListDataComment(
            @Field("productNum") String productNum ,
            @Field("pageComment") int pageComment ,
            @Field("filterComment") int filterComment ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("productInfo_tabComment/APIlickORDisLickCommentProduct")
    Call<ModelResultCheckLickCommentProduct> setLickOrDisLickCommentProduct(
            @Field("commentId") int commentId ,
            @Field("lickedOrDiLick") int lickedOrDiLick ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("productInfo_tabQuestion/APIgetListQuestionProduct")
    Call<List<ModelResultQuestionProduct>> getListDataQuestions(
            @Field("productNum") String productNum ,
            @Field("pageQuestion") int pageQuestion ,
            @Field("filterQuestion") int filterQuestion ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("productInfo_tabQuestion/APIsubmitNewQuestionProduct")
    Call<Integer> submitNewQuestionProduct(
            @Field("productNum") String productNum ,
            @Field("questionText") String questionText ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("productInfo_tabQuestion/APIsubmitAnswerQuestionProduct")
    Call<Integer> submitNewAnswerQuestionProduct(
            @Field("questionId") int questionId ,
            @Field("answerText") String answerText ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );









    @FormUrlEncoded
    @POST("productInfo_tabSurvey/APIgetListSurveyProduct")
    Call<ModelResultSurveyProduct> getListSurveyProduct(
            @Field("categoryId") int categoryId ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );


    @POST("productInfo_tabSurvey/APIsubmitAnswerListSurveyProduct")
    Call<Integer> submitAnswerListSurveyProduct(
            @Body List<ModelItemSurveyProduct> dataAnswer ,
            @Header("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @GET("productComparison_productInfo/APIgetListAttrProductComparision")
    Call<ModelResultAttrProductComparision> getListAttrProductComparision(
            @Query("productId") String productId
    );

    @GET("productComparison_productSearch/APIgetComparisionListProduct")
    Call<ModelResultComparisionListProduct> getComparisionListProduct(
            @Query("categoryId") int categoryId ,
            @Query("titleSearch") String titleSearch ,
            @Query("brandId") int brandId ,
            @Query("getListBrands") int getListBrands,
            @Query("pageSearch") int pageSearch,
            @Query("productSelected") String productSelected
    );







    @FormUrlEncoded
    @POST("productComment_infoProduct/APIgetDataCommentProduct")
    Call<ModelResultGetDataCommentProduct> getDataCommentProduct(
            @Field("productNum") String productNum ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );


    @POST("productComment_subComment/APIsubmitDataComment")
    Call<ModelResultGetDataCommentProduct> submitDataComment(
            @Body ModelListDataComment modelListDataComment ,
            @Header("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

}
