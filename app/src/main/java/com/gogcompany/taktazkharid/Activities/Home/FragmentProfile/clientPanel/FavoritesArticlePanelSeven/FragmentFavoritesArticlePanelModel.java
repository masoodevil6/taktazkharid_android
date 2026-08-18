package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesArticlePanelSeven;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultArticleFavorites;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class FragmentFavoritesArticlePanelModel extends BaseModel {

    OnGetListArticleFavorites onGetListArticleFavorites;

    ApiLoginService apiLoginService;

    public FragmentFavoritesArticlePanelModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    //// ==============================================

    public void setActionListFavoritesArticle(int articleFavoriteIdForDelete , int pageArticle , OnGetListArticleFavorites onGetListArticleFavorites){
        this.onGetListArticleFavorites = onGetListArticleFavorites;

        if (articleFavoriteIdForDelete == 0){
            setOnGetListArticleFavorites(pageArticle);
        }
        else {
            setOnDeleteArticleFavorites(articleFavoriteIdForDelete);
        }
    }

    private void setOnGetListArticleFavorites(int pageArticle){
        String[] dataLogin = getDataLastLogin();
        apiLoginService.getListArticleFavorites(pageArticle , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultArticleFavorites>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultArticleFavorites>> call, Response<List<ModelResultArticleFavorites>> response) {
                        onGetListArticleFavorites.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultArticleFavorites>> call, Throwable t) {
                        onGetListArticleFavorites.onGetError();
                    }
                });
    }


    private void setOnDeleteArticleFavorites(int articleFavoriteId){
        String[] dataLogin = getDataLastLogin();
        apiLoginService.deleteArticleFavorites(articleFavoriteId , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<List<ModelResultArticleFavorites>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultArticleFavorites>> call, Response<List<ModelResultArticleFavorites>> response) {
                        onGetListArticleFavorites.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultArticleFavorites>> call, Throwable t) {
                        onGetListArticleFavorites.onGetError();
                    }
                });
    }


    public interface OnGetListArticleFavorites{
        void onGetData(List<ModelResultArticleFavorites> data);
        void onGetError();
    }
}
