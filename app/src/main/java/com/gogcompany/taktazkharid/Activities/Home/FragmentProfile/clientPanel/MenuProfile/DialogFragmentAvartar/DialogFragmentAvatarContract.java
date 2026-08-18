package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentAvartar;

import android.graphics.drawable.Drawable;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewSelectAvatarClient;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface DialogFragmentAvatarContract {
    interface DialogFragmentAvatarView extends BaseView{
        void readyRecyclerViewSelectAvatarClient(RecyclerViewSelectAvatarClient recyclerViewSelectAvatarClient);
        void selectItemAvatarClient(int avatarId , Drawable drawable);
    }
    interface DialogFragmentAvatarPresenter extends BasePresenter<DialogFragmentAvatarView>{

    }
}
