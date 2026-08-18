package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne.FragmentUserPaymentPanelTabOneView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabThree.FragmentUserPaymentPanelTabThreeView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.uesrPaymentTabTwo.FragmentUserPaymentPanelTabTwoView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

public class FragmentUserPaymentPanelPresenter implements FragmentUserPaymentPanelContract.FragmentUserPaymentPanelPresenter {

    FragmentUserPaymentPanelContract.FragmentUserPaymentPanelView view;

    PublicCodeFragmentManager publicCodeFragmentManager;
    int viewFragmentId;

    Context context;
    FragmentManager fragmentManager;
    public FragmentUserPaymentPanelPresenter(Context context , FragmentManager fragmentManager){
        this.context = context;
        this.fragmentManager = fragmentManager;

        viewFragmentId = R.id.frameLayout_fragmentUserPaymentPanel_formFragment;
    }

    @Override
    public void onAttach(FragmentUserPaymentPanelContract.FragmentUserPaymentPanelView view) {
        this.view = view;

        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , viewFragmentId);
        readyFragmentUserPayment("");
    }


    private void readyFragmentUserPayment(String panel) {
        Fragment fragmentPanel = null;
        if (panel.equals("")){
            fragmentPanel = getStepperOneUserPayment();
        }
        else if (panel.equals("userPaymentBank")){
            fragmentPanel = getStepperTwoUserPayment();
        }
        else if (panel.equals("userPaymentResult")){
            fragmentPanel = getStepperThreeUserPayment();
        }

        if (fragmentPanel != null){
            publicCodeFragmentManager.commitFragment(fragmentPanel , panel);
        }
    }


    private FragmentUserPaymentPanelTabOneView getStepperOneUserPayment(){
        FragmentUserPaymentPanelTabOneView fragmentUserPaymentPanelTabOneView = new FragmentUserPaymentPanelTabOneView(
                new FragmentUserPaymentPanelTabOneView.OnCallBackFragmentTabOne() {

                }
        );
        return fragmentUserPaymentPanelTabOneView;
    }


    private FragmentUserPaymentPanelTabTwoView getStepperTwoUserPayment(){
        FragmentUserPaymentPanelTabTwoView fragmentUserPaymentPanelTabTwo = new FragmentUserPaymentPanelTabTwoView(
                new FragmentUserPaymentPanelTabTwoView.OnCallBackFragmentTabTwo() {
                    @Override
                    public void onAttach() {
                        view.onAttachFragmentStepper();
                    }

                    @Override
                    public void onDetach() {
                        view.onDetachFragmentStepper();
                    }
                });
        return fragmentUserPaymentPanelTabTwo;
    }


    private FragmentUserPaymentPanelTabThreeView getStepperThreeUserPayment(){
        FragmentUserPaymentPanelTabThreeView fragmentUserPaymentPanelTabThree = new FragmentUserPaymentPanelTabThreeView(
                new FragmentUserPaymentPanelTabThreeView.OnCallBackFragmentTabThree() {
                    @Override
                    public void onAttach() {
                        view.onAttachFragmentStepper();
                    }

                    @Override
                    public void onDetach() {
                        view.onDetachFragmentStepper();
                    }
                });
        return fragmentUserPaymentPanelTabThree;
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
