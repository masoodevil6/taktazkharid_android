package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryInfo;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListNavStepSelection extends RecyclerView.Adapter<RecyclerViewListNavStepSelection.ItemNavStepThree> {

    List<ModelResultCategoryInfo> listNavStepThree;
    Context context;
    OnClickItemNavStepThree onClickItemNavStepThree;
    public RecyclerViewListNavStepSelection(Context context, List<ModelResultCategoryInfo> listNavStepThree , OnClickItemNavStepThree onClickItemNavStepThree){
        this.context = context;
        this.listNavStepThree = listNavStepThree;
        this.onClickItemNavStepThree = onClickItemNavStepThree;
    }

    @NonNull
    @Override
    public ItemNavStepThree onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_nav_step_three , parent , false);
        ItemNavStepThree itemNavStepThree = new ItemNavStepThree(view);
        return itemNavStepThree;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemNavStepThree holder, int position) {
        ModelResultCategoryInfo itemNavStepThree = listNavStepThree.get(position);
        int brandId = itemNavStepThree.getCategoryId();
        //String brandTitleFa =itemNavStepThree.getCategoryTitleFa();
        //String brandTitleEn =itemNavStepThree.getCategoryTitleEn();

        String imgSrc = URL_SITE + "public/picture/navigation/"+brandId+"/nav.png";

        Picasso.with(context).load(imgSrc).into(holder.imgNavStepThree, new Callback() {
            @Override
            public void onSuccess() {

            }

            @Override
            public void onError() {
                holder.itemNavStepThree.setVisibility(View.GONE);
            }
        });

        holder.itemNavStepThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemNavStepThree.onClick(brandId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listNavStepThree.size();
    }


    public interface OnClickItemNavStepThree{
        void onClick(int categoryId);
    }

    public class ItemNavStepThree extends RecyclerView.ViewHolder{
        CardView itemNavStepThree;
        ImageView imgNavStepThree;
        public ItemNavStepThree(@NonNull View itemView) {
            super(itemView);
            itemNavStepThree = (CardView) itemView.findViewById(R.id.cardView_recyclerViewNavStepThree_itemNavStepThree);
            imgNavStepThree = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewNavStepThree_imgNavStepThree);
        }
    }
}
