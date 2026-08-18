package com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters;

import android.content.Context;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentOtherFilterSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelListOtherFilterSelected;
import com.gogcompany.taktazkharid.models.Category.ModelResultParentParamsSearchProduct;

import java.util.List;

public class LayoutOtherFilters {

    List<ModelListOtherFilterSelected> listOtherFiltersSelected;
    RecyclerViewParentOtherFilterSearchProduct recyclerViewParentOtherFilterSearchProduct;

    Context context;
    RecyclerView listOtherFilter;
    List<ModelResultParentParamsSearchProduct> listParams;
    OnCallBackDataOtherFilter onCallBackDataOtherFilter;
    public LayoutOtherFilters(Context context , RecyclerView listOtherFilter , List<ModelResultParentParamsSearchProduct> listParams , OnCallBackDataOtherFilter onCallBackDataOtherFilter){
        this.context = context;
        this.listOtherFilter = listOtherFilter;
        this.listParams = listParams;
        this.onCallBackDataOtherFilter = onCallBackDataOtherFilter;

        readyRecyclerViewParentOtherFilterSearchProduct();
    }

    private void readyRecyclerViewParentOtherFilterSearchProduct() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        listOtherFilter.setLayoutManager(linearLayoutManager);

        recyclerViewParentOtherFilterSearchProduct=
                new RecyclerViewParentOtherFilterSearchProduct(context, listParams, new RecyclerViewParentOtherFilterSearchProduct.OnCallBackDataOtherFilter() {
                    @Override
                    public void onOpenTab() {
                        onCallBackDataOtherFilter.onOpenTab();
                        recyclerViewParentOtherFilterSearchProduct.closeListOtherFilter();
                    }

                    @Override
                    public void onClickItem() {
                        onCallBackDataOtherFilter.onClickItem();
                    }
                });
        listOtherFilter.setAdapter(recyclerViewParentOtherFilterSearchProduct);
    }

    public void closeListOtherFilter(){
        recyclerViewParentOtherFilterSearchProduct.closeListOtherFilter();
    }

    public List<ModelListOtherFilterSelected> getListOtherFiltersSelected(){
        return recyclerViewParentOtherFilterSearchProduct.getListOtherFiltersSelected();
    }

    public void clearDataOtherFilterSearchProduct() {
        recyclerViewParentOtherFilterSearchProduct.clearAllDataOtherFilterSearchProduct();
        readyRecyclerViewParentOtherFilterSearchProduct();
    }

    public interface OnCallBackDataOtherFilter{
        void onOpenTab();
        void onClickItem();
    }

}
