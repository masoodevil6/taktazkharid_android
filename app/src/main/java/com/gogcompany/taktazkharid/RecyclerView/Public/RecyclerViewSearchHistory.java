package com.gogcompany.taktazkharid.RecyclerView.Public;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;

import java.util.List;

public class RecyclerViewSearchHistory extends RecyclerView.Adapter<RecyclerViewSearchHistory.ItemSearchHistory> {

    OnClickItemSearchHistory onClickItemSearchHistory;

    List<String> listSearchHistory;
    Context context;
    public RecyclerViewSearchHistory(Context context, List<String> listSearchHistory ,  OnClickItemSearchHistory onClickItemSearchHistory){
        this.listSearchHistory = listSearchHistory;
        this.context = context;
        this.onClickItemSearchHistory = onClickItemSearchHistory;
    }



    @NonNull
    @Override
    public ItemSearchHistory onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_search_history , parent , false);
        ItemSearchHistory itemSearchHistory =new ItemSearchHistory(view);
        return itemSearchHistory;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSearchHistory holder, int position) {
        String itemSearched = listSearchHistory.get(position);
        holder.itemText.setText(itemSearched);
        holder.item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemSearchHistory.onclickItem(itemSearched);
            }
        });
        holder.deleteItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemSearchHistory.onDeleteItem(itemSearched);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listSearchHistory.size();
    }

    public interface OnClickItemSearchHistory{
        void onclickItem(String string);
        void onDeleteItem(String string);
    }

    public class ItemSearchHistory extends RecyclerView.ViewHolder{
        CardView item;
        TextView itemText;
        ImageView deleteItem;
        public ItemSearchHistory(@NonNull View itemView) {
            super(itemView);
            item = (CardView) itemView.findViewById(R.id.cardView_recyclerViewSearchHistory_item);
            itemText = (TextView) itemView.findViewById(R.id.textView_recyclerViewSearchHistory_itemText);
            deleteItem = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewSearchHistory_deleteItem);
        }
    }

}
