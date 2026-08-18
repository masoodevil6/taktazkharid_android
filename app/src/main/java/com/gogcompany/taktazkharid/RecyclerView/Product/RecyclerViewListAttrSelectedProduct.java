package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultParentAttrInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultValueAttrInfoProduct;

import java.util.List;

public class RecyclerViewListAttrSelectedProduct extends RecyclerView.Adapter<RecyclerViewListAttrSelectedProduct.ItemAttrSelected> {

    Context context;
    List<ModelResultParentAttrInfoProduct> listAttr;
    public RecyclerViewListAttrSelectedProduct(Context context , List<ModelResultParentAttrInfoProduct> listAttr){
        this.context = context;
        this.listAttr = listAttr;
    }

    @NonNull
    @Override
    public ItemAttrSelected onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_attr_selected_product , parent , false);
        ItemAttrSelected itemAttrSelected = new  ItemAttrSelected(view);
        return itemAttrSelected;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAttrSelected holder, int position) {
        ModelResultParentAttrInfoProduct itemAttr = listAttr.get(position);
        String titleAttr = itemAttr.getAttrParentTitle();
        List<ModelResultValueAttrInfoProduct> listValAttr = itemAttr.getValues();
        String valueAttr = "";
        for (int i=0 ; i < listValAttr.size(); i++){
            valueAttr += listValAttr.get(i).getAttrValueTitle();
            if (i < listValAttr.size() - 1){
                valueAttr += " , ";
            }
        }

        holder.titleAttrSelected.setText(titleAttr);
        holder.valueAttrSelected.setText(valueAttr);

        if (position ==  listAttr.size() - 1){
            holder.line.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return listAttr.size();
    }

    public class ItemAttrSelected extends RecyclerView.ViewHolder{
        TextView titleAttrSelected , valueAttrSelected;
        View line;
        public ItemAttrSelected(@NonNull View itemView) {
            super(itemView);
            titleAttrSelected = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAttrSelectedProduct_titleAttrSelected);
            valueAttrSelected = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAttrSelectedProduct_valueAttrSelected);
            line = (View) itemView.findViewById(R.id.view_recyclerViewListAttrSelectedProduct_line);
        }
    }
}
