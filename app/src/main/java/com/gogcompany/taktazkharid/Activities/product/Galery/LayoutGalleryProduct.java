package com.gogcompany.taktazkharid.Activities.product.Galery;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.github.chrisbanes.photoview.PhotoView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListItemsGalleryProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultMainGaleryInfoProduct;
import com.gogcompany.taktazkharid.publicCode.PublicCode;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class LayoutGalleryProduct {


    CardView tabMainGallery , tabCommentGallery;
    TextView txtMainGallery , txtCommentGallery;
    RelativeLayout layoutMainGallery , layoutCommentGallery;
    RecyclerView listMainGallery, listCommentGallery;
    PhotoView imgShowMainGallery , imgShowCommentGallery;
    VideoView videoMainGallery , videoCommentGallery;
    RelativeLayout layoutVideoMainGallery , layoutVideoCommentGallery;
    ProgressBar progressVideoMainGallery , progressVideoCommentGallery;


    Context context;
    View layoutGallery;
    List<ModelResultMainGaleryInfoProduct> mainGallery;
    List<ModelResultMainGaleryInfoProduct> commentGallery;
    int position;
    public LayoutGalleryProduct( View layoutGallery , Context context , List<ModelResultMainGaleryInfoProduct> mainGallery , List<ModelResultMainGaleryInfoProduct> commentGallery){
        this.layoutGallery = layoutGallery;
        this.context = context;
        this.mainGallery = mainGallery;
        this.commentGallery = commentGallery;

        castViews();

        actionPage();
    }


    private void castViews() {
        tabMainGallery = (CardView) layoutGallery.findViewById(R.id.cardView_fragmentDialogGallery_tabMainGallery);
        tabCommentGallery = (CardView) layoutGallery.findViewById(R.id.cardView_fragmentDialogGallery_tabCommentGallery);
        txtMainGallery = (TextView) layoutGallery.findViewById(R.id.textView_fragmentDialogGallery_txtMainGallery);
        txtCommentGallery = (TextView) layoutGallery.findViewById(R.id.textView_fragmentDialogGallery_txtCommentGallery);

        layoutMainGallery = (RelativeLayout) layoutGallery.findViewById(R.id.relativeLayout_fragmentDialogGallery_layoutMainGallery);
        layoutCommentGallery = (RelativeLayout) layoutGallery.findViewById(R.id.relativeLayout_fragmentDialogGallery_layoutCommentGallery);

        listMainGallery = (RecyclerView) layoutGallery.findViewById(R.id.recyclerView_fragmentDialogGallery_listMainGallery);
        imgShowMainGallery = (PhotoView) layoutGallery.findViewById(R.id.photoView_fragmentDialogGallery_imgShowMainGallery);

        listCommentGallery = (RecyclerView) layoutGallery.findViewById(R.id.recyclerView_fragmentDialogGallery_listCommentGallery);
        imgShowCommentGallery = (PhotoView) layoutGallery.findViewById(R.id.photoView_fragmentDialogGallery_imgCommentMainGallery);

        layoutVideoMainGallery = (RelativeLayout) layoutGallery.findViewById(R.id.relativeLayout_fragmentDialogGallery_layoutVideoMainGallery);
        progressVideoMainGallery = (ProgressBar) layoutGallery.findViewById(R.id.progressBar_fragmentDialogGallery_progressVideoMainGallery);
        videoMainGallery = (VideoView) layoutGallery.findViewById(R.id.videoView_fragmentDialogGallery_videoMainGallery);


        layoutVideoCommentGallery = (RelativeLayout) layoutGallery.findViewById(R.id.relativeLayout_fragmentDialogGallery_layoutVideoCommentGallery);
        progressVideoCommentGallery = (ProgressBar) layoutGallery.findViewById(R.id.progressBar_fragmentDialogGallery_progressVideoCommentGallery);
        videoCommentGallery = (VideoView) layoutGallery.findViewById(R.id.videoView_fragmentDialogGallery_videoCommentGallery);
    }

    private void actionPage() {

        tabMainGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTabGallery(0);
            }
        });
        tabCommentGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTabGallery(1);
            }
        });

    }


    public void readyGalleryProduct(int position){
        this.position = position;
        showTabGallery(0);
        readyListMainPicGallery();
        readyListCommentPicGallery();
    }

    public void hideGalleryProduct(){
        videoMainGallery.stopPlayback();
        videoCommentGallery.stopPlayback();
    }


    private void showTabGallery(int numTab){
        int colorBlue =context.getResources().getColor(R.color.lightBlue_500);
        int colorWhite  =context.getResources().getColor(R.color.white);
        int colorGray =context.getResources().getColor(R.color.grey_600);

        if (numTab == 0){
            tabMainGallery.setBackgroundColor(colorBlue);
            txtMainGallery.setTextColor(colorWhite);

            tabCommentGallery.setBackgroundColor(colorWhite);
            txtCommentGallery.setTextColor(colorGray);

            layoutMainGallery.setVisibility(View.VISIBLE);
            layoutCommentGallery.setVisibility(View.GONE);
        }
        else if (numTab == 1){
            tabMainGallery.setBackgroundColor(colorWhite);
            txtMainGallery.setTextColor(colorGray);

            tabCommentGallery.setBackgroundColor(colorBlue);
            txtCommentGallery.setTextColor(colorWhite);

            layoutMainGallery.setVisibility(View.GONE);
            layoutCommentGallery.setVisibility(View.VISIBLE);
        }
    }


    private void readyListMainPicGallery() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.HORIZONTAL , false);
        listMainGallery.setLayoutManager(linearLayoutManager);

        RecyclerViewListItemsGalleryProduct adapterMainGallery =
                new RecyclerViewListItemsGalleryProduct(position , context,listMainGallery, mainGallery, new RecyclerViewListItemsGalleryProduct.OnClickItemGalleyProduct() {
                    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
                    @Override
                    public void onClickItem(int numItem) {
                        videoMainGallery.pause();
                        videoCommentGallery.pause();
                        showItemFromListMainPicGallery (numItem);
                    }
                });
        listMainGallery.setAdapter(adapterMainGallery);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void showItemFromListMainPicGallery(int position){
        ModelResultMainGaleryInfoProduct itemShow = mainGallery.get(position);
        String src = URL_SITE + itemShow.getSrcMainGalery();

        if (itemShow.getItemIsPic() == 1){
            imgShowMainGallery.setVisibility(View.VISIBLE);

            Picasso.with(context).load(src).into(imgShowMainGallery);

            layoutVideoMainGallery.setVisibility(View.GONE);

        }
        else {
            layoutVideoMainGallery.setVisibility(View.VISIBLE);
            progressVideoMainGallery.setVisibility(View.VISIBLE);
            videoMainGallery.setVideoPath(src);
            videoMainGallery.start();

            MediaController mediaController = new MediaController(context);
            videoMainGallery.setMediaController(mediaController);
            mediaController.setAnchorView(videoMainGallery);
            mediaController.setMediaPlayer(videoMainGallery);

            videoMainGallery.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    progressVideoMainGallery.setVisibility(View.GONE);
                }
            });

            imgShowMainGallery.setVisibility(View.GONE);
        }

    }






    private void readyListCommentPicGallery() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.HORIZONTAL , false);
        listCommentGallery.setLayoutManager(linearLayoutManager);


        RecyclerViewListItemsGalleryProduct adapterCommentGallery =
                new RecyclerViewListItemsGalleryProduct(0 , context, listCommentGallery, commentGallery, new RecyclerViewListItemsGalleryProduct.OnClickItemGalleyProduct() {
                    @Override
                    public void onClickItem(int numItem) {
                        videoMainGallery.pause();
                        videoCommentGallery.pause();
                        showItemFromListCommentPicGallery (numItem);
                    }
                });
        listCommentGallery.setAdapter(adapterCommentGallery);
    }

    private void showItemFromListCommentPicGallery(int position){

        ModelResultMainGaleryInfoProduct itemShow = commentGallery.get(position);
        String src = URL_SITE + itemShow.getSrcMainGalery();

        if (itemShow.getItemIsPic() == 1){
            imgShowCommentGallery.setVisibility(View.VISIBLE);

            Picasso.with(context).load(src).into(imgShowCommentGallery);

            layoutVideoCommentGallery . setVisibility(View.GONE);
        }
        else {
            layoutVideoCommentGallery.setVisibility(View.VISIBLE);
            progressVideoCommentGallery.setVisibility(View.VISIBLE);
            videoCommentGallery.setVideoPath(src);
            videoCommentGallery.start();

            MediaController mediaController = new MediaController(context);
            videoCommentGallery.setMediaController(mediaController);
            mediaController.setAnchorView(videoCommentGallery);
            mediaController.setMediaPlayer(videoCommentGallery);

            videoCommentGallery.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    progressVideoCommentGallery.setVisibility(View.GONE);
                }
            });

            imgShowCommentGallery.setVisibility(View.GONE);
        }
    }




}
