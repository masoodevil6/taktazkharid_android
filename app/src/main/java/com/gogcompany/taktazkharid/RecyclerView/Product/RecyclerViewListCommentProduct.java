package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentNegative;
import com.gogcompany.taktazkharid.models.Product.ModelCommentProperty;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentPostive;
import com.gogcompany.taktazkharid.models.Product.ModelResultListComments;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListCommentProduct extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;
    List<ModelItemComment> listItemComments;

    Context context;
    List<ModelResultListComments> listComments;
    OnClickLickedOrDisLickComment onClickLickedOrDisLickComment;
    public RecyclerViewListCommentProduct(Context context , List<ModelResultListComments> listComments ,  OnClickLickedOrDisLickComment onClickLickedOrDisLickComment){
        this.context = context;
        this.listComments = listComments;
        this.onClickLickedOrDisLickComment = onClickLickedOrDisLickComment;
        listItemComments = new ArrayList<>();
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_comment_product , parent ,false);
            return  new ItemComment(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemComment) {
            prepareHolderItemComment((ItemComment) holder, position);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void prepareHolderItemComment(ItemComment holder, int position) {

        ModelResultListComments itemComment = listComments.get(position);
        int commentId = itemComment.getCommentId();
        String commentTitle = itemComment.getCommentTitle();
        String commentText = itemComment.getCommentText();
        String commentDate = itemComment.getCommentDateShamci();
        String commentOffer = itemComment.getCommentOfferTitle();
        String commentOfferColor = itemComment.getCommentOfferColor();
        String commentUserName = itemComment.getCommentUserName();
        String commentUserFamily = itemComment.getCommentUserFamily();
        int commentUserBuy = itemComment.getCommentUserBuy();
        int commentCountLiked = itemComment.getCommentCountLick();
        int commentCountDisLiked = itemComment.getCommentCountDisLick();

        int commentUserLiked= itemComment.getCommentUserLicked();
        String commentUserUserLikedDisLiked = itemComment.getCommentUserLikedDisLicked();

        List<ModelResultCommentPostive> listCommentPostive = itemComment.getCommentPostive();
        List<ModelResultCommentNegative> listCommentNegative = itemComment.getCommentNegative();
        String commentParamsScore = itemComment.getCommentParamsScore();


        holder.txtScore.setText(commentParamsScore);
        holder.titleComment.setText(commentTitle);
        holder.dateComment.setText(commentDate);
        holder.userComment.setText(commentUserName + " " + commentUserFamily);
        if (commentUserBuy == 0){
            holder.txtIsUserBuy.setVisibility(View.GONE);
        }
        int offerColor = Color.parseColor(commentOfferColor);
        holder.offerUserComment.setText(commentOffer);
        holder.offerUserComment.setTextColor(offerColor);
        holder.textComment.setText(commentText);


        List<ModelCommentProperty> listProperties = new ArrayList<>();
        for (int p=0 ; p< listCommentPostive.size(); p++){
            ModelCommentProperty itemProperty = new ModelCommentProperty();
            itemProperty.setPostiveProperty(true);
            itemProperty.setTitleProperty(listCommentPostive.get(p).getCommentPostiveText());
            listProperties.add(itemProperty);
        }
        for (int n=0 ; n< listCommentNegative.size(); n++){
            ModelCommentProperty itemProperty = new ModelCommentProperty();
            itemProperty.setPostiveProperty(false);
            itemProperty.setTitleProperty(listCommentNegative.get(n).getCommentNegativeText());
            listProperties.add(itemProperty);
        }

        if (listProperties.size() > 0){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
            RecyclerViewListCommentProperty recyclerViewListCommentProperty = new RecyclerViewListCommentProperty(context , listProperties);
            holder.listPostiveAndNegativeComment.setLayoutManager(linearLayoutManager);
            holder.listPostiveAndNegativeComment.setAdapter(recyclerViewListCommentProperty);
        }


        holder.txtNumLikedComment.setText(commentCountLiked + " + ");
        holder.txtNumDisLikedComment.setText(commentCountDisLiked + " - ");

        ModelItemComment comment = new ModelItemComment();
        comment.setCommentId(commentId);
        comment.setIconDisLikedComment(holder.iconDisLikedComment);
        comment.setIconLikedComment(holder.iconLikedComment);
        comment.setTxtNumDisLikedComment(holder.txtNumDisLikedComment);
        comment.setTxtNumLikedComment(holder.txtNumLikedComment);
        saveItemCommentToList(comment);

        if (commentUserLiked == 1){
            if (commentUserUserLikedDisLiked.equals("like")){
                markLikedAndDisLickedComment(commentId , true);
            }
            else if (commentUserUserLikedDisLiked.equals("dis_like")){
                markLikedAndDisLickedComment(commentId , false);
            }
        }



        holder.btnLikedComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickLickedOrDisLickComment.onClickComment(commentId , true);
            }
        });

        holder.btnDisLikedComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickLickedOrDisLickComment.onClickComment(commentId , false);
            }
        });

    }



    private void saveItemCommentToList(ModelItemComment comment){
        boolean existComment= false;
        for (int i=0 ; i<listItemComments.size() ; i++){
            if (comment.getCommentId() == listItemComments.get(i).getCommentId()){
                existComment = true;
                break;
            }
        }
        if (!existComment){
            listItemComments.add(comment);
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void setDefaultIconAndTextLick(ModelItemComment comment) {
        int disSelectedColor = context.getColor(R.color.grey_600);

        comment.getIconDisLikedComment().setColorFilter(disSelectedColor ,android.graphics.PorterDuff.Mode.MULTIPLY);
        comment.getTxtNumDisLikedComment().setTextColor(disSelectedColor);

        comment.getIconLikedComment().setColorFilter(disSelectedColor ,android.graphics.PorterDuff.Mode.MULTIPLY);
        comment.getTxtNumLikedComment().setTextColor(disSelectedColor);
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void markLikedAndDisLickedComment(int commentId , boolean isLicked){
        ModelItemComment comment = null;
        for (int i=0 ; i<listItemComments.size() ; i++){
            if (commentId == listItemComments.get(i).getCommentId()){
                comment = listItemComments.get(i);
                break;
            }
        }
        if (comment != null){
            setDefaultIconAndTextLick(comment);
            int disLickColor = context.getColor(R.color.red_400);
            int lickColor = context.getColor(R.color.green_400);

            if (isLicked){
                comment.getIconLikedComment().setColorFilter(lickColor ,android.graphics.PorterDuff.Mode.MULTIPLY);
                comment.getTxtNumLikedComment().setTextColor(lickColor);
            }
            else {
                comment.getIconDisLikedComment().setColorFilter(disLickColor ,android.graphics.PorterDuff.Mode.MULTIPLY);
                comment.getTxtNumDisLikedComment().setTextColor(disLickColor);
            }
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    public void submitLickAndDisLickComment(int commentId , boolean isLicked , int countPostive , int countNegative , int StateCheck){
        ModelItemComment comment = null;
        for (int i=0 ; i<listItemComments.size() ; i++){
            if (commentId == listItemComments.get(i).getCommentId()){
                comment = listItemComments.get(i);
                break;
            }
        }
        if (comment != null){
            comment.getTxtNumLikedComment().setText(countPostive + " + ");
            comment.getTxtNumDisLikedComment().setText(countNegative + " - ");
            if (StateCheck > 0){
                markLikedAndDisLickedComment(commentId , isLicked);
            }
            else {
                setDefaultIconAndTextLick(comment);
            }
        }
    }



    @Override
    public int getItemCount() {
        if (listComments == null){
            return 0;
        }
        else {
            return listComments.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listComments.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }

    public interface OnClickLickedOrDisLickComment{
        void onClickComment(int commentId , boolean isLocking);
    }

    public class ItemComment extends RecyclerView.ViewHolder{

        TextView txtScore , titleComment , dateComment ,
                userComment , offerUserComment , textComment ;
        CardView txtIsUserBuy;
        RecyclerView listPostiveAndNegativeComment;
        LinearLayout btnLikedComment , btnDisLikedComment;
        ImageView iconLikedComment , iconDisLikedComment;
        TextView txtNumLikedComment , txtNumDisLikedComment;


        public ItemComment(@NonNull View itemView) {
            super(itemView);
            txtScore = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_txtScore);
            titleComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_titleComment);
            dateComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_dateComment);
            userComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_userComment);
            txtIsUserBuy = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListCommentProduct_txtIsUserBuy);
            offerUserComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_offerUserComment);
            textComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_textComment);
            listPostiveAndNegativeComment = (RecyclerView) itemView.findViewById(R.id.recyclerViewListCommentProduct_listPostiveAndNegativeComment);

            btnLikedComment = (LinearLayout) itemView.findViewById(R.id.linearLayout_recyclerViewListCommentProduct_btnLikedComment);
            iconLikedComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListCommentProduct_iconLikedComment);
            txtNumLikedComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_txtNumLikedComment);

            btnDisLikedComment = (LinearLayout) itemView.findViewById(R.id.linearLayout_recyclerViewListCommentProduct_btnDisLikedComment);
            iconDisLikedComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListCommentProduct_iconDisLikedComment);
            txtNumDisLikedComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProduct_txtNumDisLikedComment);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }


    public class ModelItemComment{
        private int commentId;
        private ImageView iconLikedComment , iconDisLikedComment;
        private TextView txtNumLikedComment , txtNumDisLikedComment;

        public int getCommentId() {
            return commentId;
        }

        public void setCommentId(int commentId) {
            this.commentId = commentId;
        }

        public ImageView getIconLikedComment() {
            return iconLikedComment;
        }

        public void setIconLikedComment(ImageView iconLikedComment) {
            this.iconLikedComment = iconLikedComment;
        }

        public ImageView getIconDisLikedComment() {
            return iconDisLikedComment;
        }

        public void setIconDisLikedComment(ImageView iconDisLikedComment) {
            this.iconDisLikedComment = iconDisLikedComment;
        }

        public TextView getTxtNumLikedComment() {
            return txtNumLikedComment;
        }

        public void setTxtNumLikedComment(TextView txtNumLikedComment) {
            this.txtNumLikedComment = txtNumLikedComment;
        }

        public TextView getTxtNumDisLikedComment() {
            return txtNumDisLikedComment;
        }

        public void setTxtNumDisLikedComment(TextView txtNumDisLikedComment) {
            this.txtNumDisLikedComment = txtNumDisLikedComment;
        }
    }


}
