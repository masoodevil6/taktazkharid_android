package com.gogcompany.taktazkharid.Activities.SearchProduct;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.Activities.SearchProduct.DialogComparision.BottomDialogListComparisionProduct;
import com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters.LayoutColorFilter;
import com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters.LayoutExistFilter;
import com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters.LayoutRangePrice;
import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListProductSearchProduct;
import com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters.LayoutBrandFilter;
import com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters.LayoutOtherFilters;
import com.gogcompany.taktazkharid.models.Category.ModelFilterSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelListBrandSelected;
import com.gogcompany.taktazkharid.models.Category.ModelListColorSelected;
import com.gogcompany.taktazkharid.models.Category.ModelListOtherFilterSelected;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.models.Category.ModelResultBrandsSearchProducts;
import com.gogcompany.taktazkharid.models.Category.ModelResultColorsSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultDataSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultListProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultParentParamsSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultSearchListProduct;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;
import com.gogcompany.taktazkharid.publicCode.PopupMenuSortSearchProduct;

import java.util.ArrayList;
import java.util.List;

public class SearchProductPresenter implements SearchProductContract.SearchProductPresenter {

    IntentBetweenActivity intentBetweenActivity;
    ModelFilterSearchProduct modelFilterSearchProduct;

    SearchProductContract.SearchProductView view;
    SearchProductModel searchProductModel;
    PopupMenuSortSearchProduct popupMenuSortSearchProduct;
    LoadingDataLayout loadingDataLayout;

    LayoutBrandFilter layoutBrandFilter;
    LayoutColorFilter layoutColorFilter;
    LayoutRangePrice layoutRangePrice;
    LayoutOtherFilters layoutOtherFilters;
    LayoutExistFilter layoutExistFilter;

    String searchProduct="";
    int page = 1;

    final int productInPage = 20;
    boolean existNextProduct = false;

    public static List<ModelListProductComparision> listProductComparision;
    List<ModelResultListProduct> listProducts;

    RecyclerViewListProductSearchProduct recyclerViewListProductSearchProduct;

    Context context;
    RelativeLayout layoutCheckExistNet;
    int categoryStep , categoryId;
    View viewListNav , layoutBrands , layoutColors , layoutFilterRangePrice , ViewExistFilter;
    RecyclerView listOtherFilter;
    public SearchProductPresenter(
            int categoryStep ,int  categoryId ,
            Context context,
            LinearLayout btnSort , RelativeLayout layoutCheckExistNet ,
            View viewListNav , View layoutBrands , View layoutColors ,View layoutFilterRangePrice ,
            RecyclerView listOtherFilter , View layoutExistFilter){

        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.viewListNav = viewListNav;
        this.layoutBrands = layoutBrands;
        this.layoutColors = layoutColors;
        this.layoutFilterRangePrice = layoutFilterRangePrice;
        this.listOtherFilter = listOtherFilter;
        this.ViewExistFilter = layoutExistFilter;
        popupMenuSortSearchProduct = new PopupMenuSortSearchProduct(context , btnSort);
        listProductComparision = new ArrayList<>();

        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        modelFilterSearchProduct = new ModelFilterSearchProduct();
    }


    @Override
    public void onAttach(SearchProductContract.SearchProductView view) {
        this.view = view;
        searchProductModel = new SearchProductModel();
        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetDataFirstLoad();
            }
        });
    }


    private void setOnGetDataFirstLoad() {
        searchProductModel.setOnGetDataFirstLoad(categoryId, new SearchProductModel.OnGetDataFirstLoad() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onGetData(ModelResultDataSearchProduct data) {
                new LayoutListNav(context , viewListNav , data.getNav());
                readyRecyclerViewResultBrandSearchProduct(data.getBrands());
                readyRecyclerViewResultColorsSearchProduct(data.getColors());
                readyRangePriceSearchProduct();
                readyRecyclerViewResultOtherFilterSearchProduct(data.getParams());
                readyExistFilterSearchProduct();

                ModelResultSearchListProduct dataProduct = data.getListProduct();
                listProducts = dataProduct.getProducts();
                int totalProduct = dataProduct.getNumProducts();
                view.setNumProductGet(totalProduct);
                readyListProductOnGetServer();

                if (productInPage*page < totalProduct){
                    existNextProduct = true;
                }
                else {
                    existNextProduct = false;
                }

                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }


    private void readyRecyclerViewResultBrandSearchProduct(List<ModelResultBrandsSearchProducts> brands) {
        layoutBrandFilter = new LayoutBrandFilter( categoryStep , categoryId , context, layoutBrands, brands, new LayoutBrandFilter.OnOpenFilterBrand() {
            @Override
            public void setDefaultBrandSelected() {
                List<ModelListBrandSelected> listBrandsSelected = layoutBrandFilter.getListBrandsSelected();
                modelFilterSearchProduct.setListBrandsSelected(listBrandsSelected);
                calculateResFilterSearch();
            }

            @Override
            public void onOpenTab() {
                closeAllTabFilter();
                layoutBrandFilter.openListBrandFilter();
            }

            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClickItem() {
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }


    private void readyRecyclerViewResultColorsSearchProduct(List<ModelResultColorsSearchProduct> colors) {
        layoutColorFilter = new LayoutColorFilter(context, layoutColors, colors, new LayoutColorFilter.OnOpenFilterColor() {
            @Override
            public void onOpenTab() {
                closeAllTabFilter();
                layoutColorFilter.openListColorFilter();
            }

            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClickItem() {
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void readyRangePriceSearchProduct() {
        layoutRangePrice = new LayoutRangePrice(context, layoutFilterRangePrice , new LayoutRangePrice.OnOpenFilterRangePrice() {
            @Override
            public void onOpenTab() {
                closeAllTabFilter();
                layoutRangePrice.openRangePriceFilter();
            }

            @Override
            public void onSubmit() {
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }


    private void readyRecyclerViewResultOtherFilterSearchProduct(List<ModelResultParentParamsSearchProduct> params) {
        layoutOtherFilters = new LayoutOtherFilters(context, listOtherFilter, params, new LayoutOtherFilters.OnCallBackDataOtherFilter() {
            @Override
            public void onOpenTab() {
                closeAllTabFilter();
            }

            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClickItem() {
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }


    private void readyExistFilterSearchProduct() {
        layoutExistFilter = new LayoutExistFilter(ViewExistFilter, new LayoutExistFilter.OnClickSwitchExistProduct() {
            @Override
            public void onClickSwitch() {
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }

    @Override
    public void onClickBtnSort() {
        popupMenuSortSearchProduct.showPopupMenu(new PopupMenuSortSearchProduct.OnclickItemPopupMenu() {
            @Override
            public void onClick(int id, String title) {
                view.onGetTitleClickItemPopupMenuSort(title);
                page = 1;
                setSubmitFilterSearchProduct();
            }
        });
    }

    @Override
    public void doSearchProduct(String searchProduct) {
        page = 1;
        this.searchProduct = searchProduct;
        setSubmitFilterSearchProduct();
    }

    private void closeAllTabFilter(){
        layoutBrandFilter.closeListBrandFilter();
        layoutColorFilter.closeListColorFilter();
        layoutRangePrice.closeRangePriceFilter();
        layoutOtherFilters.closeListOtherFilter();
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onClickDeleteAllFilter() {
        layoutBrandFilter.clearDataBrandFilterSearchProduct(false);
        layoutColorFilter.clearDataColorFilterSearchProduct(false);
        layoutRangePrice.clearFilterRangePriceSearchProduct(false);
        layoutOtherFilters.clearDataOtherFilterSearchProduct();
        layoutExistFilter.clearFilterExist();
        view.clearTextSearchProduct();
        page = 1;
        searchProduct = "";

        setSubmitFilterSearchProduct();
    }

    private void setSubmitFilterSearchProduct(){

        List<ModelListBrandSelected> listBrandsSelected = layoutBrandFilter.getListBrandsSelected();
        List<ModelListColorSelected> listColorsSelected =layoutColorFilter.getListColorsSelected();
        int minPrice = layoutRangePrice.getMinPrice();
        int maxPrice = layoutRangePrice.getMaxPrice();
        List<ModelListOtherFilterSelected> listOtherFiltersSelected = layoutOtherFilters.getListOtherFiltersSelected();
        Boolean existProduct = layoutExistFilter.getIsFilterExist();
        int sortFilter = popupMenuSortSearchProduct.getSortFilter();


        modelFilterSearchProduct.setListBrandsSelected(listBrandsSelected);
        modelFilterSearchProduct.setListColorsSelected(listColorsSelected);
        modelFilterSearchProduct.setListOtherFiltersSelected(listOtherFiltersSelected);
        modelFilterSearchProduct.setMinPrice(minPrice);
        modelFilterSearchProduct.setMaxPrice(maxPrice);
        modelFilterSearchProduct.setExistProduct(existProduct);
        modelFilterSearchProduct.setSortFilter(sortFilter);
        modelFilterSearchProduct.setSearchProduct(searchProduct);
        modelFilterSearchProduct.setPage(page);

        getDataMoreProduct(false);
    }






    @RequiresApi(api = Build.VERSION_CODES.M)
    private void readyListProductOnGetServer() {
        recyclerViewListProductSearchProduct =
                new RecyclerViewListProductSearchProduct(context, listProducts, new RecyclerViewListProductSearchProduct.OnclickProductList() {
                    @Override
                    public void onClickProduct(String productNum) {
                        intentBetweenActivity.goProductActivity( productNum);
                    }
                });

        calculateResFilterSearch();
        view.readyListProductOnGetServer(recyclerViewListProductSearchProduct);
    }


    @Override
    public void onGetMoreProductLoading() {
        if (existNextProduct){
            listProducts.add(null);
            recyclerViewListProductSearchProduct.notifyItemInserted(listProducts.size()-1);

            page ++;
            modelFilterSearchProduct.setPage(page);

            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    getDataMoreProduct(true);
                }
            }, 1000);

        }
    }

    private void getDataMoreProduct(boolean attach){

        searchProductModel.setOnGetMoreProductLoading(
                categoryId, categoryStep , modelFilterSearchProduct, new SearchProductModel.OnGetMoreProductLoading() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void onGetData(ModelResultSearchListProduct data) {

                        int totalProduct = data.getNumProducts();
                        view.setNumProductGet(totalProduct);
                        if (productInPage*page < totalProduct){
                            existNextProduct = true;
                        }
                        else {
                            existNextProduct = false;
                        }

                        if (attach){
                            listProducts.remove(listProducts.size() - 1);
                        }
                        else {
                            listProducts.clear();
                        }


                        listProducts.addAll(listProducts.size() , data.getProducts());
                        readyListProductOnGetServer();
                        view.completeLoadingMoreDataProduct();
                        layoutRangePrice.showBtnSubmitFilterRangePrice();
                    }

                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void onGetError() {
                        PopUpWindowMassage toastMassage = new PopUpWindowMassage(context);
                        toastMassage.showMassage(context.getString(R.string.errorGetMoreDataProductFromServer));
                        listProducts.remove(listProducts.size() - 1);
                        int scrollPosition = listProducts.size();
                        recyclerViewListProductSearchProduct.notifyItemRemoved(scrollPosition);
                        view.completeLoadingMoreDataProduct();
                        layoutRangePrice.showBtnSubmitFilterRangePrice();
                    }
                });

    }


    private void calculateResFilterSearch(){

        int countFilter = 0;
        countFilter += modelFilterSearchProduct.getListBrandsSelected().size();
        countFilter += modelFilterSearchProduct.getListColorsSelected().size();
        countFilter += modelFilterSearchProduct.getListOtherFiltersSelected().size();
        if (modelFilterSearchProduct.getMaxPrice()>0 && modelFilterSearchProduct.getMaxPrice()>0){
            countFilter ++;
        }
        if (modelFilterSearchProduct.getExistProduct()){
            countFilter ++;
        }
        if (!modelFilterSearchProduct.getSearchProduct().equals("")){
            countFilter ++;
        }

        view.getNumFilterForSearch(countFilter);
    }



    @Override
    public void onClickOpenDialogListComparision(FragmentManager fragmentManager) {
        BottomDialogListComparisionProduct bottomDialogListComparisionProduct =
                new BottomDialogListComparisionProduct(context, new BottomDialogListComparisionProduct.OnCallBackDialogComparision() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void gotoComparisionActivity() {
                        if (listProductComparision.size() >= 2){
                            intentBetweenActivity.goComparisonProductActivity(listProductComparision);
                        }
                        else {
                            Toast.makeText(
                                    context,
                                    context.getString(R.string.errorMinComparisionListProduct),
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void checkOffTextViewListComparision(TextView elementCheck) {
                        recyclerViewListProductSearchProduct.setOffCheckProductComparision(elementCheck);
                    }
                });
        bottomDialogListComparisionProduct.show(fragmentManager , "listComparisionProduct");
    }


    @Override
    public void onDetach() {
        view = null;
    }
}
