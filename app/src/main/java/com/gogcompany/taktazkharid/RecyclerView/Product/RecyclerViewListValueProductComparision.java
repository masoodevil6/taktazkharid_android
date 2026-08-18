package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrValueProductComparision;

import java.util.List;

public class RecyclerViewListValueProductComparision extends RecyclerView.Adapter<RecyclerViewListValueProductComparision.ItemValueAttr> {

    Context context;
    List<ModelResultAttrValueProductComparision> listAttrValue;
    public RecyclerViewListValueProductComparision(Context context , List<ModelResultAttrValueProductComparision> listAttrValue){
        this.context = context;
        this.listAttrValue = listAttrValue;
    }

    @NonNull
    @Override
    public ItemValueAttr onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_value_product_comparision , parent , false);
        ItemValueAttr itemValueAttr = new ItemValueAttr(view);
        return itemValueAttr;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemValueAttr holder, int position) {
        ModelResultAttrValueProductComparision itemValueAttr = listAttrValue.get(position);
        String titleProduct = itemValueAttr.getProductTitleFa();
        String ValueAttr = itemValueAttr.getValues();
        holder.titleProductAttr.setText(titleProduct);
        holder.titleValueAttr.setText(ValueAttr);
    }

    @Override
    public int getItemCount() {
        return listAttrValue.size();
    }

    public class ItemValueAttr extends RecyclerView.ViewHolder{
        TextView titleProductAttr , titleValueAttr;
        public ItemValueAttr(@NonNull View itemView) {
            super(itemView);
            titleProductAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewListValueProductComparision_titleProductAttr);
            titleValueAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParentProductComparision_titleValueAttr);
        }
    }
}
