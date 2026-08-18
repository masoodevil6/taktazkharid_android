package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultListCodeOffPanel;

import java.util.List;

public class RecyclerViewListCodeOffClientPanel extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultListCodeOffPanel> listCodeOff;
    public RecyclerViewListCodeOffClientPanel(Context context , List<ModelResultListCodeOffPanel> listCodeOff){
        this.context = context;
        this.listCodeOff = listCodeOff;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_code_off_client , parent ,false);
            return new ItemCodeOff(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemCodeOff) {
            prepareHolderItemCodeOff((ItemCodeOff) holder, position);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void prepareHolderItemCodeOff(ItemCodeOff holder, int position) {
        ModelResultListCodeOffPanel itemCodeOff = listCodeOff.get(position);
        String codeOffText = itemCodeOff.getCodOffText();
        int codeOffPercent = itemCodeOff.getCodOffPercent();
        int codeOffActive = itemCodeOff.getCodOffActive();

        String codeOffStatus = "مصرف نشده";
        int colorStatus = context.getColor(R.color.green_400);
        if (codeOffActive != 1){
            codeOffStatus = "مصرف شده";
            colorStatus = context.getColor(R.color.red_400);
        }

        holder.formActiveCodeOff.setCardBackgroundColor(colorStatus);
        holder.titleActiveCodeOff.setText(codeOffStatus);
        holder.textCodeOff.setText(codeOffText);
        holder.percentCodeOff.setText(codeOffPercent + context.getString(R.string.fragmentCodeOffClientPanel_textView_passPercentCodeOff));
    }


    @Override
    public int getItemCount() {
        if (listCodeOff == null){
            return 0;
        }
        else {
            return listCodeOff.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listCodeOff.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }


    class ItemCodeOff extends RecyclerView.ViewHolder{
        CardView formActiveCodeOff;
        TextView titleActiveCodeOff , textCodeOff , percentCodeOff;
        public ItemCodeOff(@NonNull View itemView) {
            super(itemView);
            formActiveCodeOff = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListCodeOffClient_formActiveCodeOff);
            titleActiveCodeOff = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCodeOffClient_titleActiveCodeOff);
            textCodeOff = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCodeOffClient_textCodeOff);
            percentCodeOff = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCodeOffClient_percentCodeOff);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }

}
