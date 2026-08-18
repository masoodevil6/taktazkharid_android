package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MessageClientPanelEight;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListMessageClient;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentMessageClientPanelContract {
    interface FragmentMessageClientPanelView extends BaseView{
        void readyRecyclerViewListMessageClient(boolean existMessageClient , RecyclerViewListMessageClient recyclerViewListMessageClient);
    }
    interface FragmentMessageClientPanelPresenter extends BasePresenter<FragmentMessageClientPanelView>{
        void startGetMoreListMessageClient(LinearLayoutManager linearLayoutManager);
    }
}
