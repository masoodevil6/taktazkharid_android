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
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultColorSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelListColorSelected;
import com.gogcompany.taktazkharid.models.Category.ModelResultColorsSearchProduct;

import java.util.ArrayList;
import java.util.List;

public class LayoutColorFilter {

    Boolean isOpenColorFilter= false;
    CardView btnColorFilter;
    ImageView iconColorFilter;
    RecyclerView colors;
    LinearLayout layoutFilterColor;
    TextView deleteFilterColor;

    Drawable iconOpenFolder , iconCloseFolder;

    Context context;
    List<ModelResultColorsSearchProduct> listColors;
    List<ModelListColorSelected> listColorsSelected;
    OnOpenFilterColor onOpenFilterColor;
    public LayoutColorFilter(Context context , View view , List<ModelResultColorsSearchProduct> listColors , OnOpenFilterColor onOpenFilterColor){
        this.context = context;
        this.listColors = listColors;
        this.onOpenFilterColor = onOpenFilterColor;
        listColorsSelected = new ArrayList<>();

        btnColorFilter = (CardView) view.findViewById(R.id.cardView_searchProductActivity_btnColorFilter);
        iconColorFilter = (ImageView) view.findViewById(R.id.imageView_searchProductActivity_iconColorFilter);
        layoutFilterColor = (LinearLayout) view.findViewById(R.id.LinearLayout_searchProductActivity_layoutFilterColor);
        deleteFilterColor = (TextView) view.findViewById(R.id.textView_searchProductActivity_deleteFilterColor);
        colors = (RecyclerView) view.findViewById(R.id.recyclerView_searchProductActivity_Colors);

        iconOpenFolder =  ContextCompat.getDrawable(context , R.drawable.icon_open_white);
        iconCloseFolder =  ContextCompat.getDrawable(context , R.drawable.icon_close_white);

        actionColorFilterSearchProduct();
    }


    private void actionColorFilterSearchProduct(){

        btnColorFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isOpenColorFilter){
                    onOpenFilterColor.onOpenTab();
                }
                else {
                    closeListColorFilter();
                }
            }
        });

        deleteFilterColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearDataColorFilterSearchProduct(true);
            }
        });

        readyRecyclerViewResultColorsSearchProduct(listColors);
    }


    private void readyRecyclerViewResultColorsSearchProduct(List<ModelResultColorsSearchProduct> listColors) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        colors.setLayoutManager(linearLayoutManager);

        RecyclerViewResultColorSearchProduct recyclerViewResultColorSearchProduct =
                new RecyclerViewResultColorSearchProduct(context, listColors, new RecyclerViewResultColorSearchProduct.OnClickItemColorFilter() {
                    @Override
                    public void addItemColor(int colorId, String colorTitle, String colorHex , String value) {
                        addColorToColorssSelected(colorId , colorTitle , colorHex , value);
                        onOpenFilterColor.onClickItem();
                    }

                    @Override
                    public void removeItemColor(int colorId, String colorTitle, String colorHex , String value) {
                        removeColorFormColorssSelected(colorId , colorTitle , colorHex , value);
                        onOpenFilterColor.onClickItem();
                    }
                });

        colors.setAdapter(recyclerViewResultColorSearchProduct);
    }

    private void addColorToColorssSelected(int colorId, String colorTitle, String colorHex , String value){
        ModelListColorSelected itemColor = new ModelListColorSelected();
        itemColor.setColorId(colorId);
        itemColor.setColorTitle(colorTitle);
        itemColor.setColorHex(colorHex);
        itemColor.setValue(value);
        listColorsSelected.add(itemColor);
    }

    private void removeColorFormColorssSelected(int colorId, String colorTitle, String colorHex , String value){
        for (int i=0 ; i< listColorsSelected.size() ; i++){
            if (listColorsSelected.get(i).getColorId()== colorId&&
                    listColorsSelected.get(i).getValue().equals(value)){
                listColorsSelected.remove(i);
                break;
            }
        }
    }



    public void openListColorFilter(){
        layoutFilterColor.setVisibility(View.VISIBLE);
        iconColorFilter.setImageDrawable(iconCloseFolder);
        isOpenColorFilter = true;
    }

    public void closeListColorFilter(){
        layoutFilterColor.setVisibility(View.GONE);
        iconColorFilter.setImageDrawable(iconOpenFolder);
        isOpenColorFilter = false;
    }

    public interface OnOpenFilterColor{
        void onOpenTab();
        void onClickItem();
    }

    public void clearDataColorFilterSearchProduct(Boolean submit){
        listColorsSelected.clear();
        readyRecyclerViewResultColorsSearchProduct(listColors);
        if (submit){
            onOpenFilterColor.onClickItem();
        }
    }

    public List<ModelListColorSelected> getListColorsSelected(){
        return listColorsSelected;
    }
}
