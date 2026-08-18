package com.gogcompany.taktazkharid.RecyclerView.Product;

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
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListProductSearchProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultListProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListSelectProductComparision extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultProductSearch> listProducts;
    OnClickItemProductComparision onClickItemProductComparision;

    public RecyclerViewListSelectProductComparision(Context context , List<ModelResultProductSearch> listProducts , OnClickItemProductComparision onClickItemProductComparision){
        this.context = context;
        this.listProducts = listProducts;
        this.onClickItemProductComparision = onClickItemProductComparision;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_select_product_comparision , parent ,false);
            return new ItemProductComparision(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgressHolder(view);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (holder instanceof ItemProductComparision) {
            prepareHolderItemProduct((ItemProductComparision) holder, position);
        }

    }


    private void prepareHolderItemProduct(ItemProductComparision holder, int position) {
        ModelResultProductSearch itemProduct = listProducts.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitle = itemProduct.getProductNameFa();
        String productTitleEn = itemProduct.getProductNameEn();
        //String productOffPrice = itemProduct.getOffPrice();
        String productRealPrice = itemProduct.getRealPrice();
        String productTotalPrice = itemProduct.getTotalPrice();

        holder.titleProduct.setText(productTitle);
        holder.titleProductEn.setText(productTitleEn);
        holder.totalPriceProduct.setText(productTotalPrice);
        holder.realPriceProduct.setText(productRealPrice);
        String srcImgProduct = URL_SITE + "public/picture/products/"+productNum+"/product-350.jpg";
        Picasso.with(context).load(srcImgProduct).into(holder.imgProduct);

        holder.parentProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemProductComparision.onClickItem(productNum , productTitle);
            }
        });
    }


    @Override
    public int getItemCount() {
        if (listProducts == null){
            return 0;
        }
        else {
            return listProducts.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listProducts.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }



    public interface OnClickItemProductComparision{
        void onClickItem(String productNum , String productTitle);
    }


    public class ItemProductComparision extends RecyclerView.ViewHolder{

        CardView parentProduct;
        ImageView imgProduct;
        TextView titleProduct , titleProductEn , totalPriceProduct , realPriceProduct;

        public ItemProductComparision(@NonNull View itemView) {
            super(itemView);
            parentProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListSelectProductComparision_parentProduct);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListSelectProductComparision_imgProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListSelectProductComparision_titleProduct);
            titleProductEn = (TextView) itemView.findViewById(R.id.textView_recyclerViewListSelectProductComparision_titleProductEn);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListSelectProductComparision_totalPriceProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListSelectProductComparision_realPriceProduct);
        }
    }

    public class ItemProgressHolder extends RecyclerView.ViewHolder{
        public ItemProgressHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
