package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrChildrenProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrValuesParent;

import java.util.List;

public class RecyclerViewChildrenListAttrProduct extends RecyclerView.Adapter<RecyclerViewChildrenListAttrProduct.ItemChildrenAttr> {

    Context context;
    List<ModelResultAttrChildrenProduct> attrChildren;
    public RecyclerViewChildrenListAttrProduct(Context context , List<ModelResultAttrChildrenProduct> attrChildren){
        this.context = context;
        this.attrChildren = attrChildren;
    }

    @NonNull
    @Override
    public ItemChildrenAttr onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_children_list_attr_product , parent , false);
        ItemChildrenAttr itemChildrenAttr = new ItemChildrenAttr(view);
        return itemChildrenAttr;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemChildrenAttr holder, int position) {
        ModelResultAttrChildrenProduct itemChildren = attrChildren.get(position);
        String titleChildAttr = itemChildren.getAttrChildTitle();
        //String noticeChildAttr = itemChildren.getAttrChildNotice();
        List<ModelResultAttrValuesParent> attrValues = itemChildren.getAttrValues();

        String values = "";
        for (int i=0 ; i<attrValues.size() ; i++){
            values += attrValues.get(i).getAttrValueTitle();

            if (i < attrValues.size() - 1){
                values += " , ";
            }
        }

        holder.titleChildrenAttr.setText(titleChildAttr);
        holder.valueChildrenAttr.setText(values);
    }

    @Override
    public int getItemCount() {
        return attrChildren.size();
    }

    public class ItemChildrenAttr extends RecyclerView.ViewHolder{
        TextView titleChildrenAttr , valueChildrenAttr;
        LinearLayout itemChildAttr;

        public ItemChildrenAttr(@NonNull View itemView) {
            super(itemView);
            titleChildrenAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewChildrenListAttrProduct_titleChildrenAttr);
            valueChildrenAttr = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAttrSelectedProduct_valueChildrenAttr);
            itemChildAttr = (LinearLayout) itemView.findViewById(R.id.linearLayout_recyclerViewChildrenListAttrProduct_itemChildAttr);
        }
    }
}
