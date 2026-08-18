package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile;

import android.content.Context;
import android.os.Handler;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.CreateAccount.FragmentRegisterView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertEmailFragment.FragmentInsertEmailView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertPasswordFragment.FragmentInsertPasswordView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FragmentPanelView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

import static com.gogcompany.taktazkharid.core.G.clientIsLogin;

public class FragmentProfilePresenter implements FragmentProfileContract.FragmentProfilePresenter {

    public static final String BACK_STACK_PROFILE_FRAGMENT  = "FormInsertDataLogin";
    Fragment fragment;

    FragmentProfileContract.FragmentProfileView view;
    FragmentProfileModel fragmentProfileModel;
    PublicCodeFragmentManager publicCodeFragmentManager;

    Context context;
    FragmentManager fragmentManager;
    int ViewFragmentId;
    public FragmentProfilePresenter(Context context , FragmentManager fragmentManager ,  int ViewFragmentId){
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.ViewFragmentId = ViewFragmentId;
    }


    @Override
    public void onAttach(FragmentProfileContract.FragmentProfileView view) {
        this.view =view;
        fragmentProfileModel = new FragmentProfileModel();
        fragment = setupFragmentProfile();

        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager ,ViewFragmentId);
        publicCodeFragmentManager.commitFragment( fragment , "" );



    }

    //// fragment profile
    private Fragment setupFragmentProfile() {
        if (clientIsLogin){
            return setupFragmentPanel();
        }
        else {
            return setupFragmentLogin();
        }
    }

    private FragmentInsertEmailView setupFragmentLogin(){
        FragmentInsertEmailView fragmentInsertEmailView = new FragmentInsertEmailView();
        goToFragmentInsertPassword(fragmentInsertEmailView);
        return fragmentInsertEmailView;
    }

    private FragmentPanelView setupFragmentPanel(){
        FragmentPanelView fragmentPanelView = new FragmentPanelView();
        return fragmentPanelView;
    }

    private void goToFragmentInsertPassword(FragmentInsertEmailView fragmentInsertEmailView){
        fragmentInsertEmailView.setOnFinishInsertEmail(new FragmentInsertEmailView.OnFinishInsertEmail() {
            @Override
            public void onFinish(String email , String type) {

                if (type.equals("goToLogin")){
                    FragmentInsertPasswordView fragmentInsertPasswordView =
                            new FragmentInsertPasswordView(email, new FragmentInsertPasswordView.OnFinishLogin() {
                                @Override
                                public void gotoInsertEmail() {
                                    view.onBackPress();
                                }

                                @Override
                                public void gotoClientPanel() {
                                    publicCodeFragmentManager.deleteBackStackFragment(BACK_STACK_PROFILE_FRAGMENT);
                                    Fragment fragmentPanelView = setupFragmentPanel();
                                    publicCodeFragmentManager.commitFragment(fragmentPanelView , "");
                                }
                            });

                    publicCodeFragmentManager.commitFragment(fragmentInsertPasswordView , BACK_STACK_PROFILE_FRAGMENT);
                }
                else {
                    FragmentRegisterView fragmentRegisterView = new FragmentRegisterView(email);
                    publicCodeFragmentManager.commitFragment(fragmentRegisterView , BACK_STACK_PROFILE_FRAGMENT);
                }
            }
        });
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
