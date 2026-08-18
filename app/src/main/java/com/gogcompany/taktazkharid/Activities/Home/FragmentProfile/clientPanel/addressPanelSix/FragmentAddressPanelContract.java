package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.addressPanelSix;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListAddressClient;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentAddressPanelContract {
    interface FragmentAddressPanelView extends BaseView{
        void readyRecyclerViewListAddressClient(boolean existListAddress ,boolean isFullAddress , RecyclerViewListAddressClient recyclerViewListAddressClient);
    }
    interface FragmentAddressPanelPresenter extends BasePresenter<FragmentAddressPanelView>{
        void gotoAddNewAddressClient();
    }
}
