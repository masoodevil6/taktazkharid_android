package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelCommentProperty;

import java.util.List;

public class RecyclerViewListCommentProperty extends RecyclerView.Adapter<RecyclerViewListCommentProperty.ItemProperty> {

    Context context;
    List<ModelCommentProperty> listProperties;
    public RecyclerViewListCommentProperty(Context context , List<ModelCommentProperty> listProperties){
        this.context = context;
        this.listProperties = listProperties;
    }

    @NonNull
    @Override
    public ItemProperty onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_comment_property , parent , false);
        ItemProperty itemProperty = new ItemProperty(view);
        return itemProperty;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull ItemProperty holder, int position) {

        ModelCommentProperty itemProperty = listProperties.get(position);
        boolean isPostiveProperty = itemProperty.isPostiveProperty();
        String titleProperty = itemProperty.getTitleProperty();

        if (isPostiveProperty){
            int postiveColor = context.getColor(R.color.green_400);
            holder.iconProperty.setBackgroundColor(postiveColor);
        }
        else {
            int negativeColor = context.getColor(R.color.red_400);
            holder.iconProperty.setBackgroundColor(negativeColor);
        }

        holder.titleProperty.setText(titleProperty);
    }

    @Override
    public int getItemCount() {
        return listProperties.size();
    }

    public class ItemProperty extends RecyclerView.ViewHolder{

        View iconProperty;
        TextView titleProperty;

        public ItemProperty(@NonNull View itemView) {
            super(itemView);
            iconProperty = (View) itemView.findViewById(R.id.imageView_recyclerViewListPropertiesComment_iconProperty);
            titleProperty = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPropertiesComment_titleProperty);
        }
    }
}
