package com.gogcompany.taktazkharid.RecyclerView.Public;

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
import com.gogcompany.taktazkharid.models.Public.ModelResultLastArticle;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewLastArticle extends RecyclerView.Adapter<RecyclerViewLastArticle.ItemArticle> {

    List<ModelResultLastArticle> listArticles;
    Context context;
    OnClickItemArticleListener onClickItemArticleListener;
    public RecyclerViewLastArticle(Context context, List<ModelResultLastArticle> listArticles , OnClickItemArticleListener onClickItemArticleListener){
        this.context = context;
        this.listArticles = listArticles;
        this.onClickItemArticleListener = onClickItemArticleListener;
    }


    @NonNull
    @Override
    public ItemArticle onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_last_articles , parent , false);
        ItemArticle itemArticle = new ItemArticle(view);
        return itemArticle;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemArticle holder, int position) {
        ModelResultLastArticle itemArticle = listArticles.get(position);
        int articleChildId = itemArticle.getArticle_child_id();
        String articleChildTitleFa = itemArticle.getArticleChildTitleFa();
        String timeReading = itemArticle.getArticleChildPeriodReadding() + " دقیقه مطالعه";
        String descriptionArticle = itemArticle.getArticleChildDescription();
        String urlArticle = URL_SITE + "article/reading/" + itemArticle.getArticleChildUrl();

        String imgSrc = URL_SITE + "public/picture/articles/"+articleChildId+"/baner.png";
        Picasso.with(context).load(imgSrc).into(holder.imgArticle);
        holder.titleArticle.setText(articleChildTitleFa);
        holder.timeReadingArticle.setText(timeReading);
        holder.descriptionArticle.setText(descriptionArticle);

        holder.itemArticle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemArticleListener.OnClick(urlArticle);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listArticles.size();
    }

    public interface OnClickItemArticleListener{
        void OnClick(String url);
    }

    public class ItemArticle extends RecyclerView.ViewHolder{
        CardView itemArticle;
        ImageView imgArticle;
        TextView titleArticle , timeReadingArticle , descriptionArticle;
        public ItemArticle(@NonNull View itemView) {
            super(itemView);
            itemArticle = (CardView) itemView.findViewById(R.id.cardView_recyclerViewLastArticle_itemArticle);
            imgArticle = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewLastArticle_imgArticle);
            titleArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewLastArticle_titleArticle);
            timeReadingArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewLastArticle_timeReadingArticle);
            descriptionArticle = (TextView) itemView.findViewById(R.id.textView_recyclerViewLastArticle_descriptionArticle);
        }
    }
}
