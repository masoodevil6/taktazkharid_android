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
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithoutChild;

import java.util.List;

public class RecyclerViewChildCategoryStepTwo extends RecyclerView.Adapter<RecyclerViewChildCategoryStepTwo.ItemChildCategoryStepOne> {

    Context context;
    List<ModelResultCategoryWithoutChild> listCategoryChild;
    OnClickItemChildCategory onClickItemChildCategory;
    public RecyclerViewChildCategoryStepTwo(Context context , List<ModelResultCategoryWithoutChild> listCategoryChild , OnClickItemChildCategory onClickItemChildCategory){
        this.context = context;
        this.listCategoryChild = listCategoryChild;
        this.onClickItemChildCategory = onClickItemChildCategory;
    }


    @NonNull
    @Override
    public ItemChildCategoryStepOne onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_child_item_category_step_two , parent , false);
        ItemChildCategoryStepOne itemChildCategoryStepOne = new ItemChildCategoryStepOne(view);
        return itemChildCategoryStepOne;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemChildCategoryStepOne holder, int position) {

        ModelResultCategoryWithoutChild itemChildCategory = listCategoryChild.get(position);
        int categoryId = itemChildCategory.getCategoryId();
        String categoryTitleFa = itemChildCategory.getCategoryTitleFa();
        //String categoryTitleEn = itemChildCategory.getCategoryTitleEn();

        holder.titleChildCategory.setText(categoryTitleFa);
        holder.itemChildCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemChildCategory.onCategoryClick(categoryId , "brand");
            }
        });



    }

    @Override
    public int getItemCount() {
        return listCategoryChild.size();
    }

    public interface OnClickItemChildCategory{
        void onCategoryClick(int categoryId , String type);
    }

    public class ItemChildCategoryStepOne extends RecyclerView.ViewHolder{
        CardView itemChildCategory;
        TextView titleChildCategory;

        public ItemChildCategoryStepOne(@NonNull View itemView) {
            super(itemView);
            itemChildCategory = (CardView) itemView.findViewById(R.id.cardView_recyclerViewCategoryChildStepTwo_itemChildCategory);
            titleChildCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewCategoryChildStepTwo_titleChildCategory);
        }
    }

}
