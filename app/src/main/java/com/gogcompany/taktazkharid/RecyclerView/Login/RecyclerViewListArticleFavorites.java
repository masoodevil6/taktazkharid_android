package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.ModelResultArticleFavorites;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListArticleFavorites extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultArticleFavorites> listArticles;
    OnClickItemArticleFavorites onClickItemArticleFavorites;
    public RecyclerViewListArticleFavorites(Context context ,
                                            List<ModelResultArticleFavorites> listArticles ,
                                            OnClickItemArticleFavorites onClickItemArticleFavorites){
        this.context = context;
        this.listArticles = listArticles;
        this.onClickItemArticleFavorites = onClickItemArticleFavorites;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_article_favorites , parent ,false);
            return new ItemArticleFavorite(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemArticleFavorite) {
            prepareHolderItemArticleFavorites((ItemArticleFavorite) holder, position);
        }
    }

    private void prepareHolderItemArticleFavorites(ItemArticleFavorite holder, int position) {

        ModelResultArticleFavorites itemArticle = listArticles.get(position);
        int articleUserFavoritesId= itemArticle.getUserFavoritesArticleId();
        int articleChildId = itemArticle.getArticleChildId();
        String articleParentTitleEn = itemArticle.getArticleParentTitleEn();
        String articleChildTitleFa = itemArticle.getArticleChildTitleFa();
        String articleChildTitleEn = itemArticle.getArticleChildTitleEn();
        String articleChildDatePublished = itemArticle.getArticleChildDatePublish();
        String articleChildDescription = itemArticle.getArticleChildDescription();

        String urlArticle = URL_SITE + "article/reading/" + articleParentTitleEn + "/" + articleChildTitleEn;
        String imgSrc = URL_SITE + "public/picture/articles/"+articleChildId+"/baner.png";

        holder.titleArticle.setText(articleChildTitleFa);
        holder.timePublishArticle.setText(articleChildDatePublished);
        holder.descArticle.setText(articleChildDescription);
        Picasso.with(context).load(imgSrc).into(holder.imgArticle);

        holder.itemArticle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemArticleFavorites.onClickItem(urlArticle);
            }
        });
        holder.deleteArticle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemArticleFavorites.onDeleteItem(articleUserFavoritesId);
            }
        });
    }


    @Override
    public int getItemCount() {
        if (listArticles == null){
            return 0;
        }
        else {
            return listArticles.size();
        }
    }


    @Override
    public int getItemViewType(int position) {
        if (listArticles.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }




    public interface OnClickItemArticleFavorites{
        void onClickItem(String urlArticle);
        void onDeleteItem(int ArticleFavoriteId);
    }

    class ItemArticleFavorite extends RecyclerView.ViewHolder{
        CardView itemArticle , deleteArticle;
        ImageView imgArticle;
        TextView titleArticle , timePublishArticle , descArticle;
        public ItemArticleFavorite(@NonNull View itemView) {
            super(itemView);
            itemArticle = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListArticleFavorites_itemArticle);
            imgArticle = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListArticleFavorites_imgArticle);
            titleArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewListArticleFavorites_titleArticle);
            timePublishArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewListArticleFavorites_timePublishArticle);
            descArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewListArticleFavorites_descArticle);
            deleteArticle = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListArticleFavorites_deleteArticle);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }
}
