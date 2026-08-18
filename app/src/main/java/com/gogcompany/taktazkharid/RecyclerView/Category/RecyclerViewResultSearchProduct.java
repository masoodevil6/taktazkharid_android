package com.gogcompany.taktazkharid.RecyclerView.Category;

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
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewResultSearchProduct extends RecyclerView.Adapter<RecyclerViewResultSearchProduct.ItemProductSearch> {

    Context context;
    List<ModelResultProductSearch> listProducts;
    OnClickItemProductSearch onClickItemProductSearch;
    public RecyclerViewResultSearchProduct(Context context , List<ModelResultProductSearch> listProducts , OnClickItemProductSearch onClickItemProductSearch){
        this.context = context;
        this.listProducts = listProducts;
        this.onClickItemProductSearch = onClickItemProductSearch;
    }



    @NonNull
    @Override
    public ItemProductSearch onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_result_search_product , parent ,false);
        ItemProductSearch itemProductSearch =new ItemProductSearch(view);
        return itemProductSearch;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductSearch holder, int position) {
        ModelResultProductSearch itemProduct = listProducts.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitle = itemProduct.getProductNameFa();
        //String productRealPrice = itemProduct.getRealPrice();
        String productTotalPrice = itemProduct.getTotalPrice() + " تومان";

        String productImg = URL_SITE + "public/picture/products/"+productNum+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(holder.imgProduct);
        holder.titleProduct.setText(productTitle);
        holder.totalPriceProduct.setText(productTotalPrice);

        holder.itemProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemProductSearch.onClickItem(productNum);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listProducts.size();
    }

    public interface OnClickItemProductSearch{
        void onClickItem(String productNum);
    }

    public class ItemProductSearch extends RecyclerView.ViewHolder{
        CardView itemProduct;
        TextView titleProduct , totalPriceProduct ;
        ImageView imgProduct;
        public ItemProductSearch(@NonNull View itemView) {
            super(itemView);
            itemProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewResultSearchProduct_itemProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewResultSearchProduct_titleProduct);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewResultSearchProduct_totalPriceProduct);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewResultSearchProduct_imgProduct);
        }
    }
}
