package com.gogcompany.taktazkharid.Retrofit;


import com.gogcompany.taktazkharid.models.Basket.ModelResultGetDataBasket;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface APIBasketService {

    @FormUrlEncoded
    @POST("orderBasket_dataBasket/ApigetListBasketClient")
    Call<ModelResultGetDataBasket> getListBasketClient(
            @Field("myCookie") long myCookie ,
            @Field("clientEmail") String clientEmail ,
            @Header("clientToken") String clientToken
    );


    @FormUrlEncoded
    @POST("orderBasket_dataBasket/APIdeleteFromBasket")
    Call<ModelResultGetDataBasket> deleteFromBasket(
            @Field("myCookie") long myCookie ,
            @Field("productNum") String productNum ,
            @Field("colorId") int colorId ,
            @Field("clientEmail") String clientEmail ,
            @Header("clientToken") String clientToken
    );

    @FormUrlEncoded
    @POST("orderBasket_dataBasket/APIupdateNumBasket")
    Call<ModelResultGetDataBasket> updateNumBasket(
            @Field("myCookie") long myCookie ,
            @Field("productNum") String productNum ,
            @Field("numBasket") int numBasket ,
            @Field("colorId") int colorId ,
            @Field("clientEmail") String clientEmail ,
            @Header("clientToken") String clientToken
    );



}
