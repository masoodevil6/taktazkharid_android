package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultSlideLikerProduct;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListLikerProduct extends RecyclerView.Adapter<RecyclerViewListLikerProduct.ItemProductLiker> {

    Context context;
    List<ModelResultSlideLikerProduct> listProducts;
    OnClickProductLiker onClickProductLiker;
    public RecyclerViewListLikerProduct(Context context , List<ModelResultSlideLikerProduct> listProducts , OnClickProductLiker onClickProductLiker){
        this.context = context;
        this.listProducts = listProducts;
        this.onClickProductLiker = onClickProductLiker;
    }

    @NonNull
    @Override
    public ItemProductLiker onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_product_in_slider_product , parent , false);
        ItemProductLiker itemProductLiker = new ItemProductLiker(view);
        return itemProductLiker;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductLiker holder, int position) {

        ModelResultSlideLikerProduct itemProduct = listProducts.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitleFa = itemProduct.getProductNameFa();
        String productTitleEn = itemProduct.getProductNameEn();
        String productRealPrice = itemProduct.getInfoPrice().getStringRealPrice();
        String productTotalPrice = itemProduct.getInfoPrice().getStringTotalPrice() + " تومان";

        String productImg = URL_SITE + "public/picture/products/"+productNum+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(holder.imgProduct);

        holder.titleProductFa.setText(productTitleFa);
        holder.titleProductEn.setText(productTitleEn);
        holder.totalPriceProduct.setText(productTotalPrice);
        holder.realPriceProduct.setText(productRealPrice);
        holder.itemProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickProductLiker.onclickItem(productNum);
            }
        });

    }


    @Override
    public int getItemCount() {
        return listProducts.size();
    }

    public interface OnClickProductLiker{
        void onclickItem(String productNum);
    }

    public class ItemProductLiker extends RecyclerView.ViewHolder{
        CardView itemProduct;
        ImageView imgProduct;
        TextView titleProductFa , titleProductEn , totalPriceProduct , realPriceProduct;
        FrameLayout frameRealPriceProduct;
        public ItemProductLiker(@NonNull View itemView) {
            super(itemView);
            itemProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewProductInSliderProduct_itemProduct);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewProductInSliderProduct_imgProduct);
            titleProductFa = (TextView) itemView.findViewById(R.id.textView_recyclerViewProductInSliderProduct_titleProductFa);
            titleProductEn = (TextView) itemView.findViewById(R.id.textView_recyclerViewProductInSliderProduct_titleProductEn);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewResultSearchProduct_totalPriceProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewResultSearchProduct_realPriceProduct);
            frameRealPriceProduct = (FrameLayout) itemView.findViewById(R.id.frameLayout_recyclerViewResultSearchProduct_realPriceProduct);
        }
    }
}
