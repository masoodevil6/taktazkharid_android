package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultColorsSearchProduct;

import java.util.List;

public class RecyclerViewResultColorSearchProduct extends RecyclerView.Adapter<RecyclerViewResultColorSearchProduct.ItemColorFilter> {

    List<ModelResultColorsSearchProduct> listColors;
    Context context;
    OnClickItemColorFilter onClickItemColorFilter;
    public RecyclerViewResultColorSearchProduct(Context context , List<ModelResultColorsSearchProduct> listColors, OnClickItemColorFilter onClickItemColorFilter){
        this.context = context;
        this.listColors = listColors;
        this.onClickItemColorFilter = onClickItemColorFilter;
    }


    @NonNull
    @Override
    public ItemColorFilter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_color_filter , parent , false);
        ItemColorFilter itemColorFilter = new ItemColorFilter(view);
        return itemColorFilter;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemColorFilter holder, int position) {
        ModelResultColorsSearchProduct itemColor = listColors.get(position);
        int colorId = itemColor.getColorId();
        String colorTitle = itemColor.getColorTitleFa();
        String colorTitleEn = itemColor.getColorTitleEn();
        String colorHex = itemColor.getColorHex();
        int color = Color.parseColor(colorHex);


        holder.checkBoxColor.setText(colorTitle);
        holder.themeColor.setBackgroundColor(color);
        holder.itemColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!holder.checkBoxColor.isChecked()){
                    onClickItemColorFilter.addItemColor(colorId , colorTitle , colorHex , colorTitleEn);
                    holder.checkBoxColor.setChecked(true);
                }
                else {
                    onClickItemColorFilter.removeItemColor(colorId , colorTitle , colorHex , colorTitleEn);
                    holder.checkBoxColor.setChecked(false);
                }
            }
        });


        if (position == listColors.size()-1){
            holder.lineCheckBoxColor.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return listColors.size();
    }


    public interface OnClickItemColorFilter{
        void addItemColor(int colorId , String colorTitle , String colorHex , String value);
        void removeItemColor(int colorId , String colorTitle , String colorHex, String value);
    }

    public class ItemColorFilter extends RecyclerView.ViewHolder{
        RelativeLayout itemColor;
        CheckBox checkBoxColor;
        CardView themeColor;
        View lineCheckBoxColor;
        public ItemColorFilter(@NonNull View itemView) {
            super(itemView);
            itemColor = (RelativeLayout) itemView.findViewById(R.id.relativeLayout_recyclerViewListColorFilter_itemColor);
            checkBoxColor = (CheckBox) itemView.findViewById(R.id.checkBox_recyclerViewListColorFilter_checkBoxColor);
            themeColor = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListColorFilter_themeColor);
            lineCheckBoxColor = (View) itemView.findViewById(R.id.view_recyclerViewListColorFilter_lineCheckBoxColor);
        }
    }
}
