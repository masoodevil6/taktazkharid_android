package com.gogcompany.taktazkharid.publicCode.NavLayout;

import android.content.Context;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;

import java.util.List;

public class LayoutListNav {

    IntentBetweenActivity intentBetweenActivity;

    RecyclerView recyclerView;
    int listNavSize;
    Context context;
    public LayoutListNav(Context context , View view , List<ModelItemNavs> listNavs){
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
        listNavSize = listNavs.size();
        this.context = context;
        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView_layoutNav_listNav);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                context,
                RecyclerView.HORIZONTAL,
                false
        );
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerViewItemNav recyclerViewItemNav = new RecyclerViewItemNav(context , listNavs);
        recyclerView.setAdapter(recyclerViewItemNav);
        recyclerViewItemNav.setOnClickItemNav(new RecyclerViewItemNav.OnClickItemNav() {
            @Override
            public void onClick(int itemStep, String itemId, String itemLayout) {
                gotoActivityNav(itemStep , itemId , itemLayout);
            }
        });

    }

    private void gotoActivityNav(int itemStep, String itemId, String itemLayout){
        if (itemStep != listNavSize - 1){
            if (itemStep>=0 && itemStep<=2 && (itemLayout.equals("home") || itemLayout.equals("category"))){
                intentBetweenActivity.goHomeActivity(itemStep , Integer.parseInt(itemId) , false , false);
            }
            else if (itemStep>=3 && itemStep<=4 && (itemLayout.equals("category") || itemLayout.equals("brand"))){
                intentBetweenActivity.goSearchProductActivity(itemStep , Integer.parseInt(itemId));
            }
            else if (itemLayout.equals("product")){
                intentBetweenActivity.goProductActivity(itemId);
            }
        }
    }
}
