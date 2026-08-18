package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithChild;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithoutChild;

import java.util.List;

public class RecyclerViewParentCategoryStepOne extends RecyclerView.Adapter<RecyclerViewParentCategoryStepOne.ItemParentCategoryStepOne> {

    Context context;
    List<ModelResultCategoryWithChild> listCategoryParent;
    OnClickItemChildCategory onClickItemChildCategory;
    public RecyclerViewParentCategoryStepOne(Context context , List<ModelResultCategoryWithChild> listCategoryParen , OnClickItemChildCategory onClickItemChildCategory){
        this.context = context;
        this.listCategoryParent = listCategoryParen;
        this.onClickItemChildCategory = onClickItemChildCategory;
    }


    @NonNull
    @Override
    public ItemParentCategoryStepOne onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_parent_item_category_step_one , parent , false);
        ItemParentCategoryStepOne itemParentCategoryStepOne = new ItemParentCategoryStepOne(view);
        return itemParentCategoryStepOne;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParentCategoryStepOne holder, int position) {
        ModelResultCategoryWithChild itemParentCategory = listCategoryParent.get(position);
        //int categoryId = itemParentCategory.getCategoryId();
        String categoryTitleFa = itemParentCategory.getCategoryTitleFa();
        //String categoryTitleEn = itemParentCategory.getCategoryTitleEn();
        List<ModelResultCategoryWithoutChild> listCategoryChild= itemParentCategory.getCategoryChildren();
        RecyclerViewChildCategoryStepOne recyclerViewChildCategoryStepOne =
                new RecyclerViewChildCategoryStepOne(context, listCategoryChild, new RecyclerViewChildCategoryStepOne.OnClickItemChildCategory() {
                    @Override
                    public void onCategoryClick(int categoryId) {
                        onClickItemChildCategory.onCategoryClick(categoryId);
                    }
                });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                context , RecyclerView.HORIZONTAL , false
        );

        holder.titleCategory.setText(categoryTitleFa);
        holder.listChildCategory.setLayoutManager(linearLayoutManager);
        holder.listChildCategory.setAdapter(recyclerViewChildCategoryStepOne);

        if (position == listCategoryParent.size()-1){
            holder.line.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return listCategoryParent.size();
    }

    public interface OnClickItemChildCategory{
        void onCategoryClick(int categoryId);
    }

    public class ItemParentCategoryStepOne extends RecyclerView.ViewHolder{
        TextView titleCategory;
        RecyclerView listChildCategory;
        View line;
        public ItemParentCategoryStepOne(@NonNull View itemView) {
            super(itemView);
            titleCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewCategoryParentStepOne_titleCategory);
            line = (View) itemView.findViewById(R.id.view_recyclerViewCategoryParentStepOne_line);
            listChildCategory = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewCategoryParentStepOne_listChildCategory);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                    context ,
                    RecyclerView.VERTICAL,
                    false
            );
            listChildCategory.setLayoutManager(linearLayoutManager);
        }
    }
}
