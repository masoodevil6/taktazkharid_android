package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabThree;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentUserPaymentPanelTabThreeView extends Fragment
        implements FragmentUserPaymentPanelTabThreeContract.FragmentUserPaymentPanelTabThreeView {

    View view;
    FragmentUserPaymentPanelTabThreePresenter fragmentUserPaymentPanelTabThreePresenter;

    OnCallBackFragmentTabThree onCallBackFragmentTabThree;
    public FragmentUserPaymentPanelTabThreeView(OnCallBackFragmentTabThree onCallBackFragmentTabThree){
        this.onCallBackFragmentTabThree = onCallBackFragmentTabThree;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_user_payment_panel_tab_three, container , false);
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

    }

    private void preparationMVP() {
        fragmentUserPaymentPanelTabThreePresenter = new FragmentUserPaymentPanelTabThreePresenter(getContext());
        fragmentUserPaymentPanelTabThreePresenter.onAttach(this);
        onCallBackFragmentTabThree.onAttach();
    }

    private void actionPage() {

    }


    @Override
    public void onDetach() {
        onCallBackFragmentTabThree.onDetach();
        super.onDetach();
    }

    @Override
    public void onDestroy() {
        fragmentUserPaymentPanelTabThreePresenter.onDetach();
        super.onDestroy();
    }

    public interface OnCallBackFragmentTabThree{
        void onAttach();
        void onDetach();
    }

}
