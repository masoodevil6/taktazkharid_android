package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CodeOffPanelFive;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCodeOffClientPanel;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentCodeOffClientPanelContract {
    interface FragmentCodeOffClientPanelView extends BaseView{
        void readyRecyclerViewListCodeOffClientPanel(boolean existCodeOff , RecyclerViewListCodeOffClientPanel recyclerViewListCodeOffClientPanel);
        String getInputSearchCodeOff();
    }
    interface FragmentCodeOffClientPanelPresenter extends BasePresenter<FragmentCodeOffClientPanelView>{
        void startGetMoreCodeOffPanel(LinearLayoutManager linearLayoutManager);
    }
}
