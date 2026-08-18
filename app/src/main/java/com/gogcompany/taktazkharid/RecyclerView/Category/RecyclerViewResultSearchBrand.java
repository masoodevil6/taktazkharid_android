package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultBrandSearchProduct;

import java.util.List;

public class RecyclerViewResultSearchBrand extends RecyclerView.Adapter<RecyclerViewResultSearchBrand.ItemSearchBrand> {

    OnClickBrandSearched onClickBrandSearched;

    Context context;
    List<ModelResultBrandSearchProduct> listBrands;
    public RecyclerViewResultSearchBrand(Context context, List<ModelResultBrandSearchProduct> listBrands, OnClickBrandSearched onClickBrandSearched){
        this.context = context;
        this.listBrands = listBrands;
        this.onClickBrandSearched = onClickBrandSearched;
    }


    @NonNull
    @Override
    public ItemSearchBrand onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_result_search_brand, parent,false);
        ItemSearchBrand itemSearchBrand = new ItemSearchBrand(view);
        return itemSearchBrand;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSearchBrand holder, int position) {
        ModelResultBrandSearchProduct itemBrand = listBrands.get(position);
        int brandId = itemBrand.getBrandId();
        String brandTitleFa = itemBrand.getBrandTitleFa();
        //String brandTitleEN = itemBrand.getBrandTitleEn();
        String brandCategoryTitle = itemBrand.getCategoryBrand().getCategoryTitleFa();

        holder.titleBrand.setText(brandTitleFa);
        holder.titleCategory.setText(brandCategoryTitle);
        holder.itemBrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickBrandSearched.onClickBrand(brandId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listBrands.size();
    }

    public interface OnClickBrandSearched{
        void onClickBrand(int brandId);
    }

    public class ItemSearchBrand extends RecyclerView.ViewHolder{
        CardView itemBrand;
        TextView titleBrand , titleCategory;
        public ItemSearchBrand(@NonNull View itemView) {
            super(itemView);
            itemBrand = (CardView) itemView.findViewById(R.id.cardView_fragmentSearchBrand_itemBrand);
            titleBrand = (TextView) itemView.findViewById(R.id.textView_fragmentSearchBrand_titleBrand);
            titleCategory = (TextView) itemView.findViewById(R.id.textView_fragmentSearchBrand_titleCategory);
        }
    }
}
