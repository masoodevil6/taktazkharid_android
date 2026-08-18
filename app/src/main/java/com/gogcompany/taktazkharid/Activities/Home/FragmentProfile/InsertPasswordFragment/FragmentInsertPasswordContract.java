package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertPasswordFragment;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentInsertPasswordContract {
    interface FragmentInsertPasswordView extends BaseView{
        void onInsertPassword();
        void onFinishGoToInsertEmail();
        void onFinishGoToClientPanel();
    }
    interface FragmentInsertPasswordPresenter extends BasePresenter<FragmentInsertPasswordView>{
        void submitPasswordClient(String email  , String pass);
    }
}
