package com.gogcompany.taktazkharid.Activities.product;

import android.content.Context;
import android.content.SharedPreferences;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiProductService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Product.ModelResultAddToBasket;
import com.gogcompany.taktazkharid.models.Product.ModelResultChartChangePriceProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListInfoProduct;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.lang.reflect.Array;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ProductModel extends BaseModel {

    Context context;
    String productNum;

    ApiProductService apiProductService;

    OnGetDataProductOnServer onGetDataProductOnServer;
    OnOnAddToBasketProduct onAddToBasketProduct;
    OnFavoritesProductUser onFavoritesProductUser;
    OnListChartPriceProduct onListChartPriceProduct;

    public ProductModel(Context context , String productNum){
        super(context);
        this.context = context;
        this.productNum = productNum;
        Retrofit retrofit = ApiClient.getApiClient();
        apiProductService = retrofit.create(ApiProductService.class);
    }







    public void setOnGetDataProductOnServer(String productNum , OnGetDataProductOnServer onGetDataProductOnServer){
        this.onGetDataProductOnServer = onGetDataProductOnServer;
        long myCookie = getCookieBasket();
        String[] dataLogin = getDataLastLogin();
        apiProductService.getProductInfo(productNum , myCookie , dataLogin[0] , dataLogin[1]).enqueue(new Callback<ModelResultListInfoProduct>() {
            @Override
            public void onResponse(Call<ModelResultListInfoProduct> call, Response<ModelResultListInfoProduct> response) {
                onGetDataProductOnServer.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultListInfoProduct> call, Throwable t) {
                onGetDataProductOnServer.onGetError();
            }
        });
    }

    public interface OnGetDataProductOnServer{
        void onGetData(ModelResultListInfoProduct dataProduct);
        void onGetError();
    }









    public void setOnAddToBasketProduct(int colorId , int addToBasket , OnOnAddToBasketProduct onAddToBasketProduct){
        this.onAddToBasketProduct = onAddToBasketProduct;
        long myCookie = getCookieBasket();
        apiProductService.addToBasketProduct(productNum , colorId , myCookie , addToBasket).enqueue(new Callback<ModelResultAddToBasket>() {
            @Override
            public void onResponse(Call<ModelResultAddToBasket> call, Response<ModelResultAddToBasket> response) {
                onAddToBasketProduct.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultAddToBasket> call, Throwable t) {
                onAddToBasketProduct.onGetError();
            }
        });
    }

    public interface OnOnAddToBasketProduct{
        void onGetData(ModelResultAddToBasket result);
        void onGetError();
    }







    public void setOnFavoritesProductUser(OnFavoritesProductUser onFavoritesProductUser){
        this.onFavoritesProductUser = onFavoritesProductUser;
        String[] dataLogin = getDataLastLogin();

        if (dataLogin[0].equals("") || dataLogin[1].equals("")){
            onFavoritesProductUser.onGetError();
        }
        else {
            apiProductService.setFavoritesProductUser(productNum , dataLogin[0] , dataLogin[1]).enqueue(new Callback<Integer>() {
                @Override
                public void onResponse(Call<Integer> call, Response<Integer> response) {
                    onFavoritesProductUser.onGetData(response.body());
                }

                @Override
                public void onFailure(Call<Integer> call, Throwable t) {
                    onFavoritesProductUser.onGetError();
                }
            });
        }
    }

    public interface OnFavoritesProductUser{
        void onGetData(int resultData);
        void onGetError();
    }








    public void getOnListChartPriceProduct(OnListChartPriceProduct onListChartPriceProduct){
        this.onListChartPriceProduct = onListChartPriceProduct;

        apiProductService.getListChartPriceProduct(productNum).enqueue(new Callback<ModelResultChartChangePriceProduct>() {
            @Override
            public void onResponse(Call<ModelResultChartChangePriceProduct> call, Response<ModelResultChartChangePriceProduct> response) {
                onListChartPriceProduct.onGetData(response.body());
            }

            @Override
            public void onFailure(Call<ModelResultChartChangePriceProduct> call, Throwable t) {
                onListChartPriceProduct.onGetError();
            }
        });
    }

    public interface OnListChartPriceProduct{
        void onGetData(ModelResultChartChangePriceProduct resultData);
        void onGetError();
    }

}
