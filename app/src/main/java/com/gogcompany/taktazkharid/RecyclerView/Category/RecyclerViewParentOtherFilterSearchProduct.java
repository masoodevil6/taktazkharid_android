package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelListOtherFilterSelected;
import com.gogcompany.taktazkharid.models.Category.ModelResultParentParamsSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultValueParamsSearchProduct;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewParentOtherFilterSearchProduct extends RecyclerView.Adapter<RecyclerViewParentOtherFilterSearchProduct.ItemParentFilter> {

    List<ModelListOtherFilterSelected> listOtherFiltersSelected;

    ItemParentFilter itemViewHolder;

    Context context;
    List<ModelResultParentParamsSearchProduct> listParentOtherSearchProduct;
    OnCallBackDataOtherFilter onCallBackDataOtherFilter;

    List<LinearLayout> listLayoutOtherFilter = new ArrayList<>();
    List<ImageView> listIconOtherFilter = new ArrayList<>();
    List<Boolean> listIsOpenOtherFilter = new ArrayList<>();

    public RecyclerViewParentOtherFilterSearchProduct(
            Context context ,
            List<ModelResultParentParamsSearchProduct> listParentOtherSearchProduct ,
            OnCallBackDataOtherFilter onCallBackDataOtherFilter){
        this.context = context;
        this.listParentOtherSearchProduct = listParentOtherSearchProduct;
        this.onCallBackDataOtherFilter = onCallBackDataOtherFilter;
        listOtherFiltersSelected = new ArrayList<>();
    }

    @NonNull
    @Override
    public ItemParentFilter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_parent_other_filter_search_product , parent , false);
        ItemParentFilter itemParentFilter = new ItemParentFilter(view);
        return itemParentFilter;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParentFilter holder, int position) {
        itemViewHolder = holder;

        ModelResultParentParamsSearchProduct itemParentOtherFilter = listParentOtherSearchProduct.get(position);
        //int attrParentId = itemParentOtherFilter.getAttrParentId();
        String attrParentTitle = itemParentOtherFilter.getAttrParentTitle();
        //listValuesFilter = itemParentOtherFilter.getValuesParams();

        holder.titleOtherFilter.setText(attrParentTitle);
        holder.tabPosition = position;
        holder.listValuesFilter = itemParentOtherFilter.getValuesParams();

        listLayoutOtherFilter.add(holder.layoutOtherBrand);
        listIconOtherFilter.add(holder.iconOtherFilter);
        listIsOpenOtherFilter.add(false);

        holder.readyRecyclerViewResultOtherFilterSearchProduct();
    }

    @Override
    public int getItemCount() {
        return listParentOtherSearchProduct.size();
    }


    public void clearAllDataOtherFilterSearchProduct() {
        listOtherFiltersSelected.clear();
    }

    public void closeListOtherFilter(){
        for (int i=0; i<listParentOtherSearchProduct.size() ; i++){
            listLayoutOtherFilter.get(i).setVisibility(View.GONE);
            listIconOtherFilter.get(i).setImageDrawable(itemViewHolder.iconOpenFolder);
            listIsOpenOtherFilter.set(i , false);
        }
    }

    public interface OnCallBackDataOtherFilter{
        void onOpenTab();
        void onClickItem();
    }

    public List<ModelListOtherFilterSelected> getListOtherFiltersSelected(){
        return listOtherFiltersSelected;
    }


    public class ItemParentFilter extends RecyclerView.ViewHolder{

        int tabPosition = 0;
        List<ModelResultValueParamsSearchProduct> listValuesFilter;

        CardView btnOtherFilter;
        ImageView iconOtherFilter;
        LinearLayout layoutOtherBrand;
        TextView deleteOtherBrand , titleOtherFilter;
        RecyclerView valueOtherFilter;
        Drawable iconOpenFolder , iconCloseFolder;

        public ItemParentFilter(@NonNull View itemView) {
            super(itemView);
            btnOtherFilter = (CardView) itemView.findViewById(R.id.cardView_searchProductActivity_btnOtherFilter);
            iconOtherFilter = (ImageView) itemView.findViewById(R.id.imageView_searchProductActivity_iconOtherFilter);
            layoutOtherBrand = (LinearLayout) itemView.findViewById(R.id.LinearLayout_searchProductActivity_layoutOtherBrand);
            deleteOtherBrand = (TextView) itemView.findViewById(R.id.textView_searchProductActivity_deleteOtherBrand);
            titleOtherFilter = (TextView) itemView.findViewById(R.id.textView_searchProductActivity_titleOtherFilter);
            valueOtherFilter = (RecyclerView) itemView.findViewById(R.id.recyclerView_searchProductActivity_valueOtherFilter);
            iconOpenFolder =  ContextCompat.getDrawable(context , R.drawable.icon_open_white);
            iconCloseFolder =  ContextCompat.getDrawable(context , R.drawable.icon_close_white);


            btnOtherFilter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!listIsOpenOtherFilter.get(tabPosition)){
                        onCallBackDataOtherFilter.onOpenTab();
                        openListOtherFilter();
                    }
                    else {
                        onCallBackDataOtherFilter.onOpenTab();
                    }
                }
            });

            deleteOtherBrand.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearDataOtherFilterSearchProduct();
                }
            });


        }



        public void openListOtherFilter(){
            layoutOtherBrand.setVisibility(View.VISIBLE);
            iconOtherFilter.setImageDrawable(itemViewHolder.iconCloseFolder);
            listIsOpenOtherFilter.set(tabPosition , true);
        }


        private void readyRecyclerViewResultOtherFilterSearchProduct() {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
            valueOtherFilter.setLayoutManager(linearLayoutManager);

            RecyclerViewValueOtherFilterSearchProduct recyclerViewValueOtherFilterSearchProduct =
                    new RecyclerViewValueOtherFilterSearchProduct(context, listValuesFilter, new RecyclerViewValueOtherFilterSearchProduct.OnClickItemOtherFilter() {
                        @Override
                        public void addItemOther(int attrValueId, String attrValueTitle) {
                            addOtherFilterToOtherFilterSelected(attrValueId , attrValueTitle);
                            onCallBackDataOtherFilter.onClickItem();
                        }

                        @Override
                        public void removeItemOther(int attrValueId, String attrValueTitle) {
                            removeOtherFilterToOtherFilterSelected(attrValueId , attrValueTitle);
                            onCallBackDataOtherFilter.onClickItem();
                        }
                    });
            valueOtherFilter.setAdapter(recyclerViewValueOtherFilterSearchProduct);
        }


        private void addOtherFilterToOtherFilterSelected(int attrValueId, String attrValueTitle){
            ModelListOtherFilterSelected itemOtherFilter = new ModelListOtherFilterSelected();
            itemOtherFilter.setAttrValueId(attrValueId);
            itemOtherFilter.setValue(attrValueTitle);
            listOtherFiltersSelected.add(itemOtherFilter);
        }

        private void removeOtherFilterToOtherFilterSelected(int attrValueId, String attrValueTitle){
            for (int i=0 ; i< listOtherFiltersSelected.size() ; i++){
                if (listOtherFiltersSelected.get(i).getAttrValueId()== attrValueId&&
                        listOtherFiltersSelected.get(i).getValue().equals(attrValueTitle)){
                    listOtherFiltersSelected.remove(i);
                    break;
                }
            }
        }



        public void clearDataOtherFilterSearchProduct() {

            for (int i=0; i<listOtherFiltersSelected.size() ; i++){
                for (int j=0 ; j<listValuesFilter.size() ; j++){
                    if (listOtherFiltersSelected.get(i).getAttrValueId()== listValuesFilter.get(j).getAttrValueId() &&
                            listOtherFiltersSelected.get(i).getValue().equals(listValuesFilter.get(j).getAttrValueTitle())){
                        listOtherFiltersSelected.remove(i);
                        break;
                    }
                }
            }

            readyRecyclerViewResultOtherFilterSearchProduct();
            onCallBackDataOtherFilter.onClickItem();
        }

    }
}
