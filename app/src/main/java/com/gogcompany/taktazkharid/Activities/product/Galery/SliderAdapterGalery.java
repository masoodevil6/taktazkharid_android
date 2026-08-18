package com.gogcompany.taktazkharid.Activities.product.Galery;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultMainGaleryInfoProduct;
import com.smarteist.autoimageslider.SliderViewAdapter;
import com.squareup.picasso.Picasso;

import java.util.Collections;
import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class SliderAdapterGalery extends SliderViewAdapter<SliderAdapterGalery.ItemGaleryHolder> {

    Context context;
    List<ModelResultMainGaleryInfoProduct> listItemGalery;
    OnClickItemGaleryProduct onClickItemGaleryProduct;
    public SliderAdapterGalery(Context context , List<ModelResultMainGaleryInfoProduct> listItemGalery , OnClickItemGaleryProduct onClickItemGaleryProduct){
        this.context = context;
        this.listItemGalery = listItemGalery;
        this.listItemGalery = listItemGalery;
        this.onClickItemGaleryProduct = onClickItemGaleryProduct;
    }

    public void renewItems(List<ModelResultMainGaleryInfoProduct> listItemGalery) {
        this.listItemGalery = listItemGalery;
        notifyDataSetChanged();
    }

    public void addItem(ModelResultMainGaleryInfoProduct sliderItem) {
        this.listItemGalery.add(sliderItem);
        notifyDataSetChanged();
    }

    public void deleteItem(int position) {
        this.listItemGalery.remove(position);
        notifyDataSetChanged();
    }


    @Override
    public ItemGaleryHolder onCreateViewHolder(ViewGroup parent) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_view_item_galery, parent , false);
        return new ItemGaleryHolder(inflate);
    }

    @Override
    public void onBindViewHolder(ItemGaleryHolder viewHolder, int position) {

        ModelResultMainGaleryInfoProduct itemGalery = listItemGalery.get(position);

        if (itemGalery.getItemIsPic() == 1){
            viewHolder.iconPlayGalery.setVisibility(View.GONE);
            String src = URL_SITE + itemGalery.getSrcMainGalery();
            Picasso.with(context).load(src).into(viewHolder.imgGalery);
        }
        else {
            viewHolder.iconPlayGalery.setVisibility(View.VISIBLE);
            String src = URL_SITE + itemGalery.getSrcIconGalery();
            Picasso.with(context).load(src).into(viewHolder.imgGalery);
        }

        viewHolder.itemImgGalery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemGaleryProduct.onClickItem(position);
            }
        });

    }

    @Override
    public int getCount() {
        return listItemGalery.size();
    }

    public interface OnClickItemGaleryProduct{
        void onClickItem(int position);
    }



    public class ItemGaleryHolder extends SliderViewAdapter.ViewHolder{
        ImageView imgGalery , iconPlayGalery;
        RelativeLayout itemImgGalery;

        public ItemGaleryHolder(View itemView) {
            super(itemView);
            imgGalery = (ImageView) itemView.findViewById(R.id.imageView_fragmentItemGalery_imgGalery);
            iconPlayGalery = (ImageView) itemView.findViewById(R.id.imageView_fragmentItemGalery_iconPlayGalery);
            itemImgGalery = (RelativeLayout) itemView.findViewById(R.id.frameLayout_fragmentItemGalery_itemImgGalery);

        }
    }

}
