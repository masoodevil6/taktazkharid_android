package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelItemsGallery;
import com.gogcompany.taktazkharid.models.Product.ModelResultMainGaleryInfoProduct;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListItemsGalleryProduct extends RecyclerView.Adapter<RecyclerViewListItemsGalleryProduct.ItemGallery> {

    boolean firstSelected = false;
    List<ModelItemsGallery> itemsGallery;

    Context context;
    List<ModelResultMainGaleryInfoProduct> listGallery;
    OnClickItemGalleyProduct onClickItemGalleyProduct;
    int positionSelected;
    RecyclerView recyclerView;
    public RecyclerViewListItemsGalleryProduct(
            int position , Context context , RecyclerView recyclerView,
            List<ModelResultMainGaleryInfoProduct> listGallery , OnClickItemGalleyProduct onClickItemGalleyProduct){
        this.positionSelected = position;
        this.context = context;
        this.recyclerView = recyclerView;
        this.listGallery = listGallery;
        this.onClickItemGalleyProduct = onClickItemGalleyProduct;
        itemsGallery = new ArrayList<>();
    }


    @NonNull
    @Override
    public ItemGallery onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.recycler_view_list_items_gallery_product, parent,false);
        ItemGallery itemGallery = new ItemGallery(view);
        return itemGallery;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemGallery holder, int position) {
        addListItemGallery(holder , position);
        stateMarkItemGallery();

        ModelResultMainGaleryInfoProduct itemGallery = listGallery.get(position);

        if (itemGallery.getItemIsPic() == 1){
            holder.iconPlayGalery.setVisibility(View.GONE);
            String src = URL_SITE + itemGallery.getSrcMainGalery();
            Picasso.with(context).load(src).into(holder.itemImg);
        }
        else {
            holder.iconPlayGalery.setVisibility(View.VISIBLE);
            String src = URL_SITE + itemGallery.getSrcIconGalery();
            Picasso.with(context).load(src).into(holder.itemImg);
        }

        holder.item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                positionSelected = position;
                markClickItemGallery();
            }
        });

        if (!firstSelected){
            markClickItemGallery();
            firstSelected = true;
        }


    }


    private void addListItemGallery(ItemGallery holder, int position){
        Boolean exist = false;
        for (int i=0; i<itemsGallery.size() ; i++){
            if (position == itemsGallery.get(i).getPosition()){
                exist = true;
                break;
            }
        }
        if (!exist){
            ModelItemsGallery itemSelectionGallery = new ModelItemsGallery();
            itemSelectionGallery.setPosition(position);
            itemSelectionGallery.setSelectionImgView(holder.selectionImg);
            itemsGallery.add(itemSelectionGallery);
        }
    }

    private void stateMarkItemGallery(){

        int colorBlue =context.getResources().getColor(R.color.lightBlue_500);
        int colorWhite  =context.getResources().getColor(R.color.white);

        for (int i=0; i<itemsGallery.size() ; i++){
            if (positionSelected == itemsGallery.get(i).getPosition()){
                itemsGallery.get(i).getSelectionImgView().setBackgroundColor(colorBlue);
            }
            else {
                itemsGallery.get(i).getSelectionImgView().setBackgroundColor(colorWhite);
            }
        }
    }

    private void markClickItemGallery(){
        stateMarkItemGallery();
        onClickItemGalleyProduct.onClickItem(positionSelected);
        recyclerView.smoothScrollToPosition(positionSelected);
    }


    @Override
    public int getItemCount() {
        return listGallery.size();
    }

    public interface OnClickItemGalleyProduct{
        void onClickItem(int numItem);
    }





    public class ItemGallery extends RecyclerView.ViewHolder{
        CardView item;
        ImageView itemImg , iconPlayGalery;
        View selectionImg;
        public ItemGallery(@NonNull View itemView) {
            super(itemView);
            item = (CardView) itemView.findViewById(R.id.cardView_RecyclerViewListItemsGalleryProduct_item);
            itemImg = (ImageView) itemView.findViewById(R.id.imageView_RecyclerViewListItemsGalleryProduct_itemImg);
            iconPlayGalery = (ImageView) itemView.findViewById(R.id.imageView_RecyclerViewListItemsGalleryProduct_iconPlayGalery);
            selectionImg = (View) itemView.findViewById(R.id.view_RecyclerViewListItemsGalleryProduct_selectionImg);
        }
    }

}
