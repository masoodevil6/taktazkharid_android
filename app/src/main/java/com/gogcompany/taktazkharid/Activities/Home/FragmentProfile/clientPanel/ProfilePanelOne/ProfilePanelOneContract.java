package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.ProfilePanelOne;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.models.Login.ModelSendInfoClient;

public interface ProfilePanelOneContract {
    interface ProfilePanelOneView extends BaseView{
        void getInfoClientProfile(ModelResultInfoProfileClient data);
        ModelSendInfoClient getInfoClient();
        String getNewEmailClient();
    }
    interface ProfilePanelOnePresenter extends BasePresenter<ProfilePanelOneView>{

    }
}
