package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelListSliderProducts;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;

import java.util.List;

public class RecyclerViewListSliderProduct extends RecyclerView.Adapter<RecyclerViewListSliderProduct.ItemSlider> {

    List<ModelListSliderProducts> listParentSlider;
    Context context;
    OnClickProductInSlider onClickProductInSlider;
    public RecyclerViewListSliderProduct(Context context, List<ModelListSliderProducts> listParentSlider, OnClickProductInSlider onClickProductInSlider){
        this.context = context;
        this.listParentSlider = listParentSlider;
        this.onClickProductInSlider = onClickProductInSlider;
    }


    @NonNull
    @Override
    public ItemSlider onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_parent_list_product , parent , false);
        ItemSlider itemSlider = new ItemSlider(view);
        return itemSlider;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSlider holder, int position) {
        ModelListSliderProducts itemParentSlider = listParentSlider.get(position);
        //int sliderId = itemParentSlider.getSliderShowId();
        String sliderTitle = itemParentSlider.getSliderShowTitle();
        List<ModelResultProductSearch> listProducts = itemParentSlider.getProducts();
        holder.titleSilder.setText(sliderTitle);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.HORIZONTAL ,false);
        holder.listProducts.setLayoutManager(linearLayoutManager);
        RecyclerViewProductInSliderProduct recyclerViewProductInSliderProduct=
                new RecyclerViewProductInSliderProduct(context, listProducts, new RecyclerViewProductInSliderProduct.OnClickProductInSlider() {
                    @Override
                    public void onClickItem(String productNum) {
                        onClickProductInSlider.onClickItem(productNum);
                    }
                });
        holder.listProducts.setAdapter(recyclerViewProductInSliderProduct);
    }

    @Override
    public int getItemCount() {
        return listParentSlider.size();
    }

    public interface OnClickProductInSlider{
        void onClickItem(String productNum);
    }

    public class ItemSlider extends RecyclerView.ViewHolder{
        TextView titleSilder;
        RecyclerView listProducts;
        public ItemSlider(@NonNull View itemView) {
            super(itemView);
            titleSilder = (TextView) itemView.findViewById(R.id.textView_recyclerViewParentListProduct_titleSilder);
            listProducts = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewParentListProduct_listProducts);
        }
    }
}
