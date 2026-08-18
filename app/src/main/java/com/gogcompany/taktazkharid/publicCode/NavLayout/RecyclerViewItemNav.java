package com.gogcompany.taktazkharid.publicCode.NavLayout;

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

import java.util.List;

public class RecyclerViewItemNav extends RecyclerView.Adapter<RecyclerViewItemNav.ItemNavViewHolder> {

    OnClickItemNav onClickItemNav;

    Context context;
    List<ModelItemNavs> listNavs;
    public RecyclerViewItemNav(Context context , List<ModelItemNavs> listNavs){
        this.context = context;
        this.listNavs = listNavs;
    }


    @NonNull
    @Override
    public ItemNavViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_item_nav, parent , false);
        ItemNavViewHolder itemNavViewHolder = new ItemNavViewHolder(view);
        return itemNavViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemNavViewHolder holder, int position) {
        ModelItemNavs itemNavs = listNavs.get(position);
        int itemStep = itemNavs.getStep();
        String itemId = itemNavs.getId();
        String itemTitle = itemNavs.getTitle();
        String itemLayout = itemNavs.getLayout();

        holder.titleNav.setText(itemTitle);
        if (position == listNavs.size() - 1){
            holder.arrow.setVisibility(View.GONE);
        }


        holder.Nav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemNav.onClick(itemStep , itemId , itemLayout);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listNavs.size();
    }


    public void setOnClickItemNav(OnClickItemNav onClickItemNav){
        this.onClickItemNav = onClickItemNav;
    }

    public interface OnClickItemNav{
        void onClick(int itemStep , String itemId , String itemLayout);
    }

    public class ItemNavViewHolder extends RecyclerView.ViewHolder{
        CardView Nav;
        TextView titleNav;
        ImageView arrow;
        public ItemNavViewHolder(@NonNull View itemView) {
            super(itemView);
            Nav = (CardView) itemView.findViewById(R.id.cardView_layoutNav_Nav);
            titleNav = (TextView) itemView.findViewById(R.id.textView_layoutNav_titleNav);
            arrow = (ImageView) itemView.findViewById(R.id.imageView_layoutNav_arrow);
        }
    }
}
