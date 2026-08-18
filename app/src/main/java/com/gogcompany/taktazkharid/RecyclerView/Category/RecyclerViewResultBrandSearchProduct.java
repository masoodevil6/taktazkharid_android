package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultBrandsSearchProducts;

import java.util.List;

public class RecyclerViewResultBrandSearchProduct extends RecyclerView.Adapter<RecyclerViewResultBrandSearchProduct.ItemBrandFilter> {


    Context context;
    List<ModelResultBrandsSearchProducts> listBrands;
    OnClickItemBrandFilter onClickItemBrandFilter;
    int categoryStep , categoryId;
    public RecyclerViewResultBrandSearchProduct(
            int categoryStep ,int  categoryId ,
            Context context ,
            List<ModelResultBrandsSearchProducts> listBrands,
            OnClickItemBrandFilter onClickItemBrandFilter){

        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.context = context;
        this.listBrands = listBrands;
        this.onClickItemBrandFilter = onClickItemBrandFilter;
    }

    @NonNull
    @Override
    public ItemBrandFilter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_value_filter, parent , false);
        ItemBrandFilter itemBrandFilter = new ItemBrandFilter(view);
        return itemBrandFilter;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemBrandFilter holder, int position) {
        ModelResultBrandsSearchProducts itemBrand = listBrands.get(position);
        int brandId = itemBrand.getBrandId();
        String brandTitleFa = itemBrand.getBrandTitleFa();
        String brandTitleEn = itemBrand.getBrandTitleEn();

        holder.checkBoxBrand.setText(brandTitleFa);
        holder.itemBrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!holder.checkBoxBrand.isChecked()){
                    onClickItemBrandFilter.addItemBrand(brandId , brandTitleFa , brandTitleEn);
                    holder.checkBoxBrand.setChecked(true);
                }
                else {
                    onClickItemBrandFilter.removeItemBrand(brandId , brandTitleFa , brandTitleEn);
                    holder.checkBoxBrand.setChecked(false);
                }
            }
        });

        if (position == listBrands.size()-1){
            holder.lineCheckBoxBrand.setVisibility(View.GONE);
        }

        if (categoryStep == 4 && categoryId==brandId){
            onClickItemBrandFilter.setDefaultBrandSelected(brandId , brandTitleFa , brandTitleEn);
            holder.checkBoxBrand.setChecked(true);
        }

    }

    @Override
    public int getItemCount() {
        return listBrands.size();
    }


    public interface OnClickItemBrandFilter{
        void setDefaultBrandSelected(int BrandId , String BrandTitle , String value);
        void addItemBrand(int BrandId , String BrandTitle , String value);
        void removeItemBrand(int BrandId , String BrandTitle , String value);
    }

    public class ItemBrandFilter extends RecyclerView.ViewHolder{
        RelativeLayout itemBrand;
        CheckBox checkBoxBrand;
        View lineCheckBoxBrand;
        public ItemBrandFilter(@NonNull View itemView) {
            super(itemView);
            itemBrand = (RelativeLayout) itemView.findViewById(R.id.relativeLayout_recyclerViewListValueFilter_itemValue);
            checkBoxBrand = (CheckBox) itemView.findViewById(R.id.checkBox_recyclerViewListValueFilter_checkBoxValue);
            lineCheckBoxBrand = (View) itemView.findViewById(R.id.view_recyclerViewListValueFilter_lineCheckBoxValue);
        }
    }
}
