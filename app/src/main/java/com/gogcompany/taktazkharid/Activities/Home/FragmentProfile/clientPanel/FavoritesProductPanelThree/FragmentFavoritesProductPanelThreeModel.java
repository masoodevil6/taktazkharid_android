package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesProductPanelThree;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultListFavoriteProduct;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentFavoritesProductPanelThreeModel extends BaseModel {

    OnGetListFavoritesProduct onGetListFavoritesProduct;
    OnDeleteProductFromFavoritesProducts onDeleteProductFromFavoritesProducts;

    ApiLoginService apiLoginService;

    public FragmentFavoritesProductPanelThreeModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }





    //// =================================
    public void setOnGetListFavoritesProduct(OnGetListFavoritesProduct onGetListFavoritesProduct){
        this.onGetListFavoritesProduct = onGetListFavoritesProduct;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListFavoritesProduct(dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultListFavoriteProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultListFavoriteProduct> call, Response<ModelResultListFavoriteProduct> response) {
                        onGetListFavoritesProduct.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultListFavoriteProduct> call, Throwable t) {
                        onGetListFavoritesProduct.onGetError();
                    }
                });
    }

    public interface OnGetListFavoritesProduct{
        void onGetData(ModelResultListFavoriteProduct data);
        void onGetError();
    }



    //// ==========================================
    public void setOnDeleteProductFromFavoritesProducts(String productNum ,OnDeleteProductFromFavoritesProducts onDeleteProductFromFavoritesProducts){
        this.onDeleteProductFromFavoritesProducts = onDeleteProductFromFavoritesProducts;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.deleteProductFromFavoritesProducts(productNum , dataLogin[0] , dataLogin[1] )
                .enqueue(new Callback<ModelResultListFavoriteProduct>() {
                    @Override
                    public void onResponse(Call<ModelResultListFavoriteProduct> call, Response<ModelResultListFavoriteProduct> response) {
                        onDeleteProductFromFavoritesProducts.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultListFavoriteProduct> call, Throwable t) {
                        onDeleteProductFromFavoritesProducts.onGetError();
                    }
                });
    }

    public interface OnDeleteProductFromFavoritesProducts{
        void onGetData(ModelResultListFavoriteProduct data);
        void onGetError();
    }

}
