package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine;

import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.aceinteract.android.stepper.StepperNavigationView;
import com.gogcompany.taktazkharid.R;

public class FragmentUserPaymentPanelView extends Fragment
        implements FragmentUserPaymentPanelContract.FragmentUserPaymentPanelView {

    FragmentUserPaymentPanelPresenter fragmentUserPaymentPanelPresenter;
    View view;

    ImageView btnBack;
    StepperNavigationView stepper;
    CardView formNav;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_user_payment_panel, container , false);
        return view;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentUserPaymentPanel_btnBack);
        formNav = (CardView) view.findViewById(R.id.cardView_fragmentUserPaymentPanel_formNav);
    }

    private void preparationMVP() {
        fragmentUserPaymentPanelPresenter = new FragmentUserPaymentPanelPresenter(getContext() , getParentFragmentManager());
        fragmentUserPaymentPanelPresenter.onAttach(this);
        stepper = (StepperNavigationView) view.findViewById(R.id.stepperNavigation_fragmentUserPaymentPanel_stepper);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
    }


    @Override
    public void onDestroy() {
        fragmentUserPaymentPanelPresenter.onDetach();
        super.onDestroy();
    }


    /*@Override
    public void onResume() {
        super.onResume();

        if(getView() == null){
            return;
        }

        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_UP && keyCode == KeyEvent.KEYCODE_BACK){
                    if (  stepper.getCurrentStep() > 0) {
                        stepper.goToPreviousStep();
                    }

                    return true;
                }
                return false;
            }
        });
    }*/


    @Override
    public void onAttachFragmentStepper() {
        stepper.goToNextStep();
    }

    @Override
    public void onDetachFragmentStepper() {
        if (  stepper.getCurrentStep() > 0) {
            stepper.goToPreviousStep();
        }

        visibleOrHideNavFragment();
    }

    private void visibleOrHideNavFragment() {
        if (stepper.getCurrentStep() == 1){
            formNav.setVisibility(View.GONE);
        }
        else {
            formNav.setVisibility(View.VISIBLE);
        }
    }


}
