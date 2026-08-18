package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ListAvatarPanelClient;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewSelectAvatarClient extends RecyclerView.Adapter<RecyclerViewSelectAvatarClient.ItemAvatar> {

    List<ModelSelectAvatar> listAvatar;
    List<ModelItemAvatar> listItemsAvatar;

    Context context;
    int avatarIdSelected;
    OnClickItemAvatar onClickItemAvatar;
    public RecyclerViewSelectAvatarClient(Context context , int avatarIdSelected, OnClickItemAvatar onClickItemAvatar){
        this.context = context;
        this.avatarIdSelected = avatarIdSelected;
        this.onClickItemAvatar = onClickItemAvatar;
        listItemsAvatar = new ArrayList<>();
        listAvatar = new ArrayList<>();
        readListAvatars();
    }

    public void readListAvatars(){
        ListAvatarPanelClient listAvatarPanelClient = new ListAvatarPanelClient(context);

        for (int i=0; i<8 ; i++){
            ModelSelectAvatar itemDrawable = new ModelSelectAvatar();
            Drawable drawableAvatar = listAvatarPanelClient.getAvatarWhitAvatarId(i);

            itemDrawable.setAvatarId(i);
            if (drawableAvatar != null){
                itemDrawable.setDrawableAvatar(drawableAvatar);
            }
            listAvatar.add(itemDrawable);
        }
    }

    @NonNull
    @Override
    public ItemAvatar onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_select_avatar_client , parent , false);
        ItemAvatar itemAvatar = new ItemAvatar(view);
        return itemAvatar;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull ItemAvatar holder, int position) {
        ModelSelectAvatar itemAvatar = listAvatar.get(position);
        int avatarId = itemAvatar.getAvatarId();
        Drawable avatarDrawable = itemAvatar.getDrawableAvatar();

        saveItemAvatarInList(avatarId , holder.itemAvatar);
        selectItemAvatarInList(avatarIdSelected);
        holder.imgAvatar.setImageDrawable(avatarDrawable);

        holder.itemAvatar.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectItemAvatarInList(avatarId);
                onClickItemAvatar.onClickItem(avatarId , avatarDrawable);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listAvatar.size();
    }




    public void saveItemAvatarInList(int avatarId , CardView itemAvatar){
        boolean existItem = false;
        for (int i=0 ; i<listItemsAvatar.size() ; i++){
            if (avatarId == listItemsAvatar.get(i).getAvatarId()){
                existItem = true;
                break;
            }
        }
        if (!existItem){
            ModelItemAvatar item = new ModelItemAvatar();
            item.setAvatarId(avatarId);
            item.setItemAvatar(itemAvatar);
            listItemsAvatar.add(item);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void selectItemAvatarInList(int avatarId){
        for (int i=0 ; i<listItemsAvatar.size() ; i++){
            ModelItemAvatar itemAvatar = listItemsAvatar.get(i);
            if (avatarId == itemAvatar.getAvatarId()){
                itemAvatar.getItemAvatar().setCardBackgroundColor(context.getColor(R.color.green_400));
            }
            else {
                itemAvatar.getItemAvatar().setCardBackgroundColor(context.getColor(R.color.white));
            }
        }
    }

    public interface OnClickItemAvatar{
        void onClickItem(int avatarId , Drawable drawable);
    }





    public class ItemAvatar extends RecyclerView.ViewHolder{
        CardView itemAvatar;
        ImageView imgAvatar;
        public ItemAvatar(@NonNull View itemView) {
            super(itemView);
            itemAvatar = (CardView) itemView.findViewById(R.id.cardView_recyclerViewSelectAvatarClient_itemAvatar);
            imgAvatar = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewSelectAvatarClient_imgAvatar);
        }
    }

    private class ModelSelectAvatar{
        protected int avatarId;
        protected Drawable drawableAvatar;

        public int getAvatarId() {
            return avatarId;
        }

        public void setAvatarId(int avatarId) {
            this.avatarId = avatarId;
        }

        public Drawable getDrawableAvatar() {
            return drawableAvatar;
        }

        public void setDrawableAvatar(Drawable drawableAvatar) {
            this.drawableAvatar = drawableAvatar;
        }
    }

    private class ModelItemAvatar{
        protected int avatarId;
        protected CardView itemAvatar;

        public int getAvatarId() {
            return avatarId;
        }

        public void setAvatarId(int avatarId) {
            this.avatarId = avatarId;
        }

        public CardView getItemAvatar() {
            return itemAvatar;
        }

        public void setItemAvatar(CardView itemAvatar) {
            this.itemAvatar = itemAvatar;
        }
    }
}
