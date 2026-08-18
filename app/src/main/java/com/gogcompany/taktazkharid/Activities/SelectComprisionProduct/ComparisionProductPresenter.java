package com.gogcompany.taktazkharid.Activities.SelectComprisionProduct;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSelectProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultBrandCategory;
import com.gogcompany.taktazkharid.models.Product.ModelResultComparisionListProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.ArrayList;
import java.util.List;

public class ComparisionProductPresenter implements ComparisionProductContract.ComparisionProductPresenter {

    ComparisionProductContract.ComparisionProductView view;
    ComparisionProductModel comparisionProductModel;

    LoadingDataLayout loadingDataLayout;
    List<ModelResultBrandCategory> listBrands;
    List<ModelResultProductSearch> listProducts;

    RecyclerViewListSelectProductComparision recyclerViewListSelectProductComparision;
    boolean startSearch= false;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;

    int pageSearch=1;
    String SearchProduct = "";
    int BrandId = 0;

    Context context;
    int categoryId;
    String productSelected;
    View checkNet;
    public ComparisionProductPresenter(Context context , int categoryId , String productSelected, View checkNet){
        this.context = context;
        this.categoryId = categoryId;
        this.productSelected = productSelected;
        this.checkNet = checkNet;
    }


    @Override
    public void onAttach(ComparisionProductContract.ComparisionProductView view) {
        this.view = view;
        comparisionProductModel = new ComparisionProductModel(context , categoryId);
        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                doSearchProduct(1 , true);
            }
        });
    }

    @Override
    public void selectBrandSearchProduct(int positionBrand){
        if (startSearch){
            BrandId = listBrands.get(positionBrand).getBrandID();
            SearchProduct = "";
            pageSearch = 1;
            completeLoadingMoreData = false;
            view.clearTextSearchProduct();
            this.listProducts.clear();

            doSearchProduct(0 , false);
        }
        startSearch = true;
    }




    @Override
    public void addTextSearchProduct(String titleProduct) {
        SearchProduct = titleProduct;
        pageSearch = 1;
        completeLoadingMoreData = false;
        this.listProducts.clear();

        doSearchProduct(0 , false);
    }

    public void doSearchProduct(int getListBrands , boolean isForStart){
        comparisionProductModel.getOnDataComparisionListProduct(
                SearchProduct, BrandId, pageSearch, getListBrands, productSelected ,
                new ComparisionProductModel.OnDataComparisionListProduct() {
                    @Override
                    public void onGetData(ModelResultComparisionListProduct data) {

                        if (isForStart){
                            if (data.getListBrands().size()>0){
                                listBrands = data.getListBrands();
                                List<String> listTitleBrands = new ArrayList<>();
                                for (int i=0; i< data.getListBrands().size() ; i++){
                                    listTitleBrands.add(data.getListBrands().get(i).getBrandTitle());
                                }
                                view.readyLayoutComparisionProduct(listTitleBrands);
                            }

                            readyRecyclerViewSelectProductComparision(data.getListProducts());
                        }
                        else {
                            onGetMoreProductComparision(data.getListProducts());
                        }

                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }


    private void readyRecyclerViewSelectProductComparision(List<ModelResultProductSearch> listProducts) {
        this.listProducts = listProducts;

        recyclerViewListSelectProductComparision =
                new RecyclerViewListSelectProductComparision(context, listProducts,
                        new RecyclerViewListSelectProductComparision.OnClickItemProductComparision() {
                            @Override
                            public void onClickItem(String productNum, String productTitle) {
                                view.setOnClickItemProductComparision(productNum , productTitle);
                            }
                        });

        view.readyRecyclerViewSelectProductComparision(recyclerViewListSelectProductComparision);
    }


    @Override
    public void startGetMoreProductComparision(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listProducts.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreProductComparision();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreProductComparision(){
        listProducts.add(null);
        recyclerViewListSelectProductComparision.notifyItemInserted(listProducts.size() - 1);


        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                listProducts.remove(listProducts.size() - 1);
                int scrollPosition = listProducts.size();
                recyclerViewListSelectProductComparision.notifyItemRemoved(scrollPosition);

                ////
                pageSearch ++;
                doSearchProduct(0 , false);

            }
        }, 2000);
    }

    private void onGetMoreProductComparision(List<ModelResultProductSearch> listProducts){

        if (listProducts.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            this.listProducts.addAll(this.listProducts.size() , listProducts);
            recyclerViewListSelectProductComparision.notifyDataSetChanged();
        }

        loadingMoreData = false;
    }




    @Override
    public void onDetach() {
        view=null;
    }
}
