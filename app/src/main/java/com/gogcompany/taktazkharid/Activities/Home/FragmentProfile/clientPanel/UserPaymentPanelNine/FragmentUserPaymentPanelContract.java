package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentUserPaymentPanelContract {
    interface FragmentUserPaymentPanelView extends BaseView{
        void onAttachFragmentStepper();
        void onDetachFragmentStepper();
    }
    interface FragmentUserPaymentPanelPresenter extends BasePresenter<FragmentUserPaymentPanelView>{

    }
}
