package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabThree;

import android.content.Context;

public class FragmentUserPaymentPanelTabThreePresenter implements FragmentUserPaymentPanelTabThreeContract.FragmentUserPaymentPanelTabThreePresenter {

    FragmentUserPaymentPanelTabThreeContract.FragmentUserPaymentPanelTabThreeView view;
    FragmentUserPaymentPanelTabThreeModel fragmentUserPaymentPanelTabThreeModel;

    Context context;
    public FragmentUserPaymentPanelTabThreePresenter(Context context){
        this.context = context;
    }

    @Override
    public void onAttach(FragmentUserPaymentPanelTabThreeContract.FragmentUserPaymentPanelTabThreeView view) {
        this.view = view;
        fragmentUserPaymentPanelTabThreeModel = new FragmentUserPaymentPanelTabThreeModel(context);
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
