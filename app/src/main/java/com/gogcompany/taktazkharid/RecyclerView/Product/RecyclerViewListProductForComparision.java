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
import com.gogcompany.taktazkharid.models.Product.ModelListProductComparisonSelected;
import com.gogcompany.taktazkharid.models.Product.ModelResultPriceInfoProduct;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListProductForComparision extends RecyclerView.Adapter<RecyclerViewListProductForComparision.ItemProductComparision> {

    Context context;
    List<ModelListProductComparisonSelected> listProductComparision;
    OnClickProductComparision onClickProductComparision;
    public RecyclerViewListProductForComparision(
            Context context ,
            List<ModelListProductComparisonSelected> listProductComparision ,
            OnClickProductComparision onClickProductComparision){
        this.context = context;
        this.listProductComparision = listProductComparision;
        this.onClickProductComparision = onClickProductComparision;
    }

    @NonNull
    @Override
    public ItemProductComparision onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_prodcut_for_comparision , parent , false);
        ItemProductComparision itemProductComparision = new ItemProductComparision(view);
        return itemProductComparision;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductComparision holder, int position) {
        ModelListProductComparisonSelected itemProduct = listProductComparision.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitleFa = itemProduct.getProductNameFa();
        ModelResultPriceInfoProduct infoPrice = itemProduct.getInfoPrice();
        String productRealPrice = infoPrice.getStringRealPrice();
        String productTotalPrice = infoPrice.getStringTotalPrice() + " تومان";
        int offPrice = infoPrice.getNumOffPrice();

        String productImg = URL_SITE + "public/picture/products/"+productNum+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(holder.imgProduct);
        holder.titleProduct.setText(productTitleFa);
        holder.totalPriceProduct.setText(productTotalPrice);
        holder.realPriceProduct.setText(productRealPrice);
        if (offPrice == 0){
            holder.layoutRealPriceProduct.setVisibility(View.GONE);
        }

        holder.itemProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickProductComparision.onClickProduct(productNum);
            }
        });

    }

    @Override
    public int getItemCount() {
        return listProductComparision.size();
    }

    public interface OnClickProductComparision{
        void onClickProduct(String productNum);
    }

    public class ItemProductComparision extends RecyclerView.ViewHolder{
        CardView itemProduct;
        TextView titleProduct;
        ImageView imgProduct;
        TextView totalPriceProduct;
        FrameLayout layoutRealPriceProduct;
        TextView realPriceProduct;
        public ItemProductComparision(@NonNull View itemView) {
            super(itemView);
            itemProduct = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListProductForComparision_itemProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductForComparision_titleProduct);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListProductForComparision_imgProduct);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductForComparision_totalPriceProduct);
            layoutRealPriceProduct = (FrameLayout) itemView.findViewById(R.id.frameLayout_recyclerViewListProductForComparision_realPriceProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductForComparision_realPriceProduct);
        }
    }
}
