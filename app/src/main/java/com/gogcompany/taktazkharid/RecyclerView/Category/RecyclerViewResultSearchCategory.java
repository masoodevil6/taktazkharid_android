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
import com.gogcompany.taktazkharid.models.Category.ModelResultCategorySearch;

import java.util.List;

public class RecyclerViewResultSearchCategory extends RecyclerView.Adapter<RecyclerViewResultSearchCategory.ItemCategorySearched>{

    OnSelectItemCategorySearched onSelectItemCategorySearched;

    Context context;
    List<ModelResultCategorySearch> listCategories;
    public RecyclerViewResultSearchCategory(Context context, List<ModelResultCategorySearch> listCategories, OnSelectItemCategorySearched onSelectItemCategorySearched){
        this.context = context;
        this.listCategories = listCategories;
        this.onSelectItemCategorySearched = onSelectItemCategorySearched;
    }

    @NonNull
    @Override
    public ItemCategorySearched onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_result_search_category, parent,false);
        ItemCategorySearched itemCategorySearched =new ItemCategorySearched(view);
        return itemCategorySearched;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemCategorySearched holder, int position) {
        ModelResultCategorySearch itemCategory = listCategories.get(position);
        int categoryId = itemCategory.getCategoryId();
        String categoryTitleFa = itemCategory.getCategoryTitleFa();
        int categoryStep = itemCategory.getCategoryStep();
        String categoryParentTitleFa = itemCategory.getParentCategory().getParentCategoryTitleFa();

        holder.titleCategory.setText(categoryTitleFa);
        if (categoryParentTitleFa.equals("")){
            holder.fromParentCategory.setVisibility(View.GONE);
            holder.titleParentCategory.setVisibility(View.GONE);
        }
        else {
            holder.titleParentCategory.setText(categoryParentTitleFa);
        }
        holder.itemCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSelectItemCategorySearched.onClickCategory(categoryStep , categoryId);
            }
        });

    }

    @Override
    public int getItemCount() {
        return listCategories.size();
    }

    public interface OnSelectItemCategorySearched{
        void onClickCategory(int categoryStep , int categoryId);
    }

    public class ItemCategorySearched extends RecyclerView.ViewHolder{
        CardView itemCategory;
        TextView titleCategory ,fromParentCategory ,  titleParentCategory;
        public ItemCategorySearched(@NonNull View itemView) {
            super(itemView);
            itemCategory = (CardView) itemView.findViewById(R.id.cardView_fragmentSearchCategory_itemCategory);
            titleCategory = (TextView) itemView.findViewById(R.id.textView_fragmentSearchCategory_titleCategory);
            fromParentCategory = (TextView) itemView.findViewById(R.id.textView_fragmentSearchCategory_fromParentCategory);
            titleParentCategory = (TextView) itemView.findViewById(R.id.textView_fragmentSearchCategory_titleParentCategory);
        }
    }
}
