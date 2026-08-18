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
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultInfoPriceInProductsInListFavoriteProduct;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultProductsInListFavoriteProduct;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListProductFavoritesProduct extends RecyclerView.Adapter<RecyclerViewListProductFavoritesProduct.ItemProductFavorites> {

    Context context;
    List<ModelResultProductsInListFavoriteProduct> listProducts;
    OnClickItemFavoritesProduct onClickItemFavoritesProduct;
    public RecyclerViewListProductFavoritesProduct(Context context ,
                                                   List<ModelResultProductsInListFavoriteProduct> listProducts ,
                                                   OnClickItemFavoritesProduct onClickItemFavoritesProduct){
        this.context = context;
        this.listProducts = listProducts;
        this.onClickItemFavoritesProduct = onClickItemFavoritesProduct;
    }

    @NonNull
    @Override
    public ItemProductFavorites onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_product_favorites_product , parent , false);
        ItemProductFavorites itemProductFavorites = new ItemProductFavorites(view);
        return itemProductFavorites;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductFavorites holder, int position) {
        ModelResultProductsInListFavoriteProduct itemProduct = listProducts.get(position);
        String productNum = itemProduct.getProductNum();
        String productNameFa = itemProduct.getProductNameFa();
        String productNameEn = itemProduct.getProductNameEn();
        ModelResultInfoPriceInProductsInListFavoriteProduct infoPrice = itemProduct.getInfoPrice();
        String realPrice = infoPrice.getRealPriceText();
        String totalPrice = infoPrice.getTotalPriceText();

        String srcImgProduct = URL_SITE + "public/picture/products/"+productNum+"/product-350.jpg";
        Picasso.with(context).load(srcImgProduct).into(holder.imgProduct);
        holder.titleProductFa.setText(productNameFa);
        holder.titleProductEn.setText(productNameEn);
        holder.offPriceProduct.setText(totalPrice);
        holder.realPriceProduct.setText(realPrice);

        holder.titleProductFa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemFavoritesProduct.onClickGoToProduct(productNum);
            }
        });
        holder.titleProductEn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemFavoritesProduct.onClickGoToProduct(productNum);
            }
        });
        holder.btnDeleteProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemFavoritesProduct.onClickDeleteProductFromListFavorites(productNum);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listProducts.size();
    }

    public interface OnClickItemFavoritesProduct{
        void onClickGoToProduct(String productNum);
        void onClickDeleteProductFromListFavorites(String productNum);
    }

    class ItemProductFavorites extends RecyclerView.ViewHolder{
        ImageView imgProduct , btnDeleteProduct;
        TextView titleProductFa , titleProductEn , offPriceProduct , realPriceProduct;
        public ItemProductFavorites(@NonNull View itemView) {
            super(itemView);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListProductFavoritesProduct_imgProduct);
            btnDeleteProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListProductFavoritesProduct_btnDeleteProduct);
            titleProductFa = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductFavoritesProduct_titleProductFa);
            titleProductEn = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductFavoritesProduct_titleProductEn);
            offPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductFavoritesProduct_offPriceProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductFavoritesProduct_realPriceProduct);
        }
    }
}
