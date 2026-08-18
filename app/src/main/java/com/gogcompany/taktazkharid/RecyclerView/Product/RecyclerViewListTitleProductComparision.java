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
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrTitleProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultAttrValueProductComparision;

import java.util.List;

public class RecyclerViewListTitleProductComparision extends RecyclerView.Adapter<RecyclerViewListTitleProductComparision.ItemTitleAttr> {

    Context context;
    List<ModelResultAttrTitleProductComparision> listTitleAttr;
    public RecyclerViewListTitleProductComparision(Context context , List<ModelResultAttrTitleProductComparision> listTitleAttr){
        this.context = context;
        this.listTitleAttr = listTitleAttr;
    }

    @NonNull
    @Override
    public ItemTitleAttr onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_title_product_comparision , parent , false);
        ItemTitleAttr itemTitleAttr = new ItemTitleAttr(view);
        return itemTitleAttr;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemTitleAttr holder, int position) {
        ModelResultAttrTitleProductComparision itemTitleAttr = listTitleAttr.get(position);
        String attrTitle = itemTitleAttr.getAttrTitle();
        //String attrNotice = itemTitleAttr.getAttrTitleNotice();
        List<ModelResultAttrValueProductComparision> listAttrValue = itemTitleAttr.getListValueAttr();

        holder.titleAttr.setText(attrTitle);
        RecyclerViewListValueProductComparision recyclerViewListValueProductComparision =
                new RecyclerViewListValueProductComparision(context ,listAttrValue );
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        holder.listValueAttr.setLayoutManager(linearLayoutManager);
        holder.listValueAttr.setAdapter(recyclerViewListValueProductComparision);
    }

    @Override
    public int getItemCount() {
        return listTitleAttr.size();
    }

    public class ItemTitleAttr extends RecyclerView.ViewHolder{
        TextView titleAttr;
        RecyclerView listValueAttr;
        public ItemTitleAttr(@NonNull View itemView) {
            super(itemView);
            titleAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParentProductComparision_titleAttr);
            listValueAttr = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewListParentProductComparision_listValueAttr);
        }
    }
}
