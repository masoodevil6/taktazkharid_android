package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithChild;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryWithoutChild;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewParentCategoryStepTwo extends RecyclerView.Adapter<RecyclerViewParentCategoryStepTwo.ItemParentCategoryStepTwo> {


    Context context;
    List<ModelResultCategoryWithChild> listCategoryParent;
    OnClickItemChildCategory onClickItemChildCategory;
    public RecyclerViewParentCategoryStepTwo(Context context , List<ModelResultCategoryWithChild> listCategoryParent , OnClickItemChildCategory onClickItemChildCategory){
        this.context = context;
        this.listCategoryParent = listCategoryParent;
        this.onClickItemChildCategory = onClickItemChildCategory;
    }

    @NonNull
    @Override
    public ItemParentCategoryStepTwo onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_parent_item_category_step_two , parent , false);
        ItemParentCategoryStepTwo itemParentCategoryStepTwo = new ItemParentCategoryStepTwo(view);
        return itemParentCategoryStepTwo;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParentCategoryStepTwo holder, int position) {
        ModelResultCategoryWithChild itemParentCategory = listCategoryParent.get(position);
        int categoryId = itemParentCategory.getCategoryId();
        String categoryTitleFa = itemParentCategory.getCategoryTitleFa();
        //String categoryTitleEn = itemParentCategory.getCategoryTitleEn();
        List<ModelResultCategoryWithoutChild> listCategoryChild= itemParentCategory.getCategoryChildren();

        String DefaultSrc = URL_SITE + "public/picture/navigation/0/category-step-3.png";
        String imgSrc = URL_SITE + "public/picture/navigation/"+categoryId+"/nav.png";

        Picasso.with(context).load(imgSrc).into(holder.imgCategory, new Callback() {
            @Override
            public void onSuccess() {

            }

            @Override
            public void onError() {
                Picasso.with(context).load(DefaultSrc).into(holder.imgCategory);
            }
        });


        holder.titleCategory.setText(categoryTitleFa);

        holder.titleCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemChildCategory.onCategoryClick(categoryId , "category");
            }
        });
        holder.imgCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemChildCategory.onCategoryClick(categoryId , "category");
            }
        });

        RecyclerViewChildCategoryStepTwo recyclerViewChildCategoryStepTwo =
                new RecyclerViewChildCategoryStepTwo(context, listCategoryChild, new RecyclerViewChildCategoryStepTwo.OnClickItemChildCategory() {
                    @Override
                    public void onCategoryClick(int categoryId, String type) {
                        onClickItemChildCategory.onCategoryClick(categoryId , type);
                    }
                });

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                context , RecyclerView.HORIZONTAL , false
        );
        holder.listChildCategory.setLayoutManager(linearLayoutManager);
        holder.listChildCategory.setAdapter(recyclerViewChildCategoryStepTwo);

        if (position == listCategoryParent.size()-1){
            holder.line.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return listCategoryParent.size();
    }

    public interface OnClickItemChildCategory{
        void onCategoryClick(int categoryId , String type);
    }

    public class ItemParentCategoryStepTwo extends RecyclerView.ViewHolder{

        TextView titleCategory;
        ImageView imgCategory;
        RecyclerView listChildCategory;
        View line;
        public ItemParentCategoryStepTwo(@NonNull View itemView) {
            super(itemView);
            titleCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewCategoryParentStepTwo_titleCategory);
            imgCategory = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewCategoryParentStepTwo_imgCategory);
            line = (View) itemView.findViewById(R.id.view_recyclerViewCategoryParentStepTwo_line);
            listChildCategory = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewCategoryParentStepTwo_listChildCategory);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                    context ,
                    RecyclerView.VERTICAL,
                    false
            );
            listChildCategory.setLayoutManager(linearLayoutManager);
        }
    }
}
