package com.gogcompany.taktazkharid.Activities.ComparisionProduct;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.SelectComprisionProduct.ComparisionProductView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParentProductComparision;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListProductForComparision;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelListProductComparisonSelected;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrParentProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrProductComparision;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;
import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;

import java.util.List;

public class ComparisionProductPresenter implements ComparisionProductContract.ComparisionProductPresenter {

    private final String BACK_STACK_LIST_COMPARISION_PRODUCT = "LIST_PORODUCT_COMPARISION";

    ComparisionProductContract.ComparisionProductView view;
    ComparisionProductModel comparisionProductModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;

    String productsNum = "";
    int CategoryParent = 0;

    Context context;
    List<ModelListProductComparision> listProductComparision;
    FragmentManager fragmentManager;
    View checkNet;
    View listNav;
    public ComparisionProductPresenter(
            Context context , List<ModelListProductComparision> listProductComparision , FragmentManager fragmentManager ,
            View checkNet , View listNav){
        this.context = context;
        this.listProductComparision = listProductComparision;
        this.fragmentManager = fragmentManager;
        this.checkNet = checkNet;
        this.listNav = listNav;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }

    @Override
    public void onAttach(ComparisionProductContract.ComparisionProductView view) {
        this.view = view;
        comparisionProductModel = new ComparisionProductModel(context , listProductComparision);

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetDataAttrProductComparision();
            }
        });
    }

    private void setOnGetDataAttrProductComparision() {
        comparisionProductModel.setOnGetDataAttrProductComparision(
                listProductComparision,
                new ComparisionProductModel.OnGetDataAttrProductComparision() {
                    @Override
                    public void onGetData(ModelResultAttrProductComparision data) {

                        if (data.getListProducts().size() > 0){

                            for(int i=0 ; i< data.getListProducts().size() ; i++){
                                productsNum += data.getListProducts().get(i).getProductNum();
                                if (i < data.getListProducts().size() - 1){
                                    productsNum += ",";
                                }
                            }
                            CategoryParent = data.getListProducts().get(0).getCategoryParentId();

                            new LayoutListNav(context , listNav , data.getNav());

                            readyRecyclerViewListProductForComparision(data.getListProducts());

                            readyRecyclerViewListParentProductComparision(data.getListParentAttr());

                            loadingDataLayout.finishLoadingData();
                        }
                        else {
                            Toast.makeText(context , context.getString(R.string.errGetListProductForComparision) , Toast.LENGTH_SHORT).show();
                            view.getErrorAndGotoLastActivity();
                        }

                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }


    private void readyRecyclerViewListProductForComparision(List<ModelListProductComparisonSelected> listProducts) {

        RecyclerViewListProductForComparision recyclerViewListProductForComparision =
                new RecyclerViewListProductForComparision(context, listProducts,
                        new RecyclerViewListProductForComparision.OnClickProductComparision() {
                            @Override
                            public void onClickProduct(String productNum) {
                                intentBetweenActivity.goProductActivity(productNum);
                            }
                        });

        view.readyRecyclerViewListProductForComparision(recyclerViewListProductForComparision);

    }


    private void readyRecyclerViewListParentProductComparision(List<ModelResultAttrParentProductComparision> listParentAttr) {
        RecyclerViewListParentProductComparision recyclerViewListParentProductComparision =
                new RecyclerViewListParentProductComparision(context , listParentAttr);
        view.readyRecyclerViewListParentProductComparision(recyclerViewListParentProductComparision);
    }


    @Override
    public void showDialogFragmentListProductComparision() {

        ComparisionProductView comparisionProductView =
                new ComparisionProductView(CategoryParent , productsNum , new ComparisionProductView.OnClickItemProductComparision() {
                    @Override
                    public void onClickItem(String productNum, String productTitle) {
                        gotoComparisionProducts(productNum , productTitle);
                    }
                });
        comparisionProductView.show(fragmentManager , BACK_STACK_LIST_COMPARISION_PRODUCT);
    }

    private void gotoComparisionProducts(String productNum, String productTitle) {
        ModelListProductComparision productSelected = new ModelListProductComparision();
        productSelected.setProductNum(productNum);
        productSelected.setProductTitle(productTitle);
        listProductComparision.add(productSelected);
        intentBetweenActivity.goComparisonProductActivity(listProductComparision);
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
