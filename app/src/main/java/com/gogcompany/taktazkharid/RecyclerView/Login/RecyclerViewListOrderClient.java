package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionProduct;
import com.gogcompany.taktazkharid.models.Login.ModelResultSearchListOrderClient;

import org.w3c.dom.Text;

import java.util.List;

public class RecyclerViewListOrderClient extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultSearchListOrderClient> listOrders;
    OnClickItemOrder onClickItemOrder;
    public RecyclerViewListOrderClient(Context context , List<ModelResultSearchListOrderClient> listOrders , OnClickItemOrder onClickItemOrder){
        this.context = context;
        this.listOrders = listOrders;
        this.onClickItemOrder = onClickItemOrder;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_order_client , parent ,false);
            return new ItemOrder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemOrder) {
            prepareHolderItemOrder((ItemOrder) holder, position);
        }
    }

    private void prepareHolderItemOrder(ItemOrder holder, int position) {
        ModelResultSearchListOrderClient itemOrder = listOrders.get(position);
        String orderResNum = itemOrder.getOrderResNum();
        String orderStateTitle = itemOrder.getOrderStateTitle();
        String orderTime = itemOrder.getOrderTime();
        String orderTotalPrice = itemOrder.getOrderTotalPrice();

        holder.valueStateBasket.setText(orderStateTitle);
        holder.valueResBasket.setText(orderResNum);
        holder.valueDateBasket.setText(orderTime);
        holder.valuePriceBasket.setText(orderTotalPrice + context.getString(R.string.recyclerViewListOrderClient_textView_passValuePriceBasket));

        holder.itemOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemOrder.onClickOrder(orderResNum);
            }
        });
    }


    @Override
    public int getItemCount() {
        if (listOrders == null){
            return 0;
        }
        else {
            return listOrders.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listOrders.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }



    public interface OnClickItemOrder{
        void onClickOrder(String resOrder);
    }





    public class ItemOrder extends RecyclerView.ViewHolder{
        CardView itemOrder;
        TextView valueStateBasket , valueResBasket , valueDateBasket , valuePriceBasket;
        public ItemOrder(@NonNull View itemView) {
            super(itemView);
            itemOrder = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListOrderClient_itemOrder);
            valueStateBasket = (TextView) itemView.findViewById(R.id.textView_recyclerViewListOrderClient_valueStateBasket);
            valueResBasket = (TextView) itemView.findViewById(R.id.textView_recyclerViewListOrderClient_valueResBasket);
            valueDateBasket = (TextView) itemView.findViewById(R.id.textView_recyclerViewListOrderClient_valueDateBasket);
            valuePriceBasket = (TextView) itemView.findViewById(R.id.textView_recyclerViewListOrderClient_valuePriceBasket);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }
}
