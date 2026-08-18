package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.PakageOrderClient.ModelResultPackageInDataOrderClient;

import java.util.List;

public class RecyclerViewListPackageBasket extends RecyclerView.Adapter<RecyclerViewListPackageBasket.ItemPackage> {


    Context context;
    List<ModelResultPackageInDataOrderClient> packageOrder;
    public RecyclerViewListPackageBasket(Context context , List<ModelResultPackageInDataOrderClient> packageOrder){
        this.context = context;
        this.packageOrder = packageOrder;
    }


    @NonNull
    @Override
    public ItemPackage onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_package_basket , parent , false);
        ItemPackage  itemPackage = new ItemPackage(view);
        return itemPackage;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemPackage holder, int position) {
        ModelResultPackageInDataOrderClient itemPackage = packageOrder.get(position);

        String titlePackage = context.getString(R.string.recyclerViewListPackageBasket_textView_titleNumPackageOrder) + " " + ((int) position + 1) + "[ " + itemPackage.getOrderPackageName() +" ]";
        holder.titleNumPackage.setText(titlePackage);
        holder.totalProductPackage.setText(itemPackage.getOrderPackageTotalProductOffText());
        holder.totalPostPackage.setText(itemPackage.getOrderPackageTotalPostText());
        holder.titleTotalPackage.setText(itemPackage.getOrderPackageTotalText());
        holder.titleDatePostPackage.setText(itemPackage.getOrderPackageDayPostText());
        holder.titleTimePostPackage.setText(itemPackage.getTimePost());

        RecyclerViewListBasketInPackageOrder recyclerViewListBasketInPackageOrder = new RecyclerViewListBasketInPackageOrder(context , itemPackage.getBasket());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        holder.listBasket.setLayoutManager(linearLayoutManager);
        holder.listBasket.setAdapter(recyclerViewListBasketInPackageOrder);

    }

    @Override
    public int getItemCount() {
        return packageOrder.size();
    }

    class ItemPackage extends RecyclerView.ViewHolder{
        RecyclerView listBasket;
        TextView titleNumPackage , totalProductPackage , totalPostPackage ,
                titleTotalPackage , titleDatePostPackage , titleTimePostPackage;
        public ItemPackage(@NonNull View itemView) {
            super(itemView);
            listBasket = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewListPackageBasket_listBasket);
            titleNumPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_titleNumPackage);
            totalProductPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_totalProductPackage);
            totalPostPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_totalPostPackage);
            titleTotalPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_titleTotalPackage);
            titleDatePostPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_titleDatePostPackage);
            titleTimePostPackage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListPackageBasket_titleTimePostPackage);
        }
    }
}
