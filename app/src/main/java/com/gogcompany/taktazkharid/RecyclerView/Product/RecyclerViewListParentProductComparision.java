package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrParentProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrTitleProductComparision;

import java.util.List;

public class RecyclerViewListParentProductComparision extends RecyclerView.Adapter<RecyclerViewListParentProductComparision.ItemParentAttr> {

    Context context;
    List<ModelResultAttrParentProductComparision> listParentAttr;
    public RecyclerViewListParentProductComparision(Context context , List<ModelResultAttrParentProductComparision> listParentAttr){
        this.context = context;
        this.listParentAttr = listParentAttr;
    }

    @NonNull
    @Override
    public ItemParentAttr onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_parent_product_comparision , parent , false);
        ItemParentAttr itemParentAttr = new ItemParentAttr(view);
        return itemParentAttr;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParentAttr holder, int position) {
        ModelResultAttrParentProductComparision itemParentAttr = listParentAttr.get(position);
        String titleParentAttr = itemParentAttr.getAttrParentTitle();
        List<ModelResultAttrTitleProductComparision> listTitleAttr = itemParentAttr.getListTitleAttr();

        holder.titleParentAttr.setText(titleParentAttr);

        RecyclerViewListTitleProductComparision recyclerViewListTitleProductComparision =
                new RecyclerViewListTitleProductComparision(context , listTitleAttr);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        holder.listTitleAttr.setLayoutManager(linearLayoutManager);
        holder.listTitleAttr.setAdapter(recyclerViewListTitleProductComparision);
    }

    @Override
    public int getItemCount() {
        return listParentAttr.size();
    }

    public class ItemParentAttr extends RecyclerView.ViewHolder{
        TextView titleParentAttr;
        RecyclerView listTitleAttr;
        public ItemParentAttr(@NonNull View itemView) {
            super(itemView);
            titleParentAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParentProductComparision_titleParentAttr);
            listTitleAttr = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewListParentProductComparision_listTitleAttr);
        }
    }
}
