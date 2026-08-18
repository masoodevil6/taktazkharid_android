package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class RecyclerViewListPicUploadComment extends RecyclerView.Adapter<RecyclerViewListPicUploadComment.ItemUpload> {

    Context context;
    List<Uri> listUriUpload;
    OnClickDeleteListUploadImageComment onClickDeleteListUploadImageComment;
    public RecyclerViewListPicUploadComment(
            Context context ,
            List<Uri> listUriUpload ,
            OnClickDeleteListUploadImageComment onClickDeleteListUploadImageComment){
        this.context = context;
        this.listUriUpload = listUriUpload;
        this.onClickDeleteListUploadImageComment = onClickDeleteListUploadImageComment;
    }

    @NonNull
    @Override
    public ItemUpload onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_pic_upload_comment , parent , false);
        ItemUpload itemUpload = new ItemUpload(view);
        return itemUpload;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemUpload holder, int position) {
        Uri itemUri = listUriUpload.get(position);

        Picasso.with(context).load(itemUri).into(holder.imgComment);
        holder.btnDeleteImgComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickDeleteListUploadImageComment.onclickDeleteItem(itemUri);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listUriUpload.size();
    }

    public interface OnClickDeleteListUploadImageComment{
        void onclickDeleteItem(Uri uri);
    }

    public class ItemUpload extends RecyclerView.ViewHolder{
        ImageView imgComment;
        CardView btnDeleteImgComment;
        public ItemUpload(@NonNull View itemView) {
            super(itemView);
            imgComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListPicUploadComment_imgComment);
            btnDeleteImgComment = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListPicUploadComment_btnDeleteImgComment);
        }
    }
}
