package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPaymentActive;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentUserPaymentPanelTabOneContract {
    interface FragmentUserPaymentPanelTabOneView extends BaseView{
        void readyRecyclerViewListPaymentActive(boolean existPaymentActive , RecyclerViewListPaymentActive recyclerViewListPaymentActive);
        void getChangeValRequestPaymentClient(String valRequestPrice , String valTotalPrice);
    }
    interface FragmentUserPaymentPanelTabOnePresenter extends BasePresenter<FragmentUserPaymentPanelTabOneView>{
        void onChangeRequestPriceClient(int requestPrice);
    }
}
