package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelItemColor;
import com.gogcompany.taktazkharid.models.Product.ModelResultColorInfoProduct;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListColorProduct extends RecyclerView.Adapter<RecyclerViewListColorProduct.ItemColor> {

    List<ModelItemColor> listItemColors;
    PublicCode publicCode;
    int colorWhite, colorGray;
    Drawable drawableSelected;

    Context context;
    List<ModelResultColorInfoProduct> colors;
    OnClickColorProduct onClickColorProduct;
    @RequiresApi(api = Build.VERSION_CODES.M)
    public RecyclerViewListColorProduct(Context context , List<ModelResultColorInfoProduct> colors, OnClickColorProduct onClickColorProduct){
        this.context = context;
        this.colors = colors;
        this.onClickColorProduct = onClickColorProduct;
        listItemColors = new ArrayList<>();
        publicCode = PublicCode.getInstance();
        colorWhite = context.getColor(R.color.white);
        colorGray = context.getColor(R.color.grey_500);
        drawableSelected = context.getResources().getDrawable(R.drawable.drawable_border_item_color_selected);
    }

    @NonNull
    @Override
    public ItemColor onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_color_product , parent , false);
        ItemColor itemColor = new ItemColor(view);
        return itemColor;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemColor holder, int position) {
        ModelResultColorInfoProduct itemColor = colors.get(position);
        int colorId = itemColor.getColorId();
        String hexColor = itemColor.getColorHex();
        String titleColor = itemColor.getColorNameFa();

        addToListItemColors(holder.formColor , colorId, hexColor ,titleColor);

        int color = Color.parseColor(hexColor);
        if (publicCode.isDark(color)){
            holder.titleColor.setTextColor(colorWhite);
        }
        else {
            holder.titleColor.setTextColor(colorGray);
        }
        holder.titleColor.setText(titleColor);
        holder.cardViewColor.setCardBackgroundColor(color);

        holder.formColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickColorProduct.onClickColor(colorId);
                markItemColor(colorId);
            }
        });

        if (position == 0){
            markItemColor(colorId);
        }

    }

    @Override
    public int getItemCount() {
        return colors.size();
    }

    public interface OnClickColorProduct{
        void onClickColor(int colorId);
    }

    private void addToListItemColors(FrameLayout formColor ,int colorId ,  String hexColor , String titleColor){
        boolean existColor = false;
        for (int i=0 ; i< listItemColors.size(); i++){
            if (colorId == listItemColors.get(i).getColorId()){
                existColor = true;
                break;
            }
        }
        if (!existColor){
            ModelItemColor item = new ModelItemColor();
            item.setColorId(colorId);
            item.setHexColor(hexColor);
            item.setTitleColor(titleColor);
            item.setItemColor(formColor);
            listItemColors.add(item);
        }
    }

    private String markItemColor(int colorId){
        String colorSelected = "";
        for (int i=0 ; i< listItemColors.size(); i++){
            ModelItemColor item = listItemColors.get(i);
            if (colorId == item.getColorId()){
                colorSelected = item.getTitleColor();
                item.getItemColor().setBackground(drawableSelected);
            }
            else {
                item.getItemColor().setBackground(null);
            }
        }

        return colorSelected;
    }



    public class ItemColor extends RecyclerView.ViewHolder{
        CardView cardViewColor;
        FrameLayout formColor;
        TextView titleColor;
        public ItemColor(@NonNull View itemView) {
            super(itemView);
            cardViewColor = (CardView) itemView.findViewById(R.id.frameLayout_recyclerViewListColorProduct_parentColor);
            formColor = (FrameLayout) itemView.findViewById(R.id.frameLayout_recyclerViewListColorProduct_formColor);
            titleColor = (TextView) itemView.findViewById(R.id.frameLayout_recyclerViewListColorProduct_titleColor);

        }
    }
}
