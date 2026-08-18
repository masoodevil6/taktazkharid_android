package com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog;

import android.content.Context;
import android.view.View;

import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchBrand;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchCategory;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewSearchHistory;
import com.gogcompany.taktazkharid.models.Category.ModelResultBrandSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategorySearch;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearch;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class SearchFragmentDialogPresenter implements SearchFragmentDialogContract.SearchFragmentDialogPresenter {

    IntentBetweenActivity intentBetweenActivity;
    LoadingDataLayout loadingDataLayout;

    SearchFragmentDialogContract.SearchFragmentDialogView view;
    SearchFragmentDialogModel searchFragmentDialogModel;

    Context context;
    View layoutCheckExistNet;
    public SearchFragmentDialogPresenter(Context context , View layoutCheckExistNet){
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
    }


    @Override
    public void onAttach(SearchFragmentDialogContract.SearchFragmentDialogView view) {
        this.view = view;
        searchFragmentDialogModel = new SearchFragmentDialogModel(context);
        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);

        getListSearchHistory();
    }


    @Override
    public void searchDataInserted(String search , Boolean attach) {
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                searchFragmentDialogModel.setOnSearchDataInserted(search, new SearchFragmentDialogModel.OnSearchDataInserted() {
                    @Override
                    public void onFinishSearch(ModelResultSearch data , List<String> listUserSearch) {
                        postDataSearchHistory(search , attach, listUserSearch);

                        RecyclerViewResultSearchProduct recyclerViewResultSearchProduct = null;
                        if (data.getListProduct().size() > 0){
                            recyclerViewResultSearchProduct = PostDataSearchProduct(data.getListProduct());
                        }

                        RecyclerViewResultSearchBrand recyclerViewResultSearchBrand = null;
                        if (data.getListBrand().size() > 0){
                            recyclerViewResultSearchBrand = PostDataSearchBrand(data.getListBrand());
                        }

                        RecyclerViewResultSearchCategory recyclerViewResultSearchCategory = null;
                        if (data.getListCategory().size() > 0){
                            recyclerViewResultSearchCategory = PostDataSearchCategory(data.getListCategory());
                        }

                        view.getResultSearch(recyclerViewResultSearchProduct , recyclerViewResultSearchBrand , recyclerViewResultSearchCategory);

                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void OnGetErrorSearch() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
            }
        });
    }




    private void postDataSearchHistory(String search , Boolean attach, List<String> listUserSearch){

        RecyclerViewSearchHistory recyclerViewSearchHistory = new RecyclerViewSearchHistory(
                context, listUserSearch, new RecyclerViewSearchHistory.OnClickItemSearchHistory() {
            @Override
            public void onclickItem(String string) {
                searchDataInserted(string , true);
            }

            @Override
            public void onDeleteItem(String string) {
                deleteFromListSearchHistory(string);
            }
        });

        view.getResultSearchUser(search ,attach, recyclerViewSearchHistory);
    }

    private void getListSearchHistory(){
        List<String> listUserSearch = searchFragmentDialogModel.setOnGetListSearchHistory("");
        postDataSearchHistory("" , false, listUserSearch);
        if (listUserSearch.size() > 0){
            searchDataInserted(listUserSearch.get(0) , false);
        }
    }

    private void deleteFromListSearchHistory(String deleteWordSearch){
        List<String> listUserSearch = searchFragmentDialogModel.setOnGetListSearchHistory(deleteWordSearch);
        postDataSearchHistory("" , false, listUserSearch);
    }



    private RecyclerViewResultSearchProduct PostDataSearchProduct(List<ModelResultProductSearch> listProduct) {
        RecyclerViewResultSearchProduct recyclerViewResultSearchProduct =
                new RecyclerViewResultSearchProduct(context, listProduct, new RecyclerViewResultSearchProduct.OnClickItemProductSearch() {
                    @Override
                    public void onClickItem(String productNum) {
                        intentBetweenActivity.goProductActivity(productNum);
                    }
                });
        return recyclerViewResultSearchProduct;

    }





    private RecyclerViewResultSearchBrand PostDataSearchBrand(List<ModelResultBrandSearchProduct> listBrand) {

        RecyclerViewResultSearchBrand recyclerViewResultSearchBrand =
                new RecyclerViewResultSearchBrand(context, listBrand, new RecyclerViewResultSearchBrand.OnClickBrandSearched() {
                    @Override
                    public void onClickBrand(int brandId) {
                        intentBetweenActivity.goSearchProductActivity(4 , brandId);
                    }
                });

        return recyclerViewResultSearchBrand;
    }





    private RecyclerViewResultSearchCategory PostDataSearchCategory(List<ModelResultCategorySearch> listCategory) {

        RecyclerViewResultSearchCategory recyclerViewResultSearchCategory =
                new RecyclerViewResultSearchCategory(context, listCategory, new RecyclerViewResultSearchCategory.OnSelectItemCategorySearched() {
                    @Override
                    public void onClickCategory(int categoryStep, int categoryId) {
                        if (categoryStep>=0 && categoryStep<=2){
                            intentBetweenActivity.goHomeActivity(categoryStep , categoryId , false , false);
                        }
                        else if (categoryStep>=3 && categoryStep<=4){
                            intentBetweenActivity.goSearchProductActivity(categoryStep , categoryId);
                        }
                    }
                });

        return recyclerViewResultSearchCategory;
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
