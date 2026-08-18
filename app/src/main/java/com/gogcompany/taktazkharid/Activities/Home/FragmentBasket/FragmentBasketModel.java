package com.gogcompany.taktazkharid.Activities.Home.FragmentBasket;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.APIBasketService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetDataBasket;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentBasketModel extends BaseModel {

    OnGetDataBasketClient onGetDataBasketClient;
    OnDeleteFromBasket onDeleteFromBasket;
    OnUpdateNumBasket onUpdateNumBasket;


    APIBasketService apiBasketService;
    public FragmentBasketModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiBasketService = retrofit.create(APIBasketService.class);
    }


    public void setOnGetDataBasketClient(OnGetDataBasketClient onGetDataBasketClient){
        this.onGetDataBasketClient = onGetDataBasketClient;

        long myCookie = getCookieBasket();
        String[] dataLogin = getDataLastLogin();
        apiBasketService.getListBasketClient(myCookie , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultGetDataBasket>() {
                    @Override
                    public void onResponse(Call<ModelResultGetDataBasket> call, Response<ModelResultGetDataBasket> response) {
                        onGetDataBasketClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultGetDataBasket> call, Throwable t) {
                        onGetDataBasketClient.onGetError();
                    }
                });
    }

    public interface OnGetDataBasketClient{
        void onGetData(ModelResultGetDataBasket data);
        void onGetError();
    }




    public void setOnDeleteFromBasket(String productNum , int colorId , OnDeleteFromBasket onDeleteFromBasket){
        this.onDeleteFromBasket = onDeleteFromBasket;

        long myCookie = getCookieBasket();
        String[] dataLogin = getDataLastLogin();
        apiBasketService.deleteFromBasket(myCookie , productNum , colorId, dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultGetDataBasket>() {
                    @Override
                    public void onResponse(Call<ModelResultGetDataBasket> call, Response<ModelResultGetDataBasket> response) {
                        onDeleteFromBasket.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultGetDataBasket> call, Throwable t) {
                        onDeleteFromBasket.onGetError();
                    }
                });
    }

    public interface OnDeleteFromBasket{
        void onGetData(ModelResultGetDataBasket data);
        void onGetError();
    }






    public void setOnUpdateNumBasket(String productNum , int colorId ,int numBasket , OnUpdateNumBasket onUpdateNumBasket){
        this.onUpdateNumBasket = onUpdateNumBasket;

        long myCookie = getCookieBasket();
        String[] dataLogin = getDataLastLogin();
        apiBasketService.updateNumBasket(myCookie , productNum , numBasket , colorId, dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultGetDataBasket>() {
                    @Override
                    public void onResponse(Call<ModelResultGetDataBasket> call, Response<ModelResultGetDataBasket> response) {
                        onUpdateNumBasket.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultGetDataBasket> call, Throwable t) {
                        onUpdateNumBasket.onGetError();
                    }
                });
    }

    public interface OnUpdateNumBasket{
        void onGetData(ModelResultGetDataBasket data);
        void onGetError();
    }




}
