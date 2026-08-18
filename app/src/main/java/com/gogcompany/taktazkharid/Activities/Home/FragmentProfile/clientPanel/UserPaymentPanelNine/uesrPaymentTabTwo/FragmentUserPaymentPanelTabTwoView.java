package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.uesrPaymentTabTwo;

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

public class FragmentUserPaymentPanelTabTwoView extends Fragment
        implements FragmentUserPaymentPanelTabTwoContract.FragmentUserPaymentPanelTabTwoView {

    FragmentUserPaymentPanelTabTwoPresenter fragmentUserPaymentPanelTabTwoPresenter;
    View view;

    OnCallBackFragmentTabTwo onCallBackFragmentTabTwo;
    public FragmentUserPaymentPanelTabTwoView(OnCallBackFragmentTabTwo onCallBackFragmentTabTwo){
        this.onCallBackFragmentTabTwo = onCallBackFragmentTabTwo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_user_payment_panel_tab_two, container , false);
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
        fragmentUserPaymentPanelTabTwoPresenter = new FragmentUserPaymentPanelTabTwoPresenter(getContext());
        fragmentUserPaymentPanelTabTwoPresenter.onAttach(this);
        onCallBackFragmentTabTwo.onAttach();
    }

    private void actionPage() {

    }


    @Override
    public void onDetach() {
        onCallBackFragmentTabTwo.onDetach();
        super.onDetach();
    }

    @Override
    public void onDestroy() {
        fragmentUserPaymentPanelTabTwoPresenter.onDetach();
        super.onDestroy();
    }

    public interface OnCallBackFragmentTabTwo{
        void onAttach();
        void onDetach();
    }
}
