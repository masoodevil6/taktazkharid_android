package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPackageBasket;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentInfoOrderClientContract {
    interface FragmentInfoOrderClientView extends BaseView{
        void visibleFormCancelOrPaymentOrderClient(boolean visible);
        void visibleFormUserCimmentOrderClient(boolean visibleUserComment , String orderComment);
        void readyRecyclerViewListPackageBasket(RecyclerViewListPackageBasket recyclerViewListPackageBasket);
    }
    interface FragmentInfoOrderClientPresenter extends BasePresenter<FragmentInfoOrderClientView>{
        void onClickCancelOrderClient();
        void onClickPaymentOrderClient();
        void onClickUserCommentOrderClient(String userComment);
    }
}
