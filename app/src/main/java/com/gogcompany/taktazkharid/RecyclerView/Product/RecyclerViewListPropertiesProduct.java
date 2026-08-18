package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultPropertyInfoProduct;

import java.util.List;

public class RecyclerViewListPropertiesProduct extends RecyclerView.Adapter<RecyclerViewListPropertiesProduct.ItemProperty> {

    Context context;
    List<ModelResultPropertyInfoProduct> properties;
    public RecyclerViewListPropertiesProduct(Context context , List<ModelResultPropertyInfoProduct> properties){
        this.context = context;
        this.properties = properties;
    }

    @NonNull
    @Override
    public ItemProperty onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_properties_product , parent , false);
        ItemProperty itemProperty = new ItemProperty(view);
        return itemProperty;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProperty holder, int position) {
        ModelResultPropertyInfoProduct item = properties.get(position);
        holder.itemProperty.setText(item.getPropertyTitle());
    }

    @Override
    public int getItemCount() {
        return properties.size();
    }

    public class ItemProperty extends RecyclerView.ViewHolder{
        TextView itemProperty;
        public ItemProperty(@NonNull View itemView) {
            super(itemView);
            itemProperty = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPropertiesProduct_itemProperty);
        }
    }
}
