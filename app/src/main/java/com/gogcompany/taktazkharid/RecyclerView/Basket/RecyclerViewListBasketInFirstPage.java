package com.gogcompany.taktazkharid.RecyclerView.Basket;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetFactorBasket;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListBasketInFirstPage extends RecyclerView.Adapter<RecyclerViewListBasketInFirstPage.ItemBasket> {



    Context context;
    List<ModelResultGetFactorBasket> listBasket;
    OnClickItemBasket onClickItemBasket;
    public RecyclerViewListBasketInFirstPage(Context context , List<ModelResultGetFactorBasket> listBasket, OnClickItemBasket onClickItemBasket){
        this.context = context;
        this.listBasket = listBasket;
        this.onClickItemBasket = onClickItemBasket;
    }

    @NonNull
    @Override
    public ItemBasket onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_basket_in_first_page , parent , false);
        ItemBasket itemBasket = new ItemBasket(view);
        return itemBasket;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onBindViewHolder(@NonNull ItemBasket holder, int position) {
        ModelResultGetFactorBasket itemBasket = listBasket.get(position);
        String productNum = itemBasket.getProductNum();
        String productTitleFa = itemBasket.getProductTitleFa();
        String totalOff = itemBasket.getTotalOffPriceProduct();
        int offPercent = itemBasket.getTotalPercentOffPriceProduct();
        String off = "";
        if (offPercent > 0){
            off = totalOff + " " +
                    context.getString(R.string.recyclerViewListBasketInFirstPage_textView_titlePassOffPriceProduct) +
                    " ( " +
                    offPercent + " " +
                    context.getString(R.string.recyclerViewListBasketInFirstPage_textView_titlePassOffProduct) +
                    " ) ";
        }

        int colorId = itemBasket.getColorId();
        String colorTitle = itemBasket.getColorTitle();
        String colorHex = itemBasket.getColorHex();
        int colorMaxSelect = itemBasket.getColorMaxSelect();
        String textRealPrice= itemBasket.getTextOffPrice() + " " + context.getString(R.string.recyclerViewListBasketInFirstPage_textView_titlePassTotalPriceProduct);
        int numSelected = itemBasket.getNumSelected();

        String productImg = URL_SITE + "public/picture/products/"+productNum+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(holder.imageProduct);

        holder.titleProduct.setText(productTitleFa);
        holder.valueColorSelected.setText(colorTitle);
        holder.offPriceProduct.setText(off);
        holder.priceProduct.setText(textRealPrice);

        List<String> listSpinner = new ArrayList<>();
        List<Integer> listNumSelected = new ArrayList<>();
        int firstSelect = 0;
        for (int i=1 ; i<=colorMaxSelect ; i++){
            listSpinner.add(i + " عـدد");
            listNumSelected.add(i);
            if (i == numSelected){
                firstSelect = i-1;
            }
        }



        holder.titleProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemBasket.onClickItemBasket(productNum);
            }
        });

        holder.btnDeleteFromBasket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemBasket.onClickDeleteFromBasket(productNum , colorId);
            }
        });

        final boolean[] afterFirstClick = {false};
        holder.btnNumProductInBasket.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (afterFirstClick[0]){
                    onClickItemBasket.onSelectNumProductInBasket(productNum , colorId , listNumSelected.get(position));
                }
                else {
                    afterFirstClick[0] = true;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ArrayAdapter arrayAdapter = new ArrayAdapter(context , android.R.layout.simple_spinner_item , listSpinner);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        holder.btnNumProductInBasket.setAdapter(arrayAdapter);
        holder.btnNumProductInBasket.setSelection(firstSelect);
    }

    @Override
    public int getItemCount() {
        return listBasket.size();
    }

    public interface OnClickItemBasket{
        void onClickItemBasket(String productNum);
        void onClickDeleteFromBasket(String productNum , int colorId);
        void onSelectNumProductInBasket(String productNum , int colorId ,int numBasket);
    }

    class ItemBasket extends RecyclerView.ViewHolder{
        CardView itemBasket;
        ImageView imageProduct , btnDeleteFromBasket;
        TextView titleProduct, valueColorSelected , offPriceProduct , priceProduct;
        Spinner btnNumProductInBasket;
        public ItemBasket(@NonNull View itemView) {
            super(itemView);
            itemBasket = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListBasketInFirstPage_itemBasket);
            imageProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListBasketInFirstPage_imageProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInFirstPage_titleProduct);
            valueColorSelected = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInFirstPage_valueColorSelected);
            offPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInFirstPage_offPriceProduct);
            priceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListBasketInFirstPage_priceProduct);
            btnDeleteFromBasket = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListBasketInFirstPage_btnDeleteFromBasket);
            btnNumProductInBasket = (Spinner) itemView.findViewById(R.id.spinner_recyclerViewListBasketInFirstPage_btnNumProductInBasket);
        }
    }
}
