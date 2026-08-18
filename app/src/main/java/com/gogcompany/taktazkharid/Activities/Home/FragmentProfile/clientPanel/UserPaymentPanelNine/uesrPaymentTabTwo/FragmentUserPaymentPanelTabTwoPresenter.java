package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.uesrPaymentTabTwo;

import android.content.Context;

public class FragmentUserPaymentPanelTabTwoPresenter implements FragmentUserPaymentPanelTabTwoContract.FragmentUserPaymentPanelTabTwoPresenter {

    FragmentUserPaymentPanelTabTwoContract.FragmentUserPaymentPanelTabTwoView view;
    FragmentUserPaymentPanelTabTwoModel fragmentUserPaymentPanelTabTwoModel;

    Context context;
    public FragmentUserPaymentPanelTabTwoPresenter(Context context){
        this.context = context;
    }

    @Override
    public void onAttach(FragmentUserPaymentPanelTabTwoContract.FragmentUserPaymentPanelTabTwoView view) {
        this.view = view;
        fragmentUserPaymentPanelTabTwoModel = new FragmentUserPaymentPanelTabTwoModel(context);
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
