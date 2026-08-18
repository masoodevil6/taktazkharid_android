package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultListComments;

import java.util.List;

public class RecyclerViewListShowFirstComment extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_BTN = 1;

    Context context;
    List<ModelResultListComments> comments;
    OnClickItemComment onClickItemComment;
    public RecyclerViewListShowFirstComment(Context context , List<ModelResultListComments> comments , OnClickItemComment onClickItemComment){
        this.context = context;
        this.comments = comments;
        this.onClickItemComment = onClickItemComment;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_show_first_comment , parent ,false);
            return new ItemComment(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_btn_show_all_comment , parent ,false);
            return new ItemBtnShowComments(view);
        }


    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (holder instanceof ItemComment) {
            prepareHolderItemComment((ItemComment) holder, position);
        }
        else {
            prepareHolderBtnAllComment((ItemBtnShowComments) holder, position);
        }

    }


    private void prepareHolderItemComment(ItemComment holder, int position) {

        ModelResultListComments itemComment = comments.get(position);
        String commentTitle = itemComment.getCommentTitle();
        String commentText = itemComment.getCommentText();
        String commentOffer = itemComment.getCommentOfferTitle();
        int commentOfferColor = Color.parseColor(itemComment.getCommentOfferColor());
        String commentDate = itemComment.getCommentDateShamci();
        String commentUserName = itemComment.getCommentUserName();
        String commentUserFamily= itemComment.getCommentUserFamily();

        holder.titleComment.setText(commentTitle);
        holder.offerComment.setText(commentOffer);
        holder.offerComment.setTextColor(commentOfferColor);
        holder.textComment.setText(commentText);
        holder.dateComment.setText(commentDate);
        holder.userComment.setText(commentUserName + " " + commentUserFamily);

        holder.itemComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemComment.onClick();
            }
        });
    }

    private void prepareHolderBtnAllComment(ItemBtnShowComments holder, int position) {
        holder.itemAllComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemComment.onClick();
            }
        });
    }


    @Override
    public int getItemCount() {
        return comments.size()+1;
    }

    @Override
    public int getItemViewType(int position) {
        if (position < comments.size()){
            return VIEW_TYPE_ITEM;
        }
        else {
            return VIEW_TYPE_BTN;
        }
    }


    public interface OnClickItemComment{
        void onClick();
    }


    public class ItemComment extends RecyclerView.ViewHolder{
        CardView itemComment;
        TextView titleComment , offerComment , textComment , dateComment , userComment;
        public ItemComment(@NonNull View itemView) {
            super(itemView);
            itemComment = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListShowFirstComment_itemComment);
            titleComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListShowFirstComment_titleComment);
            offerComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListShowFirstComment_offerComment);
            textComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListShowFirstComment_textComment);
            dateComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListShowFirstComment_dateComment);
            userComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListShowFirstComment_userComment);
        }
    }

    public class ItemBtnShowComments extends RecyclerView.ViewHolder{
        CardView itemAllComment;
        public ItemBtnShowComments(@NonNull View itemView) {
            super(itemView);
            itemAllComment = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListShowFirstComment_itemAllComment);
        }
    }

}
