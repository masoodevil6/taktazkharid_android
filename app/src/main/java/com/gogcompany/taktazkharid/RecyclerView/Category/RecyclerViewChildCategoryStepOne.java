package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithoutChild;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewChildCategoryStepOne extends RecyclerView.Adapter<RecyclerViewChildCategoryStepOne.ItemChildCategoryStepOne> {

    Context context;
    List<ModelResultCategoryWithoutChild> listCategoryChild;
    OnClickItemChildCategory onClickItemChildCategory;
    public RecyclerViewChildCategoryStepOne(Context context , List<ModelResultCategoryWithoutChild> listCategoryChild , OnClickItemChildCategory onClickItemChildCategory){
        this.context = context;
        this.listCategoryChild = listCategoryChild;
        this.onClickItemChildCategory = onClickItemChildCategory;
    }


    @NonNull
    @Override
    public ItemChildCategoryStepOne onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_child_item_category_step_one , parent , false);
        ItemChildCategoryStepOne itemChildCategoryStepOne = new ItemChildCategoryStepOne(view);
        return itemChildCategoryStepOne;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemChildCategoryStepOne holder, int position) {
        ModelResultCategoryWithoutChild itemChildCategory = listCategoryChild.get(position);
        int categoryId = itemChildCategory.getCategoryId();
        String categoryTitleFa = itemChildCategory.getCategoryTitleFa();
        //String categoryTitleEn = itemChildCategory.getCategoryTitleEn();

        String DefaultSrc = URL_SITE + "public/picture/navigation/0/category-step-2.png";
        String imgSrc = URL_SITE + "public/picture/navigation/"+categoryId+"/nav.png";

        Picasso.with(context).load(imgSrc).into(holder.imgChildCategory, new Callback() {
            @Override
            public void onSuccess() {

            }

            @Override
            public void onError() {
                Picasso.with(context).load(DefaultSrc).into(holder.imgChildCategory);
            }
        });


        holder.titleChildCategory.setText(categoryTitleFa);

        holder.itemChildCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemChildCategory.onCategoryClick(categoryId);
            }
        });
    }

    public interface OnClickItemChildCategory{
        void onCategoryClick(int categoryId);
    }


    @Override
    public int getItemCount() {
        return listCategoryChild.size();
    }

    public class ItemChildCategoryStepOne extends RecyclerView.ViewHolder{
        CardView itemChildCategory;
        ImageView imgChildCategory;
        TextView titleChildCategory;
        public ItemChildCategoryStepOne(@NonNull View itemView) {
            super(itemView);
            itemChildCategory = (CardView) itemView.findViewById(R.id.cardView_recyclerViewCategoryChildStepOne_itemChildCategory);
            imgChildCategory = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewCategoryChildStepOne_imgChildCategory);
            titleChildCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewCategoryChildStepOne_titleChildCategory);
        }
    }
}
