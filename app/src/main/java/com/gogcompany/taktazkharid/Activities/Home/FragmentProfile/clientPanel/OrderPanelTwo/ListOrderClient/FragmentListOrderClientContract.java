package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.ListOrderClient;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListOrderClient;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;

public interface FragmentListOrderClientContract {
    interface FragmentListOrderClientView extends BaseView{
        String getInputResOrderSearched();
        void onGetOrderSelected(ModelResultDataOrderClient orderClient);
        void readyRecyclerViewListOrderClient(int sizeOfList , RecyclerViewListOrderClient recyclerViewListOrderClient);
    }
    interface FragmentListOrderClientPresenter extends BasePresenter<FragmentListOrderClientView>{
        void startGetMoreOrderClient(LinearLayoutManager linearLayoutManager);
    }
}
