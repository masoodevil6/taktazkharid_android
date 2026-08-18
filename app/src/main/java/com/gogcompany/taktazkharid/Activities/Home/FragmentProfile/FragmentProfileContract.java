package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentProfileContract {
    interface FragmentProfileView extends BaseView{
        void onBackPress();
    }
    interface FragmentProfilePresenter extends BasePresenter<FragmentProfileView>{

    }
}
