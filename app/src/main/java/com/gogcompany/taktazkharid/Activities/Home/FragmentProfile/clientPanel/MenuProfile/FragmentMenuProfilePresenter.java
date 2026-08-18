package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentAvartar.DialogFragmentAvatarView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentChangePasswrod.DialogFragmentChangePasswordView;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.ListAvatarPanelClient;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

public class FragmentMenuProfilePresenter implements FragmentMenuProfileContract.FragmentMenuProfilePresenter {

    private final String BACK_STACK_DIALOG_FRAGMENT_CHOOSE_AVATAR = "CHOOSE_AVATAR_CLIENT";
    private final String BACK_STACK_DIALOG_FRAGMENT_CHANGE_PASSWORD = "CHANGE_PASSWORD_CLIENT";

    FragmentMenuProfileContract.FragmentMenuProfileView view;
    fragmentMenuProfileModel fragmentMenuProfileModel;

    LoadingDataLayout loadingDataLayout;
    IntentBetweenActivity intentBetweenActivity;
    int avatarIdSelected;

    Context context;
    Activity activity;
    FragmentManager fragmentManager;
    View checkNet;
    public FragmentMenuProfilePresenter(Context context , Activity activity, FragmentManager fragmentManager, View checkNet) {
        this.context = context;
        this.activity = activity;
        this.fragmentManager = fragmentManager;
        this.checkNet = checkNet;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }


    @Override
    public void onAttach(FragmentMenuProfileContract.FragmentMenuProfileView view) {
        this.view = view;
        fragmentMenuProfileModel = new fragmentMenuProfileModel(context);
        loadingDataLayout = new LoadingDataLayout(context, checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetInfoClientProfile();
            }
        });
    }


    private void setOnGetInfoClientProfile() {
        fragmentMenuProfileModel.setOnGetInfoClientProfile(new fragmentMenuProfileModel.OnGetInfoClientProfile() {
            @Override
            public void onGetData(ModelResultInfoProfileClient data) {
                getInfoClientProfile(data);
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }


    private void getInfoClientProfile(ModelResultInfoProfileClient data) {
        String userName = data.getUserName() + " " + data.getUserFamily();
        String userPrice = data.getUserPrice();
        avatarIdSelected = data.getUserFace();

        ListAvatarPanelClient listAvatarPanelClient = new ListAvatarPanelClient(context);
        Drawable drawableAvatar = listAvatarPanelClient.getAvatarWhitAvatarId(avatarIdSelected);

        view.getInfoClientProfile(userName , userPrice);
        view.getAvatarPanelClient(drawableAvatar);
    }

    @Override
    public void gotoFragmentDialogChangeAvatar() {
        DialogFragmentAvatarView dialogFragmentAvatarView =
                new DialogFragmentAvatarView(avatarIdSelected ,
                        new DialogFragmentAvatarView.OnSelectAvatarClient() {
                    @Override
                    public void onClickItem(int avatarId , Drawable drawable) {
                        avatarIdSelected = avatarId;
                        view.getAvatarPanelClient(drawable);
                    }
                });
        dialogFragmentAvatarView.show(fragmentManager , BACK_STACK_DIALOG_FRAGMENT_CHOOSE_AVATAR);
    }

    @Override
    public void gotoFragmentDialogChangePassword() {
        DialogFragmentChangePasswordView dialogFragmentChangePasswordView = new DialogFragmentChangePasswordView();
        dialogFragmentChangePasswordView.show(fragmentManager , BACK_STACK_DIALOG_FRAGMENT_CHANGE_PASSWORD);
    }

    @Override
    public void doExitProfile() {
        fragmentMenuProfileModel.existPanel();
        intentBetweenActivity.resetActivity(activity);
    }



    @Override
    public void onDetach() {
        view = null;
    }


}
