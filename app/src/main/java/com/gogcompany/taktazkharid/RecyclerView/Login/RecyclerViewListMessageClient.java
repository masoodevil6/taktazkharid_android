package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.ModelResultListMessageClient;

import java.util.List;

public class RecyclerViewListMessageClient extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultListMessageClient> listMessages;
    public RecyclerViewListMessageClient(Context context , List<ModelResultListMessageClient> listMessages){
        this.context = context;
        this.listMessages = listMessages;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_message_client , parent , false);
            return new ItemMessage(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull  RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemMessage) {
            prepareHolderItemMassage((ItemMessage) holder, position);
        }
    }



    private void prepareHolderItemMassage(ItemMessage holder, int position) {
        ModelResultListMessageClient itemMessage = listMessages.get(position);
        String userMessageTitle =itemMessage.getUserMessageTitle();
        String userMessageDate =itemMessage.getUserMessageDate();
        String userMessageText =itemMessage.getUserMessageText();
        int userMessageVisit =itemMessage.getUserMessageVisit();

        holder.titleMessage.setText(userMessageTitle);
        holder.dateMessage.setText(userMessageDate);
        holder.textMessage.setText(userMessageText);
        if (userMessageVisit == 0){
            holder.formTitleNewMessage.setVisibility(View.VISIBLE);
        }
        else {
            holder.formTitleNewMessage.setVisibility(View.GONE);
        }
    }



    @Override
    public int getItemCount() {
        if (listMessages == null){
            return 0;
        }
        else {
            return listMessages.size();
        }
    }
    @Override
    public int getItemViewType(int position) {
        if (listMessages.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }

    class ItemMessage extends RecyclerView.ViewHolder{
        CardView formTitleNewMessage;
        TextView titleMessage , dateMessage , textMessage;
        public ItemMessage(@NonNull View itemView) {
            super(itemView);
            formTitleNewMessage = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListMessageClient_titleNewMessage);
            titleMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListMessageClient_titleMessage);
            dateMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListMessageClient_dateMessage);
            textMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewListMessageClient_textMessage);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }
}
