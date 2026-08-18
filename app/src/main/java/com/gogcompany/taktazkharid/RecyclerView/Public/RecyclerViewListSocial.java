package com.gogcompany.taktazkharid.RecyclerView.Public;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Public.ModelSocial;

import java.util.List;

public class RecyclerViewListSocial extends RecyclerView.Adapter<RecyclerViewListSocial.ItemSocial> {

    Context context;
    List<ModelSocial> listSocials;
    OnClickSocialListener onClickSocialListener;
    public RecyclerViewListSocial(Context context , List<ModelSocial> listSocials , OnClickSocialListener onClickSocialListener){
        this.context = context;
        this.listSocials = listSocials;
        this.onClickSocialListener = onClickSocialListener;
    }


    @NonNull
    @Override
    public ItemSocial onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_item_social, parent,false);
        ItemSocial itemSocial = new ItemSocial(view);
        return itemSocial;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull ItemSocial holder, int position) {
        ModelSocial itemSocial = listSocials.get(position);
        String titleSocial = itemSocial.getTitleSocial();
        String hashSocial = itemSocial.getHashSocial();

        holder.titleSocial.setText(titleSocial);

        String url= "";
        int background = 0;
        Drawable icon= null;
        if (titleSocial.equals("telegram")){
            url = "https://www.telegram.me/"+hashSocial;
            background = ContextCompat.getColor(context, R.color.backgroudColorSocialTelegram);
            icon = ContextCompat.getDrawable(context, R.drawable.telegram);
        }
        if (titleSocial.equals("instagram")){
            url = "https://www.instagram.com/"+hashSocial;
            background = ContextCompat.getColor(context, R.color.backgroudColorSocialInstagram);
            icon = ContextCompat.getDrawable(context, R.drawable.instagram);
        }
        if (titleSocial.equals("twitter")){
            url = "https://twitter.com/"+hashSocial;
            background = ContextCompat.getColor(context, R.color.backgroudColorSocialTwitter);
            icon = ContextCompat.getDrawable(context, R.drawable.twitter);
        }
        if (titleSocial.equals("facebook")){
            url = "https://facebook.com/"+hashSocial;
            background = ContextCompat.getColor(context, R.color.backgroudColorSocialFacebook);
            icon = ContextCompat.getDrawable(context, R.drawable.facebook);
        }

        holder.itemSocial.setCardBackgroundColor(background);
        holder.iconSocial.setImageDrawable(icon);
        String finalUrl = url;
        holder.itemSocial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickSocialListener.onClick(finalUrl);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listSocials.size();
    }

    public interface OnClickSocialListener{
        void onClick(String url);
    }

    public class ItemSocial extends RecyclerView.ViewHolder{
        CardView itemSocial;
        TextView titleSocial;
        ImageView iconSocial;
        public ItemSocial(@NonNull View itemView) {
            super(itemView);
            itemSocial = (CardView) itemView.findViewById(R.id.cardView_recyclerViewSocial_itemSocial);
            titleSocial = (TextView) itemView.findViewById(R.id.textView_recyclerViewSocial_titleSocial);
            iconSocial = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewSocial_iconSocial);
        }
    }
}
