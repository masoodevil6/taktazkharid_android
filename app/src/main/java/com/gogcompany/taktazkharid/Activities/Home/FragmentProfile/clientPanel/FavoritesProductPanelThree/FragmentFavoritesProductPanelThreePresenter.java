package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesProductPanelThree;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewFormListProductFavoritesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCategoryFavoritesProduct;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultCategoriesInListFavoriteProduct;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultListFavoriteProduct;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultListProductInListFavoriteProduct;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentFavoritesProductPanelThreePresenter
        implements FragmentFavoritesProductPanelThreeContract.FragmentFavoritesProductPanelThreePresenter{

    FragmentFavoritesProductPanelThreeContract.FragmentFavoritesProductPanelThreeView view;
    FragmentFavoritesProductPanelThreeModel fragmentFavoritesProductPanelThreeModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;
    RecyclerViewFormListProductFavoritesProduct recyclerViewFormListProductFavoritesProduct;

    Context context;
    View layoutCheckExistNet;
    public FragmentFavoritesProductPanelThreePresenter(Context context , View layoutCheckExistNet){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }

    @Override
    public void onAttach(FragmentFavoritesProductPanelThreeContract.FragmentFavoritesProductPanelThreeView view) {
        this.view = view;
        fragmentFavoritesProductPanelThreeModel = new FragmentFavoritesProductPanelThreeModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        gotoSearchListDataFavoritesProduct();
    }

    private void gotoSearchListDataFavoritesProduct(){
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getListFavoritesProductClient();
            }
        });
    }

    private void getListFavoritesProductClient() {
        fragmentFavoritesProductPanelThreeModel.setOnGetListFavoritesProduct(
                new FragmentFavoritesProductPanelThreeModel.OnGetListFavoritesProduct() {
                    @Override
                    public void onGetData(ModelResultListFavoriteProduct data) {
                        readyRecyclerViewFormListProductFavoritesProduct(data.getListProducts());
                        readyRecyclerViewListCategoryFavoritesProduct(data.getCategories());
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                }
        );
    }


    private void readyRecyclerViewListCategoryFavoritesProduct(List<ModelResultCategoriesInListFavoriteProduct> categories) {
        RecyclerViewListCategoryFavoritesProduct recyclerViewListCategoryFavoritesProduct =
                new RecyclerViewListCategoryFavoritesProduct(context, categories,
                        new RecyclerViewListCategoryFavoritesProduct.onClickCategoryFavoritesProduct() {
                            @Override
                            public void onClickCategory(int categoryId) {
                                recyclerViewFormListProductFavoritesProduct.setOnClickItemCategoryFavoritesProduct(categoryId);
                            }
                        });

        view.readyRecyclerViewListCategoryFavoritesProduct(recyclerViewListCategoryFavoritesProduct);
    }


    private void readyRecyclerViewFormListProductFavoritesProduct(List<ModelResultListProductInListFavoriteProduct> listProducts) {
        recyclerViewFormListProductFavoritesProduct = new RecyclerViewFormListProductFavoritesProduct(context, listProducts,
                new RecyclerViewFormListProductFavoritesProduct.OnClickItemFavoritesProduct() {
                    @Override
                    public void onClickGoToProduct(String productNum) {
                        intentBetweenActivity.goProductActivity(productNum);
                    }

                    @Override
                    public void onClickDeleteProductFromListFavorites(String productNum) {
                        setOnDeleteProductFromFavoritesProducts(productNum);
                    }
                });

        view.readyRecyclerViewFormListProductFavoritesProduct(recyclerViewFormListProductFavoritesProduct);
    }


    private void setOnDeleteProductFromFavoritesProducts(String productNum){
        fragmentFavoritesProductPanelThreeModel.setOnDeleteProductFromFavoritesProducts(productNum,
                new FragmentFavoritesProductPanelThreeModel.OnDeleteProductFromFavoritesProducts() {
                    @Override
                    public void onGetData(ModelResultListFavoriteProduct data) {
                        gotoSearchListDataFavoritesProduct();
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorOnDeleteProductFromListFavorites) , Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
