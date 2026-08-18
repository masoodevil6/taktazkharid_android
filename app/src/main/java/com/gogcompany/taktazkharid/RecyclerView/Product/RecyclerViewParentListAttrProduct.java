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
import com.gogcompany.taktazkharid.models.Product.ModelResultPropertyInfoProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrChildrenProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrParentProduct;

import java.util.List;

public class RecyclerViewParentListAttrProduct extends RecyclerView.Adapter<RecyclerViewParentListAttrProduct.ItemParentAttr> {

    Context context;
    List<ModelResultAttrParentProduct> listAttr;
    public RecyclerViewParentListAttrProduct (Context context , List<ModelResultAttrParentProduct> listAttr){
        this.context = context;
        this.listAttr = listAttr;
    }


    @NonNull
    @Override
    public ItemParentAttr onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_parent_list_attr_product , parent , false);
        ItemParentAttr itemParentAttr = new ItemParentAttr(view);
        return itemParentAttr;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParentAttr holder, int position) {
        ModelResultAttrParentProduct itemParent = listAttr.get(position);
        String titleParent = itemParent.getAttrParentTitle();
        List<ModelResultAttrChildrenProduct> attrChildren = itemParent.getAttrChildren();

        holder.titleParentAttr.setText(titleParent);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL, false);
        RecyclerViewChildrenListAttrProduct recyclerViewChildrenListAttrProduct = new RecyclerViewChildrenListAttrProduct(context , attrChildren);
        holder.listAttrProduct.setLayoutManager(linearLayoutManager);
        holder.listAttrProduct.setAdapter(recyclerViewChildrenListAttrProduct);

    }

    @Override
    public int getItemCount() {
        return listAttr.size();
    }

    public class ItemParentAttr extends RecyclerView.ViewHolder{
        TextView titleParentAttr;
        RecyclerView listAttrProduct;
        public ItemParentAttr(@NonNull View itemView) {
            super(itemView);
            titleParentAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewParentListAttrProduct_titleParentAttr);
            listAttrProduct = (RecyclerView) itemView.findViewById(R.id.recyclerView_dialogFragmentListAttrProduct_listAttrProduct);
        }
    }
}
