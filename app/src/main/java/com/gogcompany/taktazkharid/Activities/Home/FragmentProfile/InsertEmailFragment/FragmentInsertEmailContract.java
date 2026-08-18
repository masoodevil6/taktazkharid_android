package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertEmailFragment;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentInsertEmailContract {
    interface FragmentProfileView extends BaseView{
        void onClickSubmitData();
        void onFinishInsertEmail(String email , String type);
    }
    interface FragmentProfilePresenter extends BasePresenter<FragmentProfileView>{
        void submitEmailClient(String email);
    }
}
