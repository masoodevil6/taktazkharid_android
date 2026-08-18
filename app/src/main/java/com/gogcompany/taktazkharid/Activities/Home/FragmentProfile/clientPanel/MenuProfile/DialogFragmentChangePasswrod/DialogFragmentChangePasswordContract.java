package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentChangePasswrod;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentChangePasswordContract {
    interface DialogFragmentChangePasswordView extends BaseView{
        String getLastPasswordClient();
        void dismissDialogFragmentChangePassword();
    }
    interface DialogFragmentChangePasswordPresenter extends BasePresenter<DialogFragmentChangePasswordView>{
        void subForgetLastPasswordClient();
    }
}
