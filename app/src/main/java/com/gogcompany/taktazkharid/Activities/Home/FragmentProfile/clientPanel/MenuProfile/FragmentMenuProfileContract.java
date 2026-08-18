package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile;

import android.graphics.drawable.Drawable;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentMenuProfileContract {
    interface FragmentMenuProfileView extends BaseView{
        void getInfoClientProfile(String userName , String userPrice);
        void getAvatarPanelClient(Drawable drawableAvatar);
    }
    interface FragmentMenuProfilePresenter extends BasePresenter<FragmentMenuProfileView>{
        void gotoFragmentDialogChangeAvatar();
        void gotoFragmentDialogChangePassword();
        void doExitProfile();
    }

}
