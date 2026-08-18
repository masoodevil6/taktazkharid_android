package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.PakageOrderClient.ModelResultBasketInPackageOrderClient;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListBasketInPackageOrder extends RecyclerView.Adapter<RecyclerViewListBasketInPackageOrder.ItemBasket> {


    Context context;
    List<ModelResultBasketInPackageOrderClient> basket;
    public RecyclerViewListBasketInPackageOrder(Context context , List<ModelResultBasketInPackageOrderClient> basket){
        this.context = context;
        this.basket = basket;
    }


    @NonNull
    @Override
    public ItemBasket onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_basket_in_package_order , parent , false);
        ItemBasket itemBasket = new ItemBasket(view);
        return itemBasket;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemBasket holder, int position) {
        ModelResultBasketInPackageOrderClient itemBasket = basket.get(position);
        String productNum = itemBasket.getProductNum();

        String productImg = URL_SITE + "public/picture/products/"+productNum+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(holder.imgProduct);

        holder.titleProduct.setText(itemBasket.getProductNameFa());
        holder.numBasketProduct.setText(itemBasket.getBasketNum() + context.getString(R.string.recyclerViewListBasketInPackageOrder_textView_passNumBasketProduct));

        holder.offPriceProduct.setText(itemBasket.getProductOffText());
        holder.realPriceProduct.setText(itemBasket.getProductPriceText());

        holder.offTotalPriceProduct.setText(itemBasket.getProductTotalOffText());
        holder.totalPriceProduct.setText(itemBasket.getProductTotalPriceText());
    }

    @Override
    public int getItemCount() {
        return basket.size();
    }

    class ItemBasket extends RecyclerView.ViewHolder{
        ImageView imgProduct;
        TextView titleProduct , numBasketProduct , realPriceProduct , offPriceProduct,totalPriceProduct , offTotalPriceProduct;
        public ItemBasket(@NonNull View itemView) {
            super(itemView);

            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListBasketInPackageOrder_imgProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_titleProduct);
            numBasketProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_numBasketProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_realPriceProduct);
            offPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_offPriceProduct);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_totalPriceProduct);
            offTotalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInPackageOrder_offTotalPriceProduct);
        }
    }
}
