package com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultBrandSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelListBrandSelected;
import com.gogcompany.taktazkharid.models.Category.ModelResultBrandsSearchProducts;

import java.util.ArrayList;
import java.util.List;

public class LayoutBrandFilter {

    Boolean isOpenBrandFilter= true;
    CardView btnBrandFilter;
    ImageView iconBrandFilter;
    LinearLayout layoutFilterBrand;
    RecyclerView Brands;
    TextView deleteFilterBrand;

    List<ModelListBrandSelected> listBrandsSelected;
    Drawable iconOpenFolder , iconCloseFolder;
    Context context;
    List<ModelResultBrandsSearchProducts> listBrands;
    OnOpenFilterBrand onOpenFilterBrand;
    int categoryStep , categoryId;
    public LayoutBrandFilter(
            int categoryStep ,int  categoryId ,
            Context context ,
            View view ,
            List<ModelResultBrandsSearchProducts> listBrands ,
            OnOpenFilterBrand onOpenFilterBrand){

        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.context = context;
        this.listBrands = listBrands;
        this.onOpenFilterBrand = onOpenFilterBrand;
        listBrandsSelected = new ArrayList<>();

        btnBrandFilter = (CardView) view.findViewById(R.id.cardView_searchProductActivity_btnBrandFilter);
        iconBrandFilter = (ImageView) view.findViewById(R.id.imageView_searchProductActivity_iconBrandFilter);
        layoutFilterBrand = (LinearLayout) view.findViewById(R.id.LinearLayout_searchProductActivity_layoutFilterBrand);
        deleteFilterBrand = (TextView) view.findViewById(R.id.textView_searchProductActivity_deleteFilterBrand);
        Brands = (RecyclerView) view.findViewById(R.id.recyclerView_searchProductActivity_Brands);

        iconOpenFolder =  ContextCompat.getDrawable(context , R.drawable.icon_open_white);
        iconCloseFolder =  ContextCompat.getDrawable(context , R.drawable.icon_close_white);


        actionBrandFilterSearchProduct();
    }

    private void actionBrandFilterSearchProduct() {

        btnBrandFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isOpenBrandFilter){
                    onOpenFilterBrand.onOpenTab();
                }
                else {
                    closeListBrandFilter();
                }
            }
        });

        deleteFilterBrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearDataBrandFilterSearchProduct(true);
            }
        });

        readyRecyclerViewResultBrandSearchProduct();

    }


    private void readyRecyclerViewResultBrandSearchProduct(){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        Brands.setLayoutManager(linearLayoutManager);

        RecyclerViewResultBrandSearchProduct recyclerViewResultBrandSearchProduct =
                new RecyclerViewResultBrandSearchProduct(
                        categoryStep , categoryId , context, listBrands,
                        new RecyclerViewResultBrandSearchProduct.OnClickItemBrandFilter() {

                            @Override
                            public void setDefaultBrandSelected(int BrandId, String BrandTitle, String value) {
                                addBrandToBrandsSelected(BrandId , BrandTitle , value);
                                onOpenFilterBrand.setDefaultBrandSelected();
                            }

                            @Override
                            public void addItemBrand(int BrandId, String BrandTitle, String value) {
                                addBrandToBrandsSelected(BrandId , BrandTitle , value);
                                onOpenFilterBrand.onClickItem();
                            }

                            @Override
                            public void removeItemBrand(int BrandId, String BrandTitle, String value) {
                                removeBrandFormBrandsSelected(BrandId , BrandTitle , value);
                                onOpenFilterBrand.onClickItem();
                            }
                        });
        Brands.setAdapter(recyclerViewResultBrandSearchProduct);
    }


    private void addBrandToBrandsSelected(int BrandId, String BrandTitle , String value){
        ModelListBrandSelected itemBrand = new ModelListBrandSelected();
        itemBrand.setBrandId(BrandId);
        itemBrand.setBrandTitle(BrandTitle);
        itemBrand.setValue(value);
        listBrandsSelected.add(itemBrand);
    }

    private void removeBrandFormBrandsSelected(int BrandId, String BrandTitle , String value){
        for (int i=0 ; i< listBrandsSelected.size() ; i++){
            if (listBrandsSelected.get(i).getBrandId()== BrandId&&
                    listBrandsSelected.get(i).getValue().equals(value)){
                listBrandsSelected.remove(i);
                break;
            }
        }
    }



    public void openListBrandFilter(){
        layoutFilterBrand.setVisibility(View.VISIBLE);
        iconBrandFilter.setImageDrawable(iconCloseFolder);
        isOpenBrandFilter = true;
    }

    public void closeListBrandFilter(){
        layoutFilterBrand.setVisibility(View.GONE);
        iconBrandFilter.setImageDrawable(iconOpenFolder);
        isOpenBrandFilter = false;
    }


    public interface OnOpenFilterBrand{
        void setDefaultBrandSelected();
        void onOpenTab();
        void onClickItem();
    }


    public void clearDataBrandFilterSearchProduct(Boolean submit){
        listBrandsSelected.clear();
        readyRecyclerViewResultBrandSearchProduct();
        if (submit){
            onOpenFilterBrand.onClickItem();
        }
    }

    public List<ModelListBrandSelected> getListBrandsSelected(){
        return listBrandsSelected;
    }

}
