package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewGotoListComparisionProduct extends RecyclerView.Adapter<RecyclerViewGotoListComparisionProduct.ItemProductComparision> {


    Context context;
    List<ModelListProductComparision> listProductComparision;
    OnSetDeleteFromListComparision onSetDeleteFromListComparision;
    public RecyclerViewGotoListComparisionProduct(
            Context context ,
            List<ModelListProductComparision> listProductComparision,
            OnSetDeleteFromListComparision onSetDeleteFromListComparision){

        this.context = context;
        this.listProductComparision = listProductComparision;
        this.onSetDeleteFromListComparision = onSetDeleteFromListComparision;

    }

    @NonNull
    @Override
    public ItemProductComparision onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.recycler_view_goto_list_compraision_product , parent,false);
        ItemProductComparision itemProductComparision = new ItemProductComparision(view);
        return itemProductComparision;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemProductComparision holder, int position) {
        ModelListProductComparision itemProduct = listProductComparision.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitle = itemProduct.getProductTitle();

        String srcImgProduct = URL_SITE + "public/picture/products/"+productNum+"/product-350.jpg";
        Picasso.with(context).load(srcImgProduct).into(holder.imgProduct);

        holder.titleProduct.setText(productTitle);
        holder.deleteProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSetDeleteFromListComparision.onClickForDelete(itemProduct);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listProductComparision.size();
    }


    public interface OnSetDeleteFromListComparision{
        void onClickForDelete(ModelListProductComparision itemProduct);
    }

    public class ItemProductComparision extends RecyclerView.ViewHolder{

        ImageView imgProduct;
        TextView titleProduct;
        TextView deleteProduct;

        public ItemProductComparision(@NonNull View itemView) {
            super(itemView);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewGotoListComparisionProduct_imgProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewGotoListComparisionProduct_titleProduct);
            deleteProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewGotoListComparisionProduct_deleteProduct);
        }
    }
}
