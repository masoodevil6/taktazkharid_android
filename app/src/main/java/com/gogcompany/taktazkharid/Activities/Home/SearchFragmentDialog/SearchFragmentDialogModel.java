package com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiCategoryService;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearch;
import com.gogcompany.taktazkharid.publicCode.ListSearchHistory;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class SearchFragmentDialogModel {

    OnSearchDataInserted onSearchDataInserted;
    ListSearchHistory listSearchHistory;

    ApiCategoryService apiCategoryService;

    Context context;
    public SearchFragmentDialogModel(Context context){
        this.context = context;
        listSearchHistory = new ListSearchHistory(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiCategoryService = retrofit.create(ApiCategoryService.class);
    }


    /// ===========================
    public void setOnSearchDataInserted(String search , OnSearchDataInserted onSearchDataInserted){
        this.onSearchDataInserted = onSearchDataInserted;
        apiCategoryService.getListSearchWordInserted(search).enqueue(new Callback<ModelResultSearch>() {

            @Override
            public void onResponse(Call<ModelResultSearch> call, Response<ModelResultSearch> response) {
                onSearchDataInserted.onFinishSearch(response.body() , prepareListUserSearch(search));
            }

            @Override
            public void onFailure(Call<ModelResultSearch> call, Throwable t) {
                onSearchDataInserted.OnGetErrorSearch();
            }
        });
    }

    public interface OnSearchDataInserted{
        void onFinishSearch(ModelResultSearch data , List<String> listUserSearch);
        void OnGetErrorSearch();
    }

    private List<String> prepareListUserSearch(String search){
        return listSearchHistory.AddWordInListHistory(search);
    }

    public List<String> setOnGetListSearchHistory(String deleteString){
        return listSearchHistory.deleteWordFromListHistory(deleteString);
    }



}
