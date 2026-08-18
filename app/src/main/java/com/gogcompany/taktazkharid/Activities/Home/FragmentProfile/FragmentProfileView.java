package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.R;

public class FragmentProfileView extends Fragment implements FragmentProfileContract.FragmentProfileView {

    FrameLayout formFragment;

    FragmentProfilePresenter fragmentProfilePresenter;
    View view;

    FragmentManager fragmentManager;
    public FragmentProfileView(FragmentManager fragmentManager){
        this.fragmentManager = fragmentManager;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_profile_in_home_activity, container , false);
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        actionPage();
        preparationMVP();
    }

    private void castViews() {
        formFragment = (FrameLayout) view.findViewById(R.id.frameLayout_fragmentProfile_formFragment);
    }

    private void preparationMVP() {
        fragmentProfilePresenter = new FragmentProfilePresenter(getContext() , fragmentManager ,  R.id.frameLayout_fragmentProfile_formFragment);
        fragmentProfilePresenter.onAttach(this);
    }


    private void actionPage() {

    }

    @Override
    public void onBackPress() {

    }

    @Override
    public void onDestroy() {
        fragmentProfilePresenter.onDetach();
        super.onDestroy();
    }
}
