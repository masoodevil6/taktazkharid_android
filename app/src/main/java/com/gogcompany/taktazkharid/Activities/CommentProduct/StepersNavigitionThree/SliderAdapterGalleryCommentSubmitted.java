package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.gogcompany.taktazkharid.Activities.product.Galery.SliderAdapterGalery;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultGalleryCommentSubmittedForProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultMainGaleryInfoProduct;
import com.smarteist.autoimageslider.SliderViewAdapter;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class SliderAdapterGalleryCommentSubmitted extends SliderViewAdapter<SliderAdapterGalleryCommentSubmitted.ItemGalleryComment> {

    Context context;
    List<ModelResultGalleryCommentSubmittedForProduct> listGalleryComment;
    public SliderAdapterGalleryCommentSubmitted(Context context , List<ModelResultGalleryCommentSubmittedForProduct> listGalleryComment){
        this.context = context;
        this.listGalleryComment = listGalleryComment;
    }

    @Override
    public ItemGalleryComment onCreateViewHolder(ViewGroup parent) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_view_item_galery, parent , false);
        return new ItemGalleryComment(inflate);
    }

    @Override
    public void onBindViewHolder(ItemGalleryComment viewHolder, int position) {

        ModelResultGalleryCommentSubmittedForProduct itemGalleryComment = listGalleryComment.get(position);
        String src = URL_SITE + itemGalleryComment.getGalleryCommentImg();
        Picasso.with(context).load(src).into(viewHolder.imgGalery);
    }

    @Override
    public int getCount() {
        return listGalleryComment.size();
    }

    public class ItemGalleryComment extends SliderViewAdapter.ViewHolder{
        ImageView imgGalery , iconPlayGalery;
        RelativeLayout itemImgGalery;
        public ItemGalleryComment(View itemView) {
            super(itemView);
            imgGalery = (ImageView) itemView.findViewById(R.id.imageView_fragmentItemGalery_imgGalery);
            iconPlayGalery = (ImageView) itemView.findViewById(R.id.imageView_fragmentItemGalery_iconPlayGalery);
            itemImgGalery = (RelativeLayout) itemView.findViewById(R.id.frameLayout_fragmentItemGalery_itemImgGalery);

            iconPlayGalery.setVisibility(View.GONE);
        }
    }
}
